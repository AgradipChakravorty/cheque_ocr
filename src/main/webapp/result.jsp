<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.cheque.ocr.model.ChequeData" %>
<%
    // If no data context exists, redirect back to upload panel safely
    ChequeData data = (ChequeData) request.getAttribute("data");
    if (data == null) {
        response.sendRedirect("upload.jsp");
        return;
    }
%>
<html>
<head>
    <title>Cheque OCR Module - Review Data</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 40px; background-color: #f9f9f9; color: #333; }
        .container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); margin: 0 auto; }
        h2 { margin-top: 0; color: #2c3e50; }
        .success-box { color: #3c763d; background-color: #dff0d8; padding: 12px; border: 1px solid #d6e9c6; border-radius: 4px; margin-bottom: 20px; font-size: 14px; }
        .info-txt { color: #666; font-size: 14px; margin-bottom: 20px; border-bottom: 1px solid #eee; padding-bottom: 10px; }
        .form-group { margin-bottom: 18px; }
        label { display: block; font-weight: bold; margin-bottom: 6px; color: #34495e; font-size: 14px; }
        input[type="text"] { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; font-size: 15px; box-sizing: border-box; background-color: #fff; }
        input[type="text"]:focus { border-color: #3498db; outline: none; box-shadow: 0 0 4px rgba(52,152,219,0.3); }
        .btn-container { display: flex; gap: 15px; margin-top: 25px; }
        .btn-submit { background-color: #2ecc71; color: white; border: none; padding: 12px 20px; font-size: 16px; border-radius: 4px; cursor: pointer; font-weight: bold; flex: 2; transition: background 0.2s; }
        .btn-submit:hover { background-color: #27ae60; }
        .btn-cancel { background-color: #95a5a6; color: white; border: none; padding: 12px 20px; font-size: 16px; border-radius: 4px; cursor: pointer; text-align: center; text-decoration: none; font-weight: bold; flex: 1; transition: background 0.2s; }
        .btn-cancel:hover { background-color: #7f8c8d; }
    </style>
</head>
<body>

<div class="container">
    <h2>Verify & Edit Extracted Data</h2>
    <div class="success-box">
        Cheque data successfully processed!
    </div>
    <div class="info-txt">
        <strong>File Source:</strong> <%= request.getAttribute("fileName") != null ? request.getAttribute("fileName") : "Uploaded File" %>
    </div>

    <form action="submitFinalData" method="post">

        <div class="form-group">
            <label>Cheque Number</label>
            <input type="text" name="chequeNumber" value="<%= data.getChequeNumber() != null ? data.getChequeNumber() : "" %>" required />
        </div>

        <div class="form-group">
            <label>IFSC Code</label>
            <input type="text" name="ifscCode" value="<%= data.getIfscCode() != null ? data.getIfscCode() : "" %>" required />
        </div>

        <div class="form-group">
            <label>Date</label>
            <input type="text" name="date" value="<%= data.getDate() != null ? data.getDate() : "" %>" placeholder="DD/MM/YYYY" />
        </div>

        <div class="form-group">
            <label>Account Holder Name</label>
            <input type="text" name="accountHolderName" value="<%= data.getAccountHolderName() != null ? data.getAccountHolderName() : "" %>" />
        </div>

        <div class="form-group">
            <label>Bank Name</label>
            <input type="text" name="bankName" value="<%= data.getBankName() != null ? data.getBankName() : "" %>" />
        </div>

        <div class="form-group">
            <label>Account Number</label>
            <input type="text" name="accountNumber" value="<%= data.getAccountNumber() != null ? data.getAccountNumber() : "" %>" />
        </div>

        <div class="form-group">
            <label>Amount (₹)</label>
            <input type="text" name="amount" value="<%= data.getAmount() != null ? data.getAmount() : "" %>" />
        </div>

        <div class="btn-container">
            <a href="upload.jsp" class="btn-cancel">← Back</a>
            <button type="submit" class="btn-submit">Confirm & Save Records</button>
        </div>
    </form>
</div>

</body>
</html>