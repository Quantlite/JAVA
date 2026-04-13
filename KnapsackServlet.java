package com.knapsack;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * KnapsackServlet.java
 * HTTP Servlet that receives input from the web form,
 * calls the KnapsackSolver, and returns JSON results.
 *
 * Endpoint : POST /knapsack
 *
 * Author : Rithish K | Reg: 711524BCS143
 */
@WebServlet("/knapsack")
public class KnapsackServlet extends HttpServlet {

    /**
     * Handles POST requests from the frontend.
     * Expects: weights (comma-separated), values (comma-separated), capacity
     * Returns: JSON with maxImportance, selectedItems array
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Allow cross-origin requests from the frontend
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        try {
            // ---- Read form parameters ----
            String weightsParam  = request.getParameter("weights");
            String valuesParam   = request.getParameter("values");
            String namesParam    = request.getParameter("names");
            int    capacity      = Integer.parseInt(request.getParameter("capacity").trim());

            // ---- Parse comma-separated strings into int arrays ----
            String[] wParts = weightsParam.split(",");
            String[] vParts = valuesParam.split(",");
            String[] names  = namesParam.split(",");

            int n = wParts.length;
            int[] weights = new int[n];
            int[] values  = new int[n];

            for (int i = 0; i < n; i++) {
                weights[i] = Integer.parseInt(wParts[i].trim());
                values[i]  = Integer.parseInt(vParts[i].trim());
            }

            // ---- Solve the knapsack problem ----
            int maxImportance    = KnapsackSolver.solve(weights, values, capacity, n);
            boolean[] selected   = KnapsackSolver.getSelectedItems(weights, values, capacity, n);

            // ---- Build JSON response ----
            StringBuilder json = new StringBuilder();
            json.append("{");
            json.append("\"success\": true,");
            json.append("\"maxImportance\": ").append(maxImportance).append(",");
            json.append("\"selectedItems\": [");

            boolean first = true;
            int totalWeight = 0;
            for (int i = 0; i < n; i++) {
                if (selected[i]) {
                    if (!first) json.append(",");
                    json.append("{");
                    json.append("\"name\": \"").append(names[i].trim()).append("\",");
                    json.append("\"weight\": ").append(weights[i]).append(",");
                    json.append("\"value\": ").append(values[i]);
                    json.append("}");
                    totalWeight += weights[i];
                    first = false;
                }
            }

            json.append("],");
            json.append("\"totalWeight\": ").append(totalWeight);
            json.append("}");

            out.print(json.toString());

        } catch (Exception e) {
            // Return an error JSON if something goes wrong
            out.print("{\"success\": false, \"error\": \"" + e.getMessage() + "\"}");
        }

        out.flush();
    }

    /**
     * Handle browser pre-flight CORS OPTIONS requests
     */
    @Override
    protected void doOptions(HttpServletRequest request,
                             HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(HttpServletResponse.SC_OK);
    }
}
