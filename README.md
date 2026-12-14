<div align="center">

# 🧠 Mental Health Simulation

### A Console-Based Mental Wellness Companion Built with Java

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)
[![GitHub stars](https://img.shields.io/github/stars/Ritikkumar2525/Mental_Health_Simulation?style=for-the-badge)](https://github.com/Ritikkumar2525/Mental_Health_Simulation/stargazers)

*An interactive command-line application that simulates a mental health check-in assistant — track your mood, practice guided breathing exercises, and receive motivational quotes to brighten your day.*

---

</div>

## 📖 About

**Mental Health Simulation** is a Java-based console application designed to promote mental wellness through interactive self-care sessions. The program acts as a virtual mental health assistant that guides users through mood check-ins, provides motivational quotes from renowned thought leaders, and offers guided breathing exercises to help manage stress and anxiety.

This project demonstrates core **Object-Oriented Programming (OOP)** concepts in Java — including encapsulation, composition, and modular class design — while addressing a meaningful real-world topic: mental health awareness.

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| 🎭 **Mood Tracking** | Log your current mood from options like Happy, Sad, Anxious, Angry, Tired, Excited, or Okay |
| 📊 **Mood History** | View a complete history of all your logged moods across sessions |
| 🧘 **Guided Breathing Exercise** | Follow a timed 3-round breathing exercise (Breathe In → Hold → Breathe Out) with real-time prompts |
| 💬 **Motivational Quotes** | Receive randomly selected inspirational quotes from leaders like Nelson Mandela, Albert Einstein, and more |
| 🔄 **Persistent Sessions** | Continue using the app across multiple check-ins without restarting |
| 📋 **Interactive Menu** | Simple menu-driven interface for easy navigation |

---

## 🏗️ Project Architecture

```
Mental_Health_Simulation/
│
├── Executer.java        # 🚀 Main entry point — handles user onboarding & menu loop
├── Assistant.java       # 🤖 Core assistant — orchestrates sessions, moods & exercises
├── User.java            # 👤 User model — stores name and mood history (ArrayList)
├── MoodTracker.java     # 🎭 Mood input — prompts user for current emotional state
├── QuoteProvider.java   # 💬 Quote engine — serves random motivational quotes
└── CalmActivity.java    # 🧘 Breathing exercise — timed guided relaxation routine
```

### Class Relationships

```mermaid
classDiagram
    class Executer {
        +main(String[] args)
    }
    class Assistant {
        -User user
        -CalmActivity ca
        -QuoteProvider qp
        -MoodTracker mt
        +startSession(Scanner sc)
        +showMoodHistory()
    }
    class User {
        -String name
        -ArrayList~String~ moodHistory
        +getName() String
        +getMoodHistory() ArrayList~String~
        +addMoodHistory(String currentMood)
    }
    class MoodTracker {
        +askMood(Scanner sc, User user) String
    }
    class QuoteProvider {
        -String[] quotes
        +getRandomQuote() String
    }
    class CalmActivity {
        +breathingExercise()
    }

    Executer --> Assistant : creates
    Executer --> User : creates
    Assistant --> User : uses
    Assistant --> CalmActivity : uses
    Assistant --> QuoteProvider : uses
    Assistant --> MoodTracker : uses
```

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 8** or higher installed on your system
- A terminal / command prompt

### Installation & Run

```bash
# 1. Clone the repository
git clone https://github.com/Ritikkumar2525/Mental_Health_Simulation.git

# 2. Navigate to the project directory
cd Mental_Health_Simulation

# 3. Compile all Java files
javac -d . *.java

# 4. Run the application
java Mental_Health_Simulation.Executer
```

---

## 🎮 How It Works

### Application Flow

```mermaid
flowchart TD
    A[🚀 Start Application] --> B[Enter Your Name]
    B --> C[📋 Check-in Menu]
    C --> D{Choose Option}
    D -->|1. Start Session| E[🎭 How are you feeling?]
    E --> F[Select Mood]
    F --> G[📝 Log Mood to History]
    G --> H[💬 Receive Motivational Quote]
    H --> I{Want Breathing Exercise?}
    I -->|Yes| J[🧘 Guided Breathing<br>3 Rounds × 8 seconds]
    I -->|No| K[Session Complete ✅]
    J --> K
    K --> C
    D -->|2. Show Mood History| L[📊 Display All Logged Moods]
    L --> C
    D -->|3. Terminate| M[👋 Goodbye Message]
```

### Sample Session

```
Hii, what is your name?
> Ritik

*** Checkin Menu ***
1. Start Session
2. Show Mood History
3. Terminate Session
> 1

Hii Ritik, how are you feeling today?
"Option: Happy, Sad, Anxious, Angry, Tired, Excited, Okay"
Your mood :
> Happy

Logging the mood history
"You are braver than you believe, stronger than you seem, and smarter than you think. - A.A. Milne"

Would you like to do some Exercise? (yes/no):
> yes

We will start with a simple breathing exercise.
Breath in...
Hold...
Breath out...
(repeats 3 times)
Great job! I hope you feel more relaxed now.
```

---

## 🔧 Technical Details

| Aspect | Details |
|--------|---------|
| **Language** | Java |
| **Paradigm** | Object-Oriented Programming (OOP) |
| **Design Pattern** | Composition over Inheritance |
| **Data Structures** | `ArrayList<String>` for mood history, `String[]` for quotes |
| **Concurrency** | `Thread.sleep()` for timed breathing exercises |
| **I/O** | `Scanner` for console input, `System.out` for output |
| **Randomization** | `java.util.Random` for quote selection |

### Key OOP Concepts Demonstrated

- **Encapsulation** — Private fields with public getters in `User` class
- **Composition** — `Assistant` composes `MoodTracker`, `QuoteProvider`, and `CalmActivity`
- **Single Responsibility** — Each class has one focused purpose
- **Modular Design** — Clean separation of concerns across 6 classes

---

## 🌟 Motivational Quotes Included

> *"The greatest glory in living lies not in never falling, but in rising every time we fall."* — Nelson Mandela

> *"The only impossible journey is the one you never begin."* — Tony Robbins

> *"In the middle of every difficulty lies opportunity."* — Albert Einstein

> *"What lies behind us and what lies before us are tiny matters compared to what lies within us."* — Ralph Waldo Emerson

> *"You are braver than you believe, stronger than you seem, and smarter than you think."* — A.A. Milne

---

## 🛠️ Future Enhancements

- [ ] Add mood-based personalized recommendations
- [ ] Implement journaling feature for daily reflections
- [ ] Add data persistence using file I/O or database
- [ ] Include more calming activities (progressive muscle relaxation, visualization)
- [ ] Build a GUI version using JavaFX or Swing
- [ ] Add mood analytics with trend charts
- [ ] Integrate more comprehensive quote categories

---

## 🤝 Contributing

Contributions are welcome! Feel free to:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/AmazingFeature`)
3. **Commit** your changes (`git commit -m 'Add some AmazingFeature'`)
4. **Push** to the branch (`git push origin feature/AmazingFeature`)
5. **Open** a Pull Request

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 👨‍💻 Author

**Ritik Kumar**

- GitHub: [@Ritikkumar2525](https://github.com/Ritikkumar2525)

---

<div align="center">

### 💚 *"Your mental health matters. Take a moment to breathe."*

⭐ **If you found this helpful, please give it a star!** ⭐

</div>
