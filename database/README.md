# AI Cricket Database Setup

## Automatic Setup

This database setup is **fully automatic** - no manual SQL queries needed!

### Quick Start

1. **Place the files** in your web server directory (e.g., `htdocs` or `www` folder)
   - If using XAMPP: `C:\xampp\htdocs\database\`
   - If using WAMP: `C:\wamp64\www\database\`
   - If using Laragon: `C:\laragon\www\database\`

2. **Update database credentials** in `config.php` if needed:
   ```php
   define('DB_USERNAME', 'root');  // Your phpMyAdmin username
   define('DB_PASSWORD', '');      // Your phpMyAdmin password
   ```

3. **Run the setup script** by opening in your browser:
   ```
   http://localhost/database/auto_setup.php
   ```

4. **Done!** The database and all tables will be created automatically.

## Database Structure

The database includes the following tables:

### Core Tables
- **users** - User accounts and profiles
- **training_sessions** - Training session records
- **video_recordings** - Video files and metadata
- **ai_analysis_results** - AI analysis results
- **performance_metrics** - Performance tracking data

### Analysis Tables
- **batting_analysis** - Detailed batting performance metrics
- **bowling_analysis** - Detailed bowling performance metrics
- **fielding_analysis** - Detailed fielding performance metrics
- **fitness_analysis** - Fitness and health metrics

### Support Tables
- **app_settings** - Dynamic app configuration
- **notifications** - User notifications

## Features

✅ **Fully Automatic** - No manual SQL execution needed
✅ **Dynamic** - All tables support flexible data storage
✅ **Relationships** - Proper foreign keys and indexes
✅ **UTF-8 Support** - Full Unicode character support
✅ **Default Settings** - Pre-configured app settings
✅ **Safe** - Uses IF NOT EXISTS to prevent errors on re-run

## Usage in Android App

Use the `config.php` file to create API endpoints for your Android app:

```php
<?php
require_once 'config.php';

$conn = getDBConnection();

// Example: Get user data
$result = $conn->query("SELECT * FROM users WHERE id = 1");
$user = $result->fetch_assoc();

sendSuccessResponse($user);
?>
```

## Re-running Setup

You can safely run `auto_setup.php` multiple times. It uses `CREATE TABLE IF NOT EXISTS` so it won't create duplicates or cause errors.

## Troubleshooting

- **Connection Error**: Check your database credentials in `config.php`
- **Permission Error**: Make sure your MySQL user has CREATE DATABASE privileges
- **File Not Found**: Ensure files are in the correct web server directory


