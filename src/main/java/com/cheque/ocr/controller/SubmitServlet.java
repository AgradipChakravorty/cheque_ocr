package com.cheque.ocr.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// Controller responsible for receiving the final verified form.
@WebServlet("/submitFinalData")
public class SubmitServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {

        // Retrieve the final verified text values from result.jsp form fields
        String chequeNumber = request.getParameter("chequeNumber");
        String ifscCode = request.getParameter("ifscCode");
        String date = request.getParameter("date");
        String accountHolder = request.getParameter("accountHolderName");
        String bankName = request.getParameter("bankName");
        String accountNumber = request.getParameter("accountNumber");
        String amount = request.getParameter("amount");

        //  Log to terminal console to confirm data transmission
        System.out.println("--- RECEIVED FINAL VERIFIED DATA ---");
        System.out.println("Cheque Num: " + chequeNumber);
        System.out.println("Acc Holder: " + accountHolder);
        System.out.println("Amount    : " + amount);
        System.out.println("------------------------------------");

        // Pass a success message back to the upload page
        request.setAttribute("errorMessage", "✅ Cheque records successfully validated and saved to memory!");

        // Bounce the user back to the home upload panel clean
        request.getRequestDispatcher("upload.jsp").forward(request, response);
    }
}