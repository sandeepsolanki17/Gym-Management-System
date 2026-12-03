-- ============================================================
-- FitPro Gym Management System - Database Schema (Reference)
-- The app creates this automatically via DatabaseConnection.java
-- Default credentials: admin / admin123
-- ============================================================

PRAGMA foreign_keys = ON;

-- Admins Table
CREATE TABLE IF NOT EXISTS admins (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL
);
INSERT OR IGNORE INTO admins (username, password) VALUES ('admin', 'admin123');

-- Membership Plans Table
CREATE TABLE IF NOT EXISTS plans (
    plan_id         INTEGER PRIMARY KEY AUTOINCREMENT,
    name            TEXT    NOT NULL UNIQUE,
    duration_months INTEGER NOT NULL,
    price           REAL    NOT NULL,
    description     TEXT
);

-- Members Table
CREATE TABLE IF NOT EXISTS members (
    member_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name      TEXT NOT NULL,
    phone     TEXT,
    email     TEXT,
    age       INTEGER,
    gender    TEXT,
    address   TEXT,
    join_date TEXT NOT NULL
);

-- Memberships Table (Issue + Payment Record)
CREATE TABLE IF NOT EXISTS memberships (
    membership_id INTEGER PRIMARY KEY AUTOINCREMENT,
    member_id     INTEGER NOT NULL,
    plan_id       INTEGER NOT NULL,
    start_date    TEXT    NOT NULL,
    end_date      TEXT    NOT NULL,
    amount_paid   REAL    NOT NULL,
    payment_date  TEXT    NOT NULL,
    status        TEXT    NOT NULL DEFAULT 'Active',
    FOREIGN KEY (member_id) REFERENCES members(member_id) ON DELETE CASCADE,
    FOREIGN KEY (plan_id)   REFERENCES plans(plan_id)
);
