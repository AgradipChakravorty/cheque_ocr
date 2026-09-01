# Automated Cheque OCR Data Extraction System

An intelligent, web-based banking utility that automates financial data extraction from uploaded cheque images. Powered by a Java Web Servlet container architecture and native Tesseract OCR parsing, the application scans documents, extracts critical transaction fields (Cheque Number, IFSC Code, Account Number, and Amount) using targeted regular expressions, and presents them in an interactive verification dashboard.
Benefits - Reduces manual data entry, improves processing speed, minimizes human errors
------------------------------------------------------------------------------------------------------------------------------------------

## Key Features

* **Asynchronous Multi-part File Ingestion:** Efficiently buffers and processes raw image streams using Java Servlet 3.1 `@MultipartConfig` specs.
* **Dynamic Cross-Platform Core:** Features automated operating system and hardware architecture detection (Windows, Linux, Intel Mac, and Apple Silicon Mac) to configure JNA library paths dynamically without manual code modifications.
* **Targeted Token Regular Expressions:** Implements precise algorithmic regex blueprints to isolate standard Indian banking formats (e.g., standard 11-character alphanumeric IFSC string tracking).
* **MVC Architecture Blueprint:** Strict separation of data mapping templates (Models), routing lifecycle handlers (Controllers), and server-rendered verification forms (Views).

Working Project Demo-

https://github.com/user-attachments/assets/78f0a16f-1814-4971-904d-6f39566c1f3e



----------------------------------------------------------------------------------------------------------------------------------------

## 🛠️ Tech Stack & Dependencies

* **Backend Framework:** Java EE / Jakarta EE (Servlets, `HttpServletRequest`, `Part` API)
* **Presentation Layer:** JavaServer Pages (JSP) with expression tags
* **OCR Artificial Intelligence Engine:** Tesseract OCR (Native Binary) via **Tess4J** (Java Wrapper)
* **Low-Level Integration Bridge:** JNA (Java Native Access)
* **Application Server/Web Container:** Apache Tomcat 9.x
* **Build Pipeline & Management:** Apache Maven

----------------------------------------------------------------------------------------------------------------------------------------

## 🗺️ System Workflow Architecture

[ Front-End View: upload.jsp ] ──( HTTP POST Form Data )──► [ Traffic Controller: UploadServlet ]
│
(Passes Disk Temp File Pointer)
│
▼
[ Present View: result.jsp ] ◄──( Request-Scope Forward )─── [ OCR Logic Parser: OCRUtil ]
│
(Invokes Native Library Bridge)
│
▼
[ Tesseract C++ Native Engine ]

---

## 📁 Project Directory Structure

```text
cheque-ocr/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── cheque/
│       │           └── ocr/
│       │               ├── controller/
│       │               │   ├── UploadServlet.java  # Intercepts multi-part file bytes & manages flow
│       │               │   └── SubmitServlet.java  # Processes finalized verification fields
│       │               ├── model/
│       │               │   └── ChequeData.java     # Encapsulated POJO tracking extracted variables
│       │               └── util/
│       │                   └── OCRUtil.java        # Cross-platform environment resolution & Regex parser
│       │
│       └── webapp/
│           ├── upload.jsp                          # Multi-part dashboard upload form interface
│           ├── result.jsp                          # Dynamic verification review panel
│           └── WEB-INF/
│               └── web.xml                         # Deployment Descriptor configuration configuration
│
├── pom.xml                                         # Maven build configuration and Tess4J artifacts
└── README.md                                       # Documentation asset
```

💻 Environment Setup & Prerequisites
Because this web application bridges compiled Java bytecode with a machine-level native C++ extraction engine via JNA, the host system must have the Tesseract OCR application binary installed locally.

No changes to the Java source files are necessary; simply install the system-level dependency matching your operating system configuration below:

1. Install Tesseract OCR Engine
macOS (Apple Silicon / Intel):

Bash
brew install tesseract

Windows:

Download the v5.0+ 64-bit installer provided by UB Mannheim.

Complete standard installation setup, confirming the destination target installs directly to the default global application directory path: C:\Program Files\Tesseract-OCR.

Linux (Ubuntu/Debian):

Bash
sudo apt-get update
sudo apt-get install tesseract-ocr

2. Run with Apache Tomcat Deployment
Compile and build your dynamic web project artifact package using Apache Maven:

Bash
mvn clean package
Move the generated cheque-ocr-1.0.war target bundle into your local Tomcat installation directory folder pathway inside /webapps/.

Boot the local servlet web runtime container execution shell environment from the terminal:

Bash
sh path/to/tomcat/bin/startup.sh
Fire up a web browser window and load the application interface panel context root url mapping:

👉 http://localhost:8080/cheque-ocr-1.0/upload.jsp


------------------------------------------------------------------------------------------------------------------------------------------
⚙️ Core Implementation Architectural Details
Intelligent Cross-Platform Library Matching (OCRUtil.java)
The application eliminates hardcoded system storage tracks by dynamically querying underlying runtime environment flags upon static class loading initialization states:

static {
    String os = System.getProperty("os.name").toLowerCase();
    
    if (os.contains("mac")) {
        String arch = System.getProperty("os.arch").toLowerCase();
        if (arch.contains("aarch64") || arch.contains("arm64")) {
            System.setProperty("jna.library.path", "/opt/homebrew/lib");
        } else {
            System.setProperty("jna.library.path", "/usr/local/lib");
        }
    } else if (os.contains("win")) {
        System.setProperty("jna.library.path", "C:/Program Files/Tesseract-OCR");
    } else if (os.contains("nix") || os.contains("nux")) {
        System.setProperty("jna.library.path", "/usr/local/lib:/usr/lib");
    }
}

This safely maps the Java Native Access (JNA) layer directly onto system dynamic-link binaries (.dylib, .dll, or .so) based on the specific environment running the code.
