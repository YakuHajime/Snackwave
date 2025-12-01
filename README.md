A simple Android application that helps users track home ingredients and discover recipes they can make with what they already have.

This project was upgraded significantly from Assignment 2 and now includes UI improvements, new features, Firebase security rules, a custom launcher icon, and version control through GitHub.

Upgrades Since Assignment 2
1. Navigation Drawer (NEW)

A complete left-side navigation drawer was added with the following sections:

Home

Ingredients

Recipes

Logout

This improves user experience and app navigation compared to Assignment 2.

2. UI & UX Improvements

Home screen redesigned (padding, layout, icons, colors)

Cleaner buttons with Material color themes

Centered layout and improved spacing

Ingredient list now uses cards rather than default list

New splash screen added before login

Navigation drawer uses custom icons

Result: the app now looks modern, clean, and easier to use.

3. New Functional Features
   Hold to Delete Ingredient

Long-press any ingredient to delete instantly.

   Edit Ingredient

Custom dialog appears to edit name, quantity, or unit.

   Recipe Generator (Offline)

The app matches the user’s ingredients to a set of offline recipes and shows:

“You have all ingredients!”

  Case-Insensitive Matching

Ingredients like Egg and egg are treated the same.

   Custom Adapter for Ingredient List

Replaced default ListView with a custom layout card.

4. Splash Screen (NEW)

A modern intro screen featuring:

SnackWave logo

App name

Brief loading pause

Automatic transition to login

5. Firebase Firestore Security 

The database is now fully secured.
Only the authenticated user can read/write their own ingredients.
This prevents public access and ensures proper data ownership.

6. Custom Launcher Icon (REQUIRED)

Replaced the default Android logo.
Created custom icon using Image Asset Studio


efore vs After (Assignment 2 → 3)


![Screenshot 2025-11-16 223652.png](app/Screenshots/Screenshot%202025-11-16%20223652.png)
![Screenshot 2025-11-16 223707.png](app/Screenshots/Screenshot%202025-11-16%20223707.png)
![Screenshot 2025-11-16 223727.png](app/Screenshots/Screenshot%202025-11-16%20223727.png)
![Screenshot 2025-11-16 223733.png](app/Screenshots/Screenshot%202025-11-16%20223733.png)
![Screenshot 2025-11-16 223752.png](app/Screenshots/Screenshot%202025-11-16%20223752.png)
<img width="274" height="596" alt="Screenshot 2025-11-16 223727" src="https://github.com/user-attachments/assets/6974802f-d891-4a75-8c53-155c99f1f41d" />
<img width="281" height="603" alt="Screenshot 2025-11-16 223707" src="https://github.com/user-attachments/assets/4810a4ed-e258-4e06-8808-ff6cafa7e0e3" />
<img width="272" height="601" alt="Screenshot 2025-11-16 223652" src="https://github.com/user-attachments/assets/bbd6aa19-e4e9-44cb-8757-dd653960dc55" />
<img width="272" height="611" alt="Screenshot 2025-11-16 223752" src="https://github.com/user-attachments/assets/d240d873-d222-4074-8b8d-e4bcff8c84b0" />
<img width="272" height="600" alt="Screenshot 2025-11-16 223733" src="https://github.com/user-attachments/assets/bc84ae9a-aad1-43c6-975b-3ef0855b7daf" />




after and new screenshots:

<img width="279" height="615" alt="image" src="https://github.com/user-attachments/assets/4b54f5e7-3887-4562-8dd4-4b1de82221e8" />

VIDEO RECORDING:
https://github.com/user-attachments/assets/0e0796bd-3e34-40b8-852f-e4f74a228582

<img width="288" height="616" alt="image" src="https://github.com/user-attachments/assets/59a17629-247f-45e8-9fdf-696c965328b1" />

<img width="310" height="621" alt="image" src="https://github.com/user-attachments/assets/f7a87bea-c97c-4aba-9b44-05caecdea599" />
<img width="303" height="149" alt="image" src="https://github.com/user-attachments/assets/e74e5684-6e90-44ac-8e83-0638fb83326c" />

<img width="330" height="630" alt="image" src="https://github.com/user-attachments/assets/e5287bef-78a6-4237-b677-a6a1d2eec2ad" />


Technologies Used

Kotlin

Android Studio

Firebase Authentication

Firebase Firestore

Material Design Components

Navigation Drawer


How to Run the App

Clone the repository:

git clone https://github.com/YakuHajime/Snackwave.git


Open project in Android Studio

Connect or create a Firebase project
Add your own google-services.json

Run the app on an emulator or real device

Create an account → log in → start adding ingredients






![img.png](img.png)
