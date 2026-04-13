# 🎒 0/1 Knapsack Problem Solver

> A Java + Web project that solves the classic 0/1 Knapsack Problem using Dynamic Programming, with a clean interactive web interface.

**Author:** Rithish K | **Reg No:** 711524BCS143 | **Course:** Java Programming

---

## 📋 Problem Statement

A student has a bag with **10 kg capacity** and **12 books**. Each book has a weight and an importance value. The goal is to select books to **maximize total importance** without exceeding the bag capacity.

---

## 🚀 Demo

| Input Form | Results |
|---|---|
| *(Screenshot — add after running locally)* | *(Screenshot — add after running locally)* |

---

## 🛠️ Technologies Used

| Layer | Technology |
|---|---|
| Algorithm | Java (Dynamic Programming) |
| Backend | Java Servlet (javax.servlet) |
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| Server | Apache Tomcat 9+ |
| Build | Javac / Maven (optional) |

---

## 📁 Project Structure

```
knapsack-project/
├── src/
│   └── main/
│       ├── java/com/knapsack/
│       │   ├── KnapsackSolver.java      ← Core DP algorithm
│       │   └── KnapsackServlet.java     ← HTTP API endpoint
│       └── webapp/
│           ├── index.html               ← Main web page
│           ├── WEB-INF/
│           │   └── web.xml              ← Servlet config
│           └── static/
│               ├── css/style.css        ← Styles
│               └── js/app.js            ← Frontend logic
├── docs/
│   └── report.docx                     ← Academic report
└── README.md
```

---

## ⚙️ How to Run

### Option A — Standalone Java (No Server Needed)

```bash
# 1. Navigate to the Java source folder
cd src/main/java

# 2. Compile
javac com/knapsack/KnapsackSolver.java

# 3. Run
java com.knapsack.KnapsackSolver
```

**Expected output:**

```
==============================================
   0/1 Knapsack Problem Solver - 12 Books
==============================================
Bag Capacity : 10 kg
...
Maximum Importance : 38
Selected Books: Mathematics, Physics, Geography, Computer Science, Economics
```

---

### Option B — Web Interface (Quickest Method)

The web interface has a **built-in JavaScript solver** — no server required!

```bash
# Just open the HTML file in any browser:
open src/main/webapp/index.html
# OR double-click index.html in your file manager
```

---

### Option C — Full Servlet Deployment (Tomcat)

```bash
# Prerequisites: JDK 8+, Apache Tomcat 9+, servlet-api.jar

# 1. Compile with servlet-api
javac -cp /path/to/tomcat/lib/servlet-api.jar \
      -d out/ \
      src/main/java/com/knapsack/*.java

# 2. Create WAR structure and deploy to Tomcat webapps/
# 3. Start Tomcat and visit: http://localhost:8080/knapsack/
```

---

## 🧠 Algorithm

```
Dynamic Programming — 0/1 Knapsack
-----------------------------------
dp[i][w] = max importance using first i items within weight w

Recurrence:
  dp[i][w] = dp[i-1][w]                          (skip item i)
           = max(dp[i-1][w], dp[i-1][w-wi] + vi)  (take item i if wi ≤ w)

Time Complexity  : O(n × W)
Space Complexity : O(n × W)
```

---

## 📊 Sample Input / Output

| Book | Weight | Importance | Selected? |
|---|---|---|---|
| Mathematics | 2 kg | 8 | ✅ |
| Physics | 3 kg | 9 | ✅ |
| Chemistry | 1 kg | 5 | ❌ |
| Biology | 4 kg | 7 | ❌ |
| Computer Science | 5 kg | 10 | ✅ |
| … | … | … | … |

**Max Importance:** 38 &nbsp;|&nbsp; **Total Weight Used:** 10 kg

---

## 📤 GitHub Setup

```bash
git init
git add .
git commit -m "Initial commit: 0/1 Knapsack Solver Java + Web"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/knapsack-solver.git
git push -u origin main
```

---

## 📄 Report

The full academic report is available in `docs/report.docx`.

---

## 📜 License

This project is submitted as part of the Java Programming course at the college. For educational use only.
