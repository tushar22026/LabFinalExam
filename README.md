# বাংলা ব্যাকরণ কুইজ গেম 🎓🇧🇩

এটি একটি JavaFX ভিত্তিক বাংলা কুইজ গেম যেখানে ব্যবহারকারী বাংলা ব্যাকরণ সম্পর্কিত প্রশ্নের উত্তর দিতে পারবে। প্রতিটি প্রশ্নে টাইমার আছে এবং সঠিক উত্তরের ভিত্তিতে স্কোর গণনা করা হয়।

---

## 🛠️ ব্যবহৃত প্রযুক্তি

- Java 22
- JavaFX 24
- MySQL 8+
- FXML
- JDBC (MySQL Connector)
- Scene Builder (for UI design)

---

## 🚀 ফিচারসমূহ

- বাংলা ভাষায় সম্পূর্ণ কুইজ
- ব্যবহারকারীর আইডি ইনপুট
- এলোমেলো প্রশ্ন (Random Questions)
- টাইমার সহ প্রতিটি প্রশ্ন
- স্কোর গাণিতিকভাবে নির্ণয়
- স্কোর ডাটাবেজে সংরক্ষণ
- সুন্দর ও সহজ ইন্টারফেস

---

## ⚙️ ডাটাবেজ সেটআপ

### 1. MySQL ডাটাবেস তৈরি করুন:

```sql
CREATE DATABASE IF NOT EXISTS quizdb;
USE quizdb;
2. প্রশ্নের টেবিল তৈরি করুন:
sql
Copy
Edit
CREATE TABLE IF NOT EXISTS questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question_text VARCHAR(255) NOT NULL,
    option1 VARCHAR(100) NOT NULL,
    option2 VARCHAR(100) NOT NULL,
    option3 VARCHAR(100) NOT NULL,
    option4 VARCHAR(100) NOT NULL,
    correct_option INT NOT NULL CHECK (correct_option BETWEEN 1 AND 4)
);
3. স্কোর টেবিল তৈরি করুন:
sql
Copy
Edit
CREATE TABLE IF NOT EXISTS scores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    player_name VARCHAR(100),
    score DOUBLE
);
4. কিছু প্রশ্ন ইনসার্ট করুন:
sql
Copy
Edit
INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option) VALUES
('ক্রিয়ার ক\'টি প্রকৃতি রয়েছে?', '১টি', '২টি', '৩টি', '৪টি', 3),
('বাংলা ভাষায় কত প্রকার কারক রয়েছে?', '৫টি', '৬টি', '৭টি', '৮টি', 2);
▶️ রান করার পদ্ধতি
Java 22 এবং JavaFX 24 ইনস্টল করুন।

MySQL চালু করে উপরের স্ক্রিপ্ট অনুযায়ী ডেটাবেজ তৈরি করুন।

প্রজেক্ট ওপেন করুন IntelliJ IDEA বা Eclipse-এ।

JavaFX SDK এর lib ফোল্ডার VM options-এ যুক্ত করুন:

css
Copy
Edit
--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
রান করুন Main.java।

📁 প্রজেক্ট স্ট্রাকচার
bash
Copy
Edit
QuizGameProject/
├── Main.java
├── DBConnection.java
├── QuizController.java
├── QuizModel.java
├── quiz.fxml
├── /resources/
├── README.md


📌 ভবিষ্যৎ উন্নয়ন পরিকল্পনা
কুইজ ক্যাটাগরি যুক্ত করা

ব্যবহারকারী রেজিস্ট্রেশন

স্কোরবোর্ড দেখানো

প্রশ্ন এডমিন প্যানেল থেকে যোগ করার সুবিধা

👨‍💻 ডেভেলপার
Nahid Tushar

![Sccreenshot04](https://github.com/user-attachments/assets/4da5a413-40f5-4c3a-bed7-4aa5e8bd9402)
