<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Cheque OCR Module - Upload Panel</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 40px; background-color: #f9f9f9; color: #333; }
        .container { max-width: 500px; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.05); margin: 0 auto; }
        h2 { margin-top: 0; color: #2c3e50; }
        .error-box { color: #a94442; background-color: #f2dede; padding: 12px; border: 1px solid #ebccd1; border-radius: 4px; margin-bottom: 20px; font-size: 14px; }
        .info-txt { color: #666; font-size: 14px; margin-bottom: 20px; }
        .file-input { display: block; margin: 25px 0; font-size: 14px; width: 100%; }
        .btn-process { background-color: #3498db; color: white; border: none; padding: 12px 24px; font-size: 16px; border-radius: 4px; cursor: pointer; transition: background 0.2s; width: 100%; font-weight: bold; }
        .btn-process:hover { background-color: #2980b9; }
    </style>
</head>
<body>

<div class="container">
    <h2>Upload Cheque Image</h2>
    <p class="info-txt">Allowed Formats: <strong>JPG, JPEG, PNG</strong>.<br>Ensure the cheque text is flat, clear, and well-lit.</p>

    <% if(request.getAttribute("errorMessage") != null) { %>
        <div class="error-box">
            <strong>System Notification:</strong> <%= request.getAttribute("errorMessage") %>
        </div>
    <% } %>

    <form action="upload" method="post" enctype="multipart/form-data">
        <input type="file" name="file" class="file-input" required />
        <button type="submit" class="btn-process">Upload & Process Cheque</button>
    </form>
</div>

</body>
</html>