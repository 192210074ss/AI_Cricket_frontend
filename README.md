# AI Cricket Performance App - Complete Setup Guide

## Overview

This is a cricket performance analysis app that helps cricket players improve their game. The app has two parts:
1. A mobile app that runs on Android phones - players use this to record their cricket videos
2. A server that runs on your computer - this analyzes the videos and gives feedback

The mobile app lets users record cricket videos (batting or bowling), upload them to the server, and get detailed feedback on their technique. The server uses artificial intelligence to analyze the videos and provide suggestions for improvement.

## Project Structure

The project contains two main parts:

AI_Cricket/
- app/ folder contains the Android mobile application (this is what users see on their phone)
  - src/main/java/com/example/aicricket/ contains the main app code
    - MainActivity.kt is the main app file
    - ui/ folder has all the screens and buttons
    - data/ folder handles communication with the server
  - src/main/res/ has images, layouts, and other resources
- backend/ folder contains the server code (this runs on your computer)
  - api/ folder has the server endpoints that the phone app talks to
  - config/ folder has database connection settings
  - models/ folder has data structures
  - utils/ folder has helper functions
  - database/ folder has the database setup file
- build.gradle.kts and settings.gradle.kts are Android project configuration files

## What Technologies Are Used

### Mobile App (What runs on your phone)
- Kotlin programming language
- Jetpack Compose for the user interface
- CameraX for recording videos
- Retrofit for talking to the server
- OkHttp for internet connections
- Gson for handling data
- ExoPlayer for playing videos

### Server (What runs on your computer)
- PHP programming language (version 7.4 or higher)
- MySQL database for storing information
- PDO for connecting to the database
- JWT for user login security
- RESTful API for communication between phone and server

## Step-by-Step Setup Instructions

This guide will help you set up the cricket performance app from scratch. Even if you're new to programming, you can follow these steps to get everything working.

### Part 1: Setting Up the Server (Backend) with XAMPP

XAMPP is a free software that turns your computer into a web server. This is where the cricket analysis will happen.

#### Step 1: Install XAMPP

**For Windows:**
1. Download XAMPP from https://www.apachefriends.org/
2. Install to the default location: C:\xampp\
3. Run XAMPP Control Panel as Administrator

#### Step 2: Start XAMPP Services

1. Open XAMPP Control Panel
2. Start Apache service (click Start button)
3. Start MySQL service (click Start button)
4. Verify both services show "Running" status

#### Step 3: Deploy Backend Files to XAMPP

**Deploy Backend Files to XAMPP (Windows):**
1. Navigate to C:\xampp\htdocs\
2. Create a new folder named: ai-cricket-backend
3. Copy all files from the backend/ directory to C:\xampp\htdocs\ai-cricket-backend\
4. Make sure the following files and folders exist in XAMPP:
   
   C:\xampp\htdocs\ai-cricket-backend\
   - api/ folder containing:
     - auth.php (handles user login)
     - upload.php (handles video uploads)
     - analysis.php (handles video analysis)
   - config/ folder containing:
     - database.php (database connection settings)
   - models/ folder containing:
     - User.php (user data handling)
     - VideoUpload.php (video data handling)
     - AnalysisResult.php (analysis results handling)
   - utils/ folder containing:
     - jwt_utils.php (security functions)
   - database/ folder containing:
     - schema.sql (database structure file)
   - uploads/ folder containing:
     - videos/ folder (where uploaded videos are stored)
   - index.php (main server file)
   - .htaccess (server configuration file)

#### Step 3.1: Configure PHP Code for XAMPP

1. Check PHP configuration in database.php:
   - Open the file: ai-cricket-backend/config/database.php
   - Make sure the database settings match XAMPP defaults:
     
     private $host = "localhost";
     private $db_name = "ai_cricket_db";
     private $username = "root";
     private $password = "";  (Empty for XAMPP default)

2. Check .htaccess file is present for URL rewriting:
   - File location: ai-cricket-backend/.htaccess
   - This enables clean API URLs like /api/v1/auth/login

3. Ensure uploads directory has write permissions:
   - Right-click uploads folder > Properties > Security > Edit > Add write permissions for all users

