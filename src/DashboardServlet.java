import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        JSONObject jsonResponse = new JSONObject();
        JSONArray surveyArray = new JSONArray();
        JSONArray commentsArray = new JSONArray();
        int[] ratingCounts = new int[4]; // HS, S, N, D

        try (Connection conn = DBConnection.getConnection()) {
            // Fetch survey titles
            try (PreparedStatement ps = conn.prepareStatement("SELECT survey_id, survey_title FROM Survey");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    JSONObject surveyObj = new JSONObject();
                    surveyObj.put("survey_id", rs.getInt("survey_id"));
                    surveyObj.put("title", rs.getString("survey_title"));
                    surveyArray.put(surveyObj);
                }
            }

            // Fetch rating counts, ignoring nulls
            try (PreparedStatement ps = conn.prepareStatement("SELECT rating, COUNT(*) AS cnt FROM Responses WHERE rating IS NOT NULL GROUP BY rating");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String rating = rs.getString("rating");
                    int cnt = rs.getInt("cnt");
                    if ("Highly Satisfied".equals(rating)) ratingCounts[0] = cnt;
                    else if ("Satisfied".equals(rating)) ratingCounts[1] = cnt;
                    else if ("Neutral".equals(rating)) ratingCounts[2] = cnt;
                    else if ("Dissatisfied".equals(rating)) ratingCounts[3] = cnt;
                }
            }

            // Fetch comments
            try (PreparedStatement ps = conn.prepareStatement("SELECT comment FROM Responses WHERE comment IS NOT NULL AND comment <> ''");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    commentsArray.put(rs.getString("comment"));
                }
            }

            jsonResponse.put("surveys", surveyArray);
            jsonResponse.put("ratingCounts", ratingCounts);
            jsonResponse.put("comments", commentsArray);

        } catch (Exception e) {
            e.printStackTrace();
            jsonResponse.put("error", e.getMessage());
        }

        out.print(jsonResponse.toString());
        out.flush();
    }
}