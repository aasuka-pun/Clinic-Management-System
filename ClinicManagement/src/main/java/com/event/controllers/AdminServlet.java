package com.event.controllers;

import java.io.IOException;
import java.io.*;
import java.util.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private String filePath;

    @Override
    public void init() throws ServletException {
        filePath = getServletContext().getRealPath("/WEB-INF/clinic.txt");
    }

    // ---------------- READ ----------------
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> list = readFile();

        request.setAttribute("data", list);
        request.getRequestDispatcher("/WEB-INF/pages/admin.jsp")
                .forward(request, response);
    }

    // ---------------- CREATE / UPDATE / DELETE ----------------
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        List<String[]> list = readFile();

        // ---------------- GET PARAMETERS ----------------
        String id = request.getParameter("id");
        String patient = request.getParameter("patient");
        String doctor = request.getParameter("doctor");
        String time = request.getParameter("time");
        String medicine = request.getParameter("medicine");
        String report = request.getParameter("report");

        String error = null;

        // ---------------- VALIDATION (IMPORTANT FIX) ----------------
        if (id == null || id.trim().isEmpty() ||
            patient == null || patient.trim().isEmpty() ||
            doctor == null || doctor.trim().isEmpty() ||
            time == null || time.trim().isEmpty()) {

            request.setAttribute("error", "Please fill all required fields!");
            request.setAttribute("data", list);

            request.getRequestDispatcher("/WEB-INF/pages/admin.jsp")
                    .forward(request, response);
            return;
        }

        try {

            // ---------------- ADD ----------------
            if ("add".equals(action)) {

                boolean exists = false;

                for (String[] r : list) {
                    if (r[0].equals(id)) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    error = "ID already exists!";
                } else {

                    String[] newRecord = {
                            id,
                            patient,
                            doctor,
                            time,
                            medicine,
                            report
                    };

                    list.add(newRecord);
                    writeFile(list);
                }
            }

            // ---------------- UPDATE ----------------
            else if ("update".equals(action)) {

                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i)[0].equals(id)) {

                        list.set(i, new String[]{
                                id,
                                patient,
                                doctor,
                                time,
                                medicine,
                                report
                        });
                    }
                }

                writeFile(list);
            }

            // ---------------- DELETE ----------------
            else if ("delete".equals(action)) {

                list.removeIf(r -> r[0].equals(id));
                writeFile(list);
            }

        } catch (Exception e) {
            e.printStackTrace();
            error = "Server error occurred!";
        }

        // ---------------- RESPONSE HANDLING ----------------
        request.setAttribute("data", list);

        if (error != null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("/WEB-INF/pages/admin.jsp")
                    .forward(request, response);
        } else {
            response.sendRedirect("admin");
        }
    }

    // ---------------- FILE READ ----------------
    private List<String[]> readFile() throws IOException {

        List<String[]> list = new ArrayList<>();

        File file = new File(filePath);
        if (!file.exists()) file.createNewFile();

        BufferedReader br = new BufferedReader(new FileReader(file));

        String line;
        while ((line = br.readLine()) != null) {
            list.add(line.split("\\|"));
        }

        br.close();
        return list;
    }

    // ---------------- FILE WRITE ----------------
    private void writeFile(List<String[]> list) throws IOException {

        BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));

        for (String[] r : list) {
            bw.write(String.join("|", r));
            bw.newLine();
        }

        bw.close();
    }
}
