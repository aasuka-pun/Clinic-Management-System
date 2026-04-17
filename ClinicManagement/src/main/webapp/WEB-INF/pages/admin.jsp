<%@ page import="java.util.*" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">

<h1>Clinic Admin Panel</h1>

<!-- ERROR MESSAGE -->
<p style="color:red;">
    ${error}
</p>

<form action="admin" method="post">

    ID: <input type="text" name="id" id="id"><br><br>

    Patient: <input type="text" name="patient" id="patient"><br><br>
    Doctor: <input type="text" name="doctor" id="doctor"><br><br>
    Time: <input type="text" name="time" id="time"><br><br>
    Medicine: <input type="text" name="medicine" id="medicine"><br><br>
    Report: <input type="text" name="report" id="report"><br><br>

    <button type="submit" name="action" value="add">Add</button>
    <button type="submit" name="action" value="update">Update</button>
    <button type="submit" name="action" value="delete">Delete</button>

</form>

<hr>

<table border="1">

<tr>
    <th>ID</th>
    <th>Patient</th>
    <th>Doctor</th>
    <th>Time</th>
    <th>Medicine</th>
    <th>Report</th>
</tr>

<%
List<String[]> data = (List<String[]>) request.getAttribute("data");

if (data != null) {
    for (String[] row : data) {
%>

<tr onclick="fillForm(
    '<%= row[0] %>',
    '<%= row[1] %>',
    '<%= row[2] %>',
    '<%= row[3] %>',
    '<%= row[4] %>',
    '<%= row[5] %>'
)">
    <td><%= row[0] %></td>
    <td><%= row[1] %></td>
    <td><%= row[2] %></td>
    <td><%= row[3] %></td>
    <td><%= row[4] %></td>
    <td><%= row[5] %></td>
</tr>

<%
    }
}
%>

</table>

<script>
function fillForm(id, patient, doctor, time, medicine, report) {
    document.getElementById("id").value = id;
    document.getElementById("patient").value = patient;
    document.getElementById("doctor").value = doctor;
    document.getElementById("time").value = time;
    document.getElementById("medicine").value = medicine;
    document.getElementById("report").value = report;
}
</script>
