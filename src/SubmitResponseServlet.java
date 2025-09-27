import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import org.json.JSONObject;

@WebServlet("/SubmitResponseServlet")
public class SubmitResponseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try (Connection conn = DBConnection.getConnection()) {
            int surveyId = 1; // fixed survey
            int customerId = 1; // static for now

            // Fetch all questions
            try (PreparedStatement ps = conn.prepareStatement(
                "SELECT q.question_id, q.question_type " +
                "FROM Questions q JOIN Survey_Questions sq ON q.question_id = sq.question_id " +
                "WHERE sq.survey_id = ?")) {
                ps.setInt(1, surveyId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int qId = rs.getInt("question_id");
                        String qType = rs.getString("question_type");

                        String rating = null, comment = null;

                        if ("Rating".equals(qType)) {
                            rating = request.getParameter("rating_" + qId);
                        } else if ("MCQ".equals(qType)) {
                            rating = request.getParameter("mcq_" + qId);
                        } else if ("Text".equals(qType)) {
                            comment = request.getParameter("text_" + qId);
                        }

                        if (rating != null || comment != null) {
                            try (PreparedStatement insertPs = conn.prepareStatement(
                                "INSERT INTO Responses (survey_id, question_id, customer_id, rating, comment) VALUES (?, ?, ?, ?, ?)")) {
                                insertPs.setInt(1, surveyId);
                                insertPs.setInt(2, qId);
                                insertPs.setInt(3, customerId);
                                insertPs.setString(4, rating);
                                insertPs.setString(5, comment);
                                insertPs.executeUpdate();
                            }
                        }
                    }
                }
            }

            response.sendRedirect("dashboard.html");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error submitting response: " + e.getMessage());
        }
    }
}