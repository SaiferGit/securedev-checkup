# 🔐 Security Checkup

This is a simple Android app we built to help developers reflect on their security practices while writing software.

Instead of reading long guidelines or documents, the idea is to answer a short set of questions and quickly understand where you stand in terms of security awareness.

---

## 💡 Why we built this

In many cases, developers don’t intentionally ignore security; it just doesn’t come up often enough during daily work.

We wanted to explore a different approach:
- What if security could be treated like a quick self-check?
- What if developers could get immediate feedback on their habits?

This app is our attempt to make security more approachable and less overwhelming.

---

## 📱 What the app does

The app walks the user through a short questionnaire. The questions are based on common development stages:

- Design
- Implementation
- Testing and Code Review
- API Usage

Each question uses a simple scale (Never → Always), so it’s easy to answer without overthinking.

---

## 📊 After answering

Once the user completes the questions, the app:

- Calculates a score for each section
- Shows an overall security level (Low, Medium, High)
- Displays section-wise feedback
- Lets users tap cards to see recommendations

We also store results locally so we can show simple statistics like:
- Total number of submissions
- Average scores across users

---

## 🎨 Design approach

We tried to keep the UI:
- Clean and lightweight
- Visually engaging (wave header + blob buttons)
- Easy to use on different screen sizes

Some small touches we focused on:
- Smooth transitions between questions
- Clear selection feedback
- Minimal cognitive load for users

---

## ⚙️ How to run the app

### Option 1: Android Studio

1. Clone the repo:
   ```bash
   git clone https://github.com/your-username/security-checkup.git
   ```
2.	Open ```SecureDevCheckup``` folder in Android Studio
3.	Let Gradle sync
4.	Run it on emulator or real device

---

### Option 2: Install APK

1. Download the APK from the project repository (check the `apk/` folder or Releases section)

2. Transfer the APK to your Android device if needed

3. Enable **Install from Unknown Sources** in your device settings

4. Tap the APK file and install it

5. Open the app and start the checkup


---

## 🧱 Tech used

- Java (Android)
- XML layouts
- SQLite (for storing results locally)
- Material components
- MultiWaveHeader (for UI animation)


---

## 📄 About the project

This app was built as part of a course on usable privacy & security.  
The goal was to design something that makes security more understandable and practical for developers.


---

## 👥 Author

- Munshi Saifuzzaman

---

## App Snapshots
<table>
  <tr>
    <td style="text-align: center; font-weight: bold;"><img src="https://github.com/SaiferGit/securedev-checkup/blob/master/Images/splash_screen.jpeg" width="250">Splash Screen</td>
    <td style="text-align: center; font-weight: bold;"><img src="https://github.com/SaiferGit/securedev-checkup/blob/master/Images/welcome.jpeg" width="250">Welcome Screen</td>
    <td style="text-align: center; font-weight: bold;"><img src="https://github.com/SaiferGit/securedev-checkup/blob/master/Images/stat.jpeg" width="250">Statistics (stored locally)</td>
  </tr>
  <tr>
    <td style="text-align: center; font-weight: bold;"><img src="https://github.com/SaiferGit/securedev-checkup/blob/master/Images/question_screen.jpeg" width="250">Question (w/o selected)</td>
    <td style="text-align: center; font-weight: bold;"><img src="https://github.com/SaiferGit/securedev-checkup/blob/master/Images/question_while_selected.jpeg" width="250">Question (w/ selected)</td>
    <td style="text-align: center; font-weight: bold;"><img src="https://github.com/SaiferGit/securedev-checkup/blob/master/Images/final_report.jpeg" width="250">Security Report</td>
  </tr>
  <tr>
    <td style="text-align: center; font-weight: bold;"><img src="https://github.com/SaiferGit/securedev-checkup/blob/master/Images/final_report_flip.jpeg" width="250">Additional Details</td>
  </tr>
</table>