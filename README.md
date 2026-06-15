# 💰 AI-Powered Finance Manager

An intelligent personal finance tracker that takes the friction out of budgeting. Instead of manually filling out tedious forms, users can simply paste raw text, receipts, or expense logs. The integrated **Gemini AI** processes the unstructured data, extracts key metrics, and instantly populates a structured transaction "cart" on a dynamic, modern UI.

---

## 🚀 Key Features

*   **AI Raw Data Parsing:** Paste messy text (e.g., *"Spent 45 bucks on Uber yesterday afternoon"*) and let AI handle the extraction.
*   **Intelligent Categorization:** Automated merchant identification and budget categorization (Food, Transport, Utilities, etc.) via the Gemini API.
*   **Dynamic Transaction "Cart":** A real-time UI component to review, edit, and confirm AI-parsed transactions before committing them to the database.
*   **Comprehensive Dashboard:** Visual analytics, budget tracking, and historical financial trends.

---

## 🛠️ Tech Stack

### Backend
*   **Framework:** Java / Spring Boot 3.x
*   **Data Access:** Spring Data JPA
*   **Database:** MySQL
*   **AI Integration:** Gemini API (via Google Gen AI SDK / REST)

### Frontend
*   **Framework:** Next.js 14 (App Router)
*   **Styling:** Tailwind CSS
*   **State Management:** React Context / Zustand (for handling the transaction cart state)

---

## 📐 System Architecture

```mermaid
graph TD
    A[User Input: Raw Text/Logs] --> B(Next.js Frontend)
    B -->|POST Raw Data| C(Spring Boot Backend)
    C -->|Analyze & Structure| D(Gemini API)
    D -->|Return Structured JSON| C
    C -->|Send Parsed Transaction| B
    B -->|Review in Transaction Cart| User[User Confirms]
    User -->|Save| C
    C -->|Persist Data| E[(MySQL Database)]