#### Step 4: Setup MySQL Database

1. Open your web browser
2. Go to: http://localhost/phpmyadmin
3. Click "New" in the left sidebar
4. Create database name: ai_cricket_db
5. Click "Create"
6. Select the ai_cricket_db database
7. Click "Import" tab
8. Choose file: backend/database/schema.sql
9. Click "Go" to import the database schema

#### Step 5: Test Backend Code Execution in XAMPP

1. **Test Basic PHP Execution:**
   - Open browser and go to: http://localhost/ai-cricket-backend/
   - You should see a JSON response with API information
   - This confirms PHP code is running correctly in XAMPP

2. **Verify Database Connection:**
   - Check that database_status shows "connected"
   - If it shows "failed", verify MySQL service is running and database exists

3. **Test File Upload Functionality:**
   - Verify upload_directory shows "writable"
   - If not writable, check folder permissions (Step 3.1 above)

4. **Test Individual API Endpoints:**
   - Test auth endpoint: http://localhost/ai-cricket-backend/api/auth.php
   - Test upload endpoint: http://localhost/ai-cricket-backend/api/upload.php
   - Test analysis endpoint: http://localhost/ai-cricket-backend/api/analysis.php
   - Each should return a JSON response (may show method not allowed for GET requests)

5. **Check XAMPP Error Logs (if issues occur):**
   - Windows: C:\xampp\apache\logs\error.log
   - Linux: /opt/lampp/logs/error_log
   - Look for PHP errors or database connection issues

#### Step 5.1: How the Code Runs in XAMPP

**Understanding the Execution Flow:**
1. **Apache Web Server** serves the PHP files from htdocs/ai-cricket-backend/
2. **URL Rewriting** via .htaccess converts clean URLs to PHP file calls
3. **PHP Engine** executes the backend code when requests are made
4. **MySQL Database** stores and retrieves data through PDO connections
5. **File System** handles video uploads in the uploads/ directory

**How a Request Works (Example):**

When the mobile app wants to log in a user, here's what happens:

1. Mobile App sends request to: http://your-ip/ai-cricket-backend/api/v1/auth/login
2. Apache Web Server (XAMPP) receives the request
3. .htaccess file converts the clean URL to the actual PHP file
4. PHP File (api/auth.php) processes the login request
5. Database Connection (config/database.php) connects to MySQL
6. User Model (models/User.php) checks if the user exists and password is correct
7. JSON Response is sent back to the Mobile App with success or failure

## Running XAMPP Backend Server

### Step 1: Start XAMPP Services
**CRITICAL: Do this FIRST before testing anything**

1. **Open XAMPP Control Panel**
   - Windows: Run as Administrator
   - Linux: Use sudo /opt/lampp/manager-linux-x64.run

2. **Start Required Services:**
   - Apache - Click "Start" (must show "Running")
   - MySQL - Click "Start" (must show "Running")

3. **Verify Services are Running:**
   - Both Apache and MySQL should show green "Running" status
   - If any service fails to start, check port conflicts (usually port 80 or 3306)

### Step 2: Verify Backend is Working
1. Open browser
2. Go to: http://localhost/ai-cricket-backend/
3. Should see JSON response with API information
4. Check database_status: "connected"
5. Check upload_directory: "writable"

### Step 3: Keep XAMPP Running
- **IMPORTANT**: Keep XAMPP Control Panel open and services running
- Do NOT close XAMPP while testing the mobile app
- If you close XAMPP, restart both Apache and MySQL services

## Testing with Postman

### Step 1: Install and Setup Postman
1. **Download Postman** from https://www.postman.com/downloads/
2. **Install and create free account** (optional but recommended)
3. **Import API Collection:**
   - Open Postman
   - Click "Import" button
   - Select file: `backend/AI_Cricket_API.postman_collection.json`
   - Collection will appear in left sidebar

### Step 2: Test Backend APIs with Postman
**PREREQUISITE: XAMPP must be running with Apache and MySQL started**

#### Test 1: Health Check
GET http://localhost/ai-cricket-backend/
Expected: JSON response with API information

#### Test 2: User Registration
POST http://localhost/ai-cricket-backend/api/auth.php
Body (JSON):
{
    "email": "test@example.com",
    "name": "Test User",
    "phone": "1234567890",
    "role": "player"
}
Expected: Success response with user ID

#### Test 3: Video Upload
POST http://localhost/ai-cricket-backend/api/upload.php
Body: Form-data with video file
Expected: Upload success with file path

#### Test 4: Analysis Request
POST http://localhost/ai-cricket-backend/api/analysis.php
Body (JSON):
{
    "video_url": "path/to/uploaded/video.mp4",
    "skill_type": "batting",
    "analysis_type": ["head_stability", "shot_pose"]
}
Expected: Analysis results or processing status

### Step 3: Postman Testing Workflow
1. **Start XAMPP** (Apache + MySQL running)
2. **Open Postman**
3. **Select AI Cricket API collection**
4. **Run tests in order:**
   - Health Check → User Registration → Video Upload → Analysis
5. **Verify all responses** show success status
6. **Check database** in phpMyAdmin for created records

### Step 4: Troubleshooting Postman Issues
- **Connection Refused**: Check XAMPP Apache is running
- **Database Errors**: Check XAMPP MySQL is running
- **File Upload Fails**: Check uploads/ folder permissions
- **404 Errors**: Verify .htaccess file exists in backend folder

## Complete Startup Sequence

### The Correct Order (FOLLOW THIS EXACTLY):
1. Start XAMPP (Apache + MySQL)
2. Test backend with browser (http://localhost/ai-cricket-backend/)
3. Test APIs with Postman
4. Open Android Studio
5. Run mobile app
6. Test complete workflow

### Part 2: Network Setup (Connecting Your Phone to Your Computer)

This section helps your phone talk to the server running on your computer. Both devices need to be on the same WiFi network.

#### Step 1: Find Your Computer's IP Address

**For Windows:**
1. Open Command Prompt
2. Type: ipconfig
3. Look for "IPv4 Address" under your WiFi adapter
4. Note the IP address (usually starts with 192.168.x.x)

**For Linux:**
1. Open terminal
2. Type: hostname -I
3. Note the first IP address shown

#### Step 2: Update Android App Configuration

1. Open the file: app/src/main/java/com/example/aicricket/data/api/ApiModule.kt
2. Find the line with COMPUTER_IP
3. Replace the IP address with your computer's actual IP address:

   Open this line in the file:
   private const val COMPUTER_IP = "192.168.1.100"
   
   Change "192.168.1.100" to your actual computer's IP address that you found in Step 1.

#### Step 3: Update Network Security Configuration

1. Open: app/src/main/res/xml/network_security_config.xml
2. Add your computer's IP address to the domain list:

   Find a line that looks like this:
   <domain includeSubdomains="true">192.168.1.100</domain>
   
   If it doesn't exist, add it. Replace "192.168.1.100" with your actual computer's IP address.

### Part 3: Setting Up the Mobile App (Android Studio)

Android Studio is the software used to build and install Android apps. We'll use it to put the cricket app on your phone.

#### Step 1: Install Android Studio

1. Download Android Studio from https://developer.android.com/studio
2. Install with default settings
3. Launch Android Studio

#### Step 2: Open the Project

1. Click "Open an Existing Project"
2. Navigate to the AI_Cricket folder
3. Select the folder and click "OK"
4. Wait for Gradle sync to complete (this may take several minutes)

#### Step 3: Configure for Real Device Testing

**Enable Developer Options on Your Phone:**
1. Go to Settings > About Phone
2. Find "Build Number" and tap it 7 times rapidly
3. Enter your PIN/password when prompted
4. You'll see "Developer mode enabled"

**Enable USB Debugging:**
1. Go back to main Settings
2. Find "Developer Options" (now visible)
3. Toggle "Developer Options" ON
4. Find "USB Debugging" and toggle it ON
5. Confirm when prompted

#### Step 4: Connect Your Phone

1. Connect your phone to the computer via USB cable
2. On your phone, select "File Transfer (MTP)" mode
3. Allow USB debugging when the popup appears
4. Check "Always allow from this computer"

#### Step 5: Run the App

1. In Android Studio, look at the device dropdown (top toolbar)
2. Select your phone from the list
3. Click the "Run" button (green play icon)
4. The app will build, install, and launch on your phone

### Part 4: Testing the Server (Using Postman)

Postman is a free tool that lets you test if your server is working correctly. Think of it as a way to send fake requests to your server to make sure it responds properly.

#### Step 1: Install Postman

1. Download Postman from https://www.postman.com/downloads/
2. Install and create a free account
3. Launch Postman

#### Step 2: Import API Collection

1. In Postman, click "Import"
2. Select the file: backend/AI_Cricket_API.postman_collection.json
3. The collection will be imported with all API endpoints

#### Step 3: Set Environment Variables

1. Click the gear icon (top right) and select "Manage Environments"
2. Click "Add" to create a new environment
3. Add these variables:
   - base_url: http://your-computer-ip/ai-cricket-backend
   - user_token: (leave empty initially)

#### Step 4: Test API Endpoints

**Test Health Check:**
1. Select "API Health Check" request
2. Click "Send"
3. Verify you get a 200 OK response with API information

**Test User Registration:**
1. Select "Register User" request
2. Update the request body with test user data
3. Click "Send"
4. Copy the token from the response

**Test Authentication:**
1. Select "Login User" request
2. Use the same credentials from registration
3. Click "Send"
4. Verify you receive a valid JWT token

### Part 5: Complete Testing Workflow

#### Step 1: Verify Backend Connectivity

1. Ensure XAMPP Apache and MySQL services are running
2. Test backend URL in browser: http://your-ip/ai-cricket-backend/
3. Verify database connection is working

#### Step 2: Test Mobile App Connectivity

1. Ensure your phone and computer are on the same WiFi network
2. Open browser on your phone
3. Navigate to: http://your-computer-ip/ai-cricket-backend/
4. Verify you can see the API response

#### Step 3: Test Complete App Workflow

1. Launch the app on your phone
2. Navigate through: Dashboard > Skill Selection
3. Test video recording functionality
4. Verify camera permissions are granted
5. Test video upload to backend
6. Check analysis results display

## Troubleshooting Common Issues

### Backend Issues

**XAMPP Services Won't Start:**
- Run XAMPP Control Panel as Administrator
- Check if ports 80 and 3306 are free
- Disable Skype (it uses port 80)

**Database Connection Failed:**
- Verify MySQL service is running
- Check database name is exactly: ai_cricket_db
- Ensure schema.sql was imported correctly

**Backend Not Accessible:**
- Check Apache service is running
- Verify files are in correct htdocs directory
- Check Windows Firewall settings

### Android App Issues

**Phone Not Detected in Android Studio:**
- Try a different USB cable
- Enable "Install via USB" in Developer Options
- Restart Android Studio
- Revoke USB debugging authorizations and reconnect

**App Crashes on Launch:**
- Check Logcat in Android Studio for error messages
- Verify network connectivity
- Ensure COMPUTER_IP is correctly set
- Check that both devices are on same WiFi

**Network Connection Failed:**
- Verify both phone and computer on same WiFi network
- Test backend URL in phone's browser
- Check network security configuration
- Update IP address in ApiModule.kt

### API Testing Issues

**Postman Requests Fail:**
- Verify base_url is correct in environment variables
- Check XAMPP services are running
- Test backend URL directly in browser first
- Ensure proper request headers are set

## Application Features

### User Authentication
- User registration and login
- JWT token-based authentication
- User profile management

### Video Analysis
- Video recording using device camera
- Upload videos to backend for analysis
- Real-time analysis progress tracking
- Detailed feedback on batting and bowling techniques

### Performance Tracking
- User progress history
- Analysis results storage
- Performance statistics and trends

### Cricket Skills Analysis
- Batting analysis: head stability, shot pose detection
- Bowling analysis: release time and speed detection
- Comprehensive feedback and scoring system

## API Endpoints

### Authentication
- POST /api/v1/auth/register - Register new user
- POST /api/v1/auth/login - User login
- GET /api/v1/auth/profile - Get user profile
- PUT /api/v1/auth/profile - Update user profile

### Video Analysis
- POST /api/v1/analysis/upload - Upload video for analysis
- POST /api/v1/analysis/analyze - Analyze video from URL
- GET /api/v1/analysis/{id} - Get analysis results
- GET /api/v1/analysis/{id}/status - Get analysis status

### User Data
- GET /api/v1/user/{id}/history - Get user analysis history
- GET /api/v1/user/{id}/progress - Get user progress data

## Database Schema

The application uses the following main tables:
- users: User account information
- video_uploads: Video metadata and file information
- analysis_results: Analysis results and feedback
- batting_analysis: Detailed batting technique analysis
- bowling_analysis: Detailed bowling technique analysis
- user_progress: User performance tracking over time

## Security Considerations

- JWT tokens for secure authentication
- Input validation on all API endpoints
- SQL injection prevention using PDO prepared statements
- File upload validation and sanitization
- Network security configuration for development

## Running the Frontend (Android App)

### Prerequisites
1. **Android Studio** - Latest version with Android SDK
2. **Java 17** - Required for Android Gradle Plugin
3. **Real Android Device or Emulator** - For app testing

### Setup Steps

#### 1. Open Project in Android Studio
1. Launch Android Studio
2. Click "Open an Existing Project"
3. Navigate to the AI_Cricket folder
4. Wait for Gradle sync to complete

#### 2. Configure Java 17 (if needed)
File → Project Structure → SDK Location
Set Gradle JDK to Java 17

#### 3. Run the App

**Option A: Using Android Emulator**
1. Create/start an Android Virtual Device (AVD)
2. Click the "Run" button (green triangle)
3. Select your emulator
4. App will install and launch automatically

**Option B: Using Real Device**
1. Enable Developer Options on your phone
2. Enable USB Debugging
3. Connect phone via USB
4. Click "Run" and select your device
5. Follow the detailed guide in ANDROID_STUDIO_REAL_DEVICE_GUIDE.md

### App Flow
Welcome Screen → Onboarding (3 screens) → Create Account → 
Dashboard → Skill Selection → Video Recording → 
Analysis Progress → Analysis Results → Profile/Settings

### Network Configuration

#### For Android Emulator:
- Uses 10.0.2.2 automatically (no changes needed)
- ApiModule.kt detects emulator and uses correct IP

#### For Real Android Device:
**CRITICAL: You MUST update the IP address in the MOBILE APP CODE (not on PC)**

1. **Find Your Computer's IP Address:**
   - Windows: Open Command Prompt, type `ipconfig`
   - Look for IPv4 Address (usually 192.168.x.x)
   - Example: 192.168.1.100

2. **Update Mobile App Code in Android Studio:**
   - Open Android Studio with the AI Cricket project
   - Navigate to: `app/src/main/java/com/example/aicricket/data/api/ApiModule.kt`
   - Find line 18: `private const val COMPUTER_IP = "192.168.1.100"`
   - Replace "192.168.1.100" with YOUR computer's actual IP address
   - Save the file

3. **Rebuild the Mobile App:**
   - In Android Studio: Build → Clean Project
   - Then: Build → Rebuild Project
   - Run the app on your phone again

**IMPORTANT NOTE:** 
- You change the IP in the MOBILE APP code (Android Studio)
- You do NOT change anything on the PC/XAMPP side
- The PC runs XAMPP at localhost, mobile app connects to PC's IP

**Example IP Configuration:**
If your computer's IP is 192.168.0.105, change line 18 to:
`private const val COMPUTER_IP = "192.168.0.105"`

**Network Requirements:**
- Both computer and phone must be on the same WiFi network
- XAMPP backend must be running on your computer
- Firewall may need to allow connections on port 80

### Troubleshooting
- **Build Issues**: Clean and rebuild project
- **Network Errors**: Check backend is running and IP configuration
- **Permission Issues**: Grant camera and storage permissions when prompted

## Development Notes

- The app automatically detects emulator vs real device for API configuration
- Mock data is generated for offline testing
- Complete user journey implemented from welcome to analysis results
- Comprehensive error handling and logging throughout the application
- Modular architecture for easy maintenance and updates

This setup guide provides everything needed to run the AI Cricket Performance App from development through testing on real devices with full backend connectivity.
#   A I _ C r i c k e t _ f r o n t e n d  
 