# FitWear - Fitness Tracking App

A personalized sportswear recommendation Android application that provides tailored fitness gear suggestions based on user activities and location patterns.

## Features

### Core Functionality
- **Personalized Recommendations**: Get sportswear suggestions based on your fitness activities
- **Location-Based Insights**: Receive recommendations based on your gym, beach, and pool visit patterns
- **Activity Tracking**: Support for multiple fitness activities including gym, swimming, hiking, running, and beach activities
- **User Profiling**: Customizable user profiles with age and activity preferences

### Key Components
- **Onboarding Flow**: Welcome screen, age input, activity selection, and location permissions
- **Dashboard**: Main interface displaying personalized recommendations
- **Profile Management**: View and edit user preferences and location statistics
- **Recommendation Engine**: Smart algorithm that generates relevant product suggestions
- **Location Services**: Background location tracking for activity pattern analysis

## Technical Specifications

### Requirements
- **Minimum SDK**: Android 7.0 (API level 24)
- **Target SDK**: Android 14 (API level 36)
- **Compile SDK**: Android 14 (API level 36)
- **Java Version**: 11

### Dependencies
- AndroidX AppCompat
- Material Design Components
- ConstraintLayout
- RecyclerView
- Navigation Components
- Google Play Services Location
- Gson for JSON processing

### Permissions
- `INTERNET` - For potential future online features
- `ACCESS_FINE_LOCATION` - Precise location tracking
- `ACCESS_COARSE_LOCATION` - Approximate location tracking
- `ACCESS_BACKGROUND_LOCATION` - Background location services

## Project Structure

```
FitnessTrackingApp/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/fitnesstrackingapp/
│   │   │   │   ├── MainActivity.java              # App entry point
│   │   │   │   ├── WelcomeActivity.java          # Onboarding welcome screen
│   │   │   │   ├── AgeInputActivity.java         # Age input during setup
│   │   │   │   ├── ActivitySelectionActivity.java # Activity preference selection
│   │   │   │   ├── LocationPermissionActivity.java # Location permission request
│   │   │   │   ├── DashboardActivity.java        # Main dashboard
│   │   │   │   ├── ProfileActivity.java          # User profile management
│   │   │   │   ├── RecommendationDetailActivity.java # Product detail view
│   │   │   │   ├── DataManager.java              # Data persistence
│   │   │   │   ├── UserProfile.java              # User data model
│   │   │   │   ├── LocationService.java          # Location tracking service
│   │   │   │   ├── LocationStats.java            # Location statistics model
│   │   │   │   ├── RecommendationEngine.java     # Recommendation algorithm
│   │   │   │   ├── Recommendation.java           # Recommendation data model
│   │   │   │   └── RecommendationAdapter.java    # RecyclerView adapter
│   │   │   ├── res/
│   │   │   │   ├── layout/                       # Activity layouts (XML)
│   │   │   │   ├── values/                       # Strings, colors, themes
│   │   │   │   ├── drawable/                     # App icons and graphics
│   │   │   │   ├── font/                         # Custom fonts (Poppins)
│   │   │   │   └── xml/                          # Backup and data extraction rules
│   │   │   └── AndroidManifest.xml               # App configuration
│   │   ├── androidTest/                          # Instrumented tests
│   │   └── test/                                 # Unit tests
│   ├── build.gradle                              # App-level build configuration
│   └── proguard-rules.pro                        # ProGuard configuration
├── gradle/
│   ├── wrapper/                                  # Gradle wrapper files
│   └── libs.versions.toml                        # Dependency versions
├── build.gradle                                  # Project-level build configuration
├── gradle.properties                             # Gradle properties
├── settings.gradle                               # Project settings
└── README.md
```

## Setup Requirements

### Development Environment
1. **Java Development Kit (JDK)**
   - JDK 11 or higher
   - Download from [Oracle](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) or [OpenJDK](https://openjdk.java.net/)
   - Set JAVA_HOME environment variable

2. **Android Studio**
   - Android Studio Flamingo (2022.2.1) or later
   - Download from [Android Developer](https://developer.android.com/studio)
   - Install with default settings

3. **Android SDK**
   - SDK Platform: Android 14 (API level 36)
   - SDK Build-Tools: 34.0.0 or later
   - Android SDK Platform-Tools
   - Google Play Services

### Project Setup
1. **Clone/Download Project**
   ```bash
   git clone <repository-url>
   cd FitnessTrackingApp
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to project folder and select it
   - Wait for Gradle sync to complete

3. **Configure SDK**
   - Go to File → Project Structure
   - Set Project SDK to Android API 36
   - Ensure Gradle JDK is set to JDK 11+

## How to Compile and Run

### Using Android Studio (Recommended)
1. **Build Project**
   - Click Build → Make Project (Ctrl+F9)
   - Or click the hammer icon in toolbar

2. **Run on Device/Emulator**
   - Connect Android device (API 24+) or start emulator
   - Click Run → Run 'app' (Shift+F10)
   - Or click the green play button

3. **Generate APK**
   - Build → Build Bundle(s)/APK(s) → Build APK(s)
   - APK will be generated in `app/build/outputs/apk/debug/`

### Using Command Line
1. **Build Debug APK**
   ```bash
   ./gradlew assembleDebug
   ```

2. **Install on Connected Device**
   ```bash
   ./gradlew installDebug
   ```

3. **Build and Install**
   ```bash
   ./gradlew build
   ./gradlew installDebug
   ```

### Troubleshooting
- **Gradle Sync Issues**: File → Invalidate Caches and Restart
- **SDK Not Found**: Update SDK path in local.properties
- **Build Errors**: Clean project (Build → Clean Project) then rebuild

### First Launch
1. Complete the onboarding process:
   - Enter your age (13-100)
   - Select your fitness activities
   - Grant location permissions (optional)
2. View personalized recommendations on the dashboard
3. Access your profile to view location statistics and modify preferences

## App Flow

1. **Splash/Main Activity**: Checks onboarding status and redirects accordingly
2. **Onboarding Flow**: 
   - Welcome screen
   - Age input
   - Activity selection
   - Location permission request
3. **Dashboard**: Displays personalized recommendations
4. **Profile**: Shows user data and location statistics
5. **Recommendation Details**: Detailed view of suggested products

## Recommendation Algorithm

The app generates recommendations based on:
- **Activity Preferences**: Products matching selected fitness activities
- **Location Patterns**: Suggestions based on frequent venue visits
- **Age Appropriateness**: Age-suitable product recommendations
- **Priority Scoring**: Recommendations ranked by relevance

### Supported Activities
- Gym/Fitness
- Swimming
- Hiking
- Running
- Beach Activities

### Product Categories
- Tops (T-shirts, compression wear, rash guards)
- Bottoms (shorts, pants, swimwear)
- Footwear (running shoes, hiking boots, sandals)
- Accessories (bags, towels, goggles, hats)

## Privacy & Data

- Location data is stored locally on the device
- No personal data is transmitted to external servers
- Users can disable location tracking at any time
- All data can be reset through the profile settings

