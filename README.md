# Spring Boot REST API Boilerplate

A robust, production-ready Spring Boot boilerplate designed with industry best practices. It provides a scalable foundation for building RESTful APIs, complete with a Global Exception Handler and a dynamic **Internationalization (i18n)** system.

---

## 🌟 Highlighted Feature: Internationalization (i18n)

**Internationalization (i18n)** is a core architectural feature of this boilerplate. It empowers the API to dynamically deliver responses and error messages in multiple languages, adapting automatically to the client's language preferences.

### Why i18n Matters (Portfolio Highlights)
1. **Global Reach & User-Centric Design:** In the real world, medium-to-large applications serve a global user base. i18n ensures that clients (Front-End applications or end-users) receive messages—especially validation and error messages—in their localized language, without requiring any logic changes on the backend.
2. **Clean Code Architecture:** It strictly enforces the *Separation of Concerns* principle. Hard-coded strings are completely decoupled from the core business logic (`Controllers` and `Services`). Instead, all text is centrally managed in externalized properties files (e.g., `messages.properties` for English, `messages_id.properties` for Indonesian).
3. **High Scalability & Zero-Code Modification:** If the business expands to a new region (e.g., Spain), developers only need to drop in a new `messages_es.properties` file containing the Spanish translations. The core system architecture remains entirely untouched.

### How i18n Works Under the Hood
This application leverages Spring MVC's built-in `AcceptHeaderLocaleResolver` (configured in `I18nConfig.java`). This component intercepts incoming HTTP requests and reads the **`Accept-Language`** HTTP header.

When a client (e.g., a Mobile App, Web Browser, or Postman) sends a request:
- If the header contains `Accept-Language: id` or `in` 👉 The server resolves the language to Indonesian, reads the corresponding keys from `messages_id.properties`, and returns the localized response.
- If the header is omitted or contains an unsupported language 👉 The server uses a **Fallback** mechanism (defaulting to `Locale.US`), reads `messages.properties`, and returns the standard English response.

---

## 🚀 Getting Started

### Prerequisites
Ensure your development environment has the following installed:
- **Java Development Kit (JDK) 21**
- **Apache Maven** (Alternatively, you can use the IDE's bundled Maven)
- An **IDE** such as IntelliJ IDEA (Recommended), Eclipse, or VS Code.

### Installation & Execution
1. Open your terminal or command prompt and navigate (`cd`) to the root directory of this project.
2. Run a clean install to download all necessary dependencies (Recommended for the first time):
   ```bash
   mvn clean install
   ```
3. Start the Spring Boot application by executing:
   ```bash
   mvn spring-boot:run
   ```
   *Alternative:* Open the main class (`BoilerplateApplication.java`) in your IDE and run the `main()` method.
4. The application server will start on port **`8080`** by default.

---

## 🧪 Testing the API

To test and demonstrate the reliability of the **Internationalization (i18n)** system, you can use `curl` via the terminal, or an API Client like Postman or Insomnia.

**1. Testing with the Default Language (English)**
If the client does not specify a language, the system automatically falls back to `Locale.US`.
```bash
curl --location 'http://localhost:8080/api/reports/test-success'
```
*Expected Output:*
```json
{
    "error_schema": {
        "error_code": "VM-00-000",
        "error_message": "Success"
    },
    "output_schema": null
}
```

**2. Testing with Indonesian Language**
To receive an Indonesian response, simply include the `Accept-Language: id` header in the request.
```bash
curl --location 'http://localhost:8080/api/reports/test-success' \
--header 'Accept-Language: id'
```
*Expected Output:*
```json
{
    "error_schema": {
        "error_code": "VM-00-000",
        "error_message": "Sukses"
    },
    "output_schema": null
}
```
