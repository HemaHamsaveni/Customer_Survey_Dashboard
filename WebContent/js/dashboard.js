fetch("DashboardServlet") // relative path
  .then(res => res.json())
  .then(data => {
    // Survey Titles
    let surveyList = document.getElementById("surveyList");
    data.surveys.forEach(s => {
      let li = document.createElement("li");
      li.textContent = s.title;
      surveyList.appendChild(li);
    });

    // Ratings Chart
    let ctx = document.getElementById("ratingChart").getContext("2d");
    new Chart(ctx, {
      type: "bar",
      data: {
        labels: ["Highly Satisfied", "Satisfied", "Neutral", "Dissatisfied"],
        datasets: [{
          label: "Responses",
          data: data.ratingCounts,
          backgroundColor: ["#4caf50", "#2196f3", "#ff9800", "#f44336"]
        }]
      }
    });

    // Comments
    let commentsList = document.getElementById("commentsList");
    data.comments.forEach(c => {
      let li = document.createElement("li");
      li.textContent = c;
      commentsList.appendChild(li);
    });
  })
  .catch(err => console.error("Error loading dashboard:", err));
