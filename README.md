# GateGaurd

An Android app built with Kotlin that demonstrates email and password authentication and role-based navigation. Firebase Authentication verifies each account. Cloud Firestore stores the profile that determines which welcome screen opens after sign-in.

## How it works

1. A new user enters their name, email address and password.
2. Firebase Authentication creates the account. The app saves a profile in Cloud Firestore under `users/{uid}` with the default role `user`.
3. After sign-in, the app reads the profile using the authenticated account's UID and checks the role.

| Firestore role | Intended destination |
| --- | --- |
| `user` | User dashboard showing “Welcome, User!” |
| `admin` | Admin dashboard showing “Welcome, Admin!” |
| Unrecognized value | An “Unknown role” message |

Both dashboards currently display welcome messages. The project focuses on the sign-up and sign-in flow.

## Run locally

Use Android Studio with Android SDK 36 and an emulator or device running Android 6.0 (API 23) or later.

1. Open the repository root in Android Studio.
2. Create a Firebase project and register an Android app with the package name `com.example.gategaurd`.
3. Download your project's `google-services.json` and place it in `app/`. Keep your local configuration out of version control.
4. Enable Email/Password sign-in in Firebase Authentication.
5. Create a Cloud Firestore database. Configure and test rules that allow users to create their own profile with the role `user` and read their own profile. Prevent clients from granting themselves admin privileges. No Firestore rules file is included in this repository.
6. Check that both dashboard activities are registered in `app/src/main/AndroidManifest.xml`. If missing, add these declarations inside the existing `<application>` element.

   ```xml
   <activity android:name=".AdminDashboardActivity" android:exported="false" />
   <activity android:name=".UserDashboardActivity" android:exported="false" />
   ```

7. Sync Gradle, choose a device and run the app.

## Test both roles

Register a test account and sign in. Confirm that the user welcome screen opens. Close the app, then use the Firebase console to change the test account's `role` field to `admin` in `users/{uid}`. Relaunch and sign in again to check the admin welcome screen.

## Security scope

The dashboard selection happens on the device. It controls which screen a user sees. Access to protected data must be enforced independently through Firestore Security Rules or a trusted backend. Keep role changes under administrator control.

## Author

Chaitanya Vishe
