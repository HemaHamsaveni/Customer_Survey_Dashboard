import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/SurveyServlet")
public class SurveyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        try (Connection conn = DBConnection.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(
                "SELECT q.question_id, q.question_text, q.question_type " +
                "FROM Questions q JOIN Survey_Questions sq ON q.question_id = sq.question_id " +
                "WHERE sq.survey_id = 1")) {
                try (ResultSet rs = ps.executeQuery()) {

                    JSONArray arr = new JSONArray();
                    while (rs.next()) {
                        JSONObject obj = new JSONObject();
                        obj.put("question_id", rs.getInt("question_id"));
                        obj.put("question_text", rs.getString("question_text"));
                        obj.put("question_type", rs.getString("question_type"));
                        arr.put(obj);
                    }
                    out.print(arr.toString());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.print("[]");
        }
    }
}