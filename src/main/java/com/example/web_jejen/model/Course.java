package com.example.web_jejen.model;

public class Course {
        private int id;
        private String subject;
        private int credit;
        private String lecturerName;

        public Course() {
        }

        public Course(int id, String subject, int credit, String lecturerName) {
            this.id = id;
            this.subject = subject;
            this.credit = credit;
            this.lecturerName = lecturerName;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getSubject() {
            return subject;
        }

        public void setSubject(String subject) {
            this.subject = subject;
        }

        public int getCredit() {
            return credit;
        }

        public void setCredit(int credit) {
            this.credit = credit;
        }

        public String getLecturerName() {
            return lecturerName;
        }

        public void setLecturerName(String lecturerName) {
            this.lecturerName = lecturerName;
        }
    }
