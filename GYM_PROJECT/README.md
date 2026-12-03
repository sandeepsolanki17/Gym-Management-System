# 🏋️ FitPro Gym Management System

A modern desktop application built with **Java Swing** (FlatDarkLaf) + **SQLite** database + **Maven** build tool.

---

## 📦 What You'll Need to Install (One-Time Setup)

### STEP 1 — Install JDK 11 or higher

1. Go to: https://adoptium.net
2. Download **"Temurin JDK 11"** (choose Windows x64 .msi installer)
3. Run the installer → click Next → Next → Finish
4. To verify, open **Command Prompt** and type:
   ```
   java -version
   ```
   You should see something like: `openjdk version "11.0.xx"`

---

### STEP 2 — Install Apache Maven

1. Go to: https://maven.apache.org/download.cgi
2. Download **apache-maven-3.9.x-bin.zip**
3. Extract it to `C:\Program Files\Maven\`
4. Add Maven to PATH:
   - Search "Environment Variables" in Windows
   - Under "System Variables" → find `Path` → click Edit
   - Click New → type: `C:\Program Files\Maven\apache-maven-3.9.x\bin`
   - Click OK → OK → OK
5. To verify, open a NEW Command Prompt and type:
   ```
   mvn -version
   ```
   You should see: `Apache Maven 3.9.x`

---

### STEP 3 — Install IntelliJ IDEA (Recommended IDE)

1. Go to: https://www.jetbrains.com/idea/download/
2. Download **IntelliJ IDEA Community Edition** (free)
3. Run the installer → follow on-screen instructions
4. During install, check ✅ "Add launchers dir to PATH"

---

## 🚀 Running the Project

### Method 1 — IntelliJ IDEA (Easiest)

1. Open IntelliJ IDEA
2. Click **"Open"** → select the `GYM_PROJECT` folder
3. IntelliJ will detect the `pom.xml` and auto-download all dependencies
4. Wait for Maven sync to complete (bottom progress bar)
5. Navigate to: `src/main/java/Main.java`
6. Right-click `Main.java` → **"Run 'Main.main()'"**
7. The app will launch! 🎉

---

### Method 2 — Command Line (mvn)

Open Command Prompt inside the `GYM_PROJECT` folder, then run:

```bash
# Build the project
mvn clean install

# Run the generated JAR
java -jar target/GymManagementSystem-1.0-SNAPSHOT-jar-with-dependencies.jar
```

---

## 🔑 Default Login Credentials

| Field    | Value      |
|----------|------------|
| Username | `admin`    |
| Password | `admin123` |

---

## 📁 Project Structure

```
GYM_PROJECT/
├── pom.xml                         ← Maven config (dependencies)
├── README.md                       ← This file
├── database_schema.sql             ← DB schema (reference only)
├── gym.db                          ← Auto-created on first run!
└── src/main/java/
    ├── Main.java                   ← Entry point
    ├── database/
    │   └── DatabaseConnection.java ← SQLite auto-init
    ├── models/
    │   ├── Member.java
    │   ├── Plan.java
    │   └── Membership.java
    ├── services/
    │   ├── AuthService.java
    │   ├── MemberService.java
    │   ├── PlanService.java
    │   └── MembershipService.java
    └── ui/
        ├── LoginFrame.java
        ├── DashboardFrame.java
        ├── DashboardPanel.java
        ├── ManageMembersPanel.java
        ├── ManagePlansPanel.java
        ├── IssueMembershipPanel.java
        └── PaymentHistoryPanel.java
```

---

## ✅ Features

| Feature              | Description                                          |
|----------------------|------------------------------------------------------|
| Admin Login          | Secure login with username & password                |
| Dashboard            | Live stats: members, active memberships, revenue     |
| Manage Members       | Add, update, delete, search gym members              |
| Manage Plans         | Create and manage monthly/yearly membership plans    |
| Issue Membership     | Assign a plan to a member (auto end-date & amount)   |
| Payment History      | View all issued memberships and total revenue        |
| Zero Setup DB        | SQLite — no XAMPP, no MySQL, no server needed!       |

---

## 🛠️ Technologies Used

| Technology | Purpose                          |
|------------|----------------------------------|
| Java 11    | Core programming language        |
| Swing      | GUI framework                    |
| FlatLaf    | Modern dark look & feel          |
| SQLite     | Embedded database (no server!)   |
| JDBC       | Java–database connectivity       |
| Maven      | Build tool & dependency manager  |

---

## ❓ Common Issues

**"java is not recognized"** → JDK not installed or not in PATH. Redo Step 1.

**"mvn is not recognized"** → Maven not in PATH. Redo Step 2.

**App doesn't open** → Make sure you run `mvn clean install` first before running the JAR.

**IntelliJ shows red errors** → Wait for Maven sync to finish (bottom bar). Then click File → Invalidate Caches → Restart.
