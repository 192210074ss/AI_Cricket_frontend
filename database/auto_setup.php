<?php
/**
 * Automatic Database Setup for AI Cricket App
 * This script automatically creates the database and all tables
 * Just access this file via browser: http://localhost/database/auto_setup.php
 */

// Database configuration
$db_host = 'localhost';
$db_username = 'root';  // Change if needed
$db_password = '';      // Change if needed
$db_name = 'ai_cricket_db';

// Create connection without selecting database first
$conn = new mysqli($db_host, $db_username, $db_password);

// Check connection
if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

echo "<h2>AI Cricket Database Auto Setup</h2>";
echo "<p>Setting up database and tables...</p>";

// Create database if it doesn't exist
$create_db_sql = "CREATE DATABASE IF NOT EXISTS `$db_name` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
if ($conn->query($create_db_sql) === TRUE) {
    echo "<p style='color: green;'>✓ Database '$db_name' created or already exists</p>";
} else {
    echo "<p style='color: red;'>✗ Error creating database: " . $conn->error . "</p>";
    $conn->close();
    exit;
}

// Select the database
$conn->select_db($db_name);

// Function to execute SQL and show result
function executeSQL($conn, $sql, $description) {
    if ($conn->query($sql) === TRUE) {
        echo "<p style='color: green;'>✓ $description</p>";
        return true;
    } else {
        echo "<p style='color: red;'>✗ Error in $description: " . $conn->error . "</p>";
        return false;
    }
}

// ============================================
// CREATE TABLES
// ============================================

// 1. Users Table
$users_table = "CREATE TABLE IF NOT EXISTS `users` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `email` VARCHAR(255) NOT NULL UNIQUE,
    `name` VARCHAR(255) NOT NULL,
    `google_id` VARCHAR(255) NULL,
    `profile_image_url` TEXT NULL,
    `phone` VARCHAR(20) NULL,
    `date_of_birth` DATE NULL,
    `role` ENUM('player', 'coach', 'admin') DEFAULT 'player',
    `is_active` BOOLEAN DEFAULT TRUE,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX `idx_email` (`email`),
    INDEX `idx_google_id` (`google_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $users_table, "Users table created");

// 2. Training Sessions Table
$sessions_table = "CREATE TABLE IF NOT EXISTS `training_sessions` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `user_id` INT(11) NOT NULL,
    `session_type` ENUM('batting', 'bowling', 'fielding', 'fitness', 'mixed') NOT NULL,
    `title` VARCHAR(255) NOT NULL,
    `description` TEXT NULL,
    `location` VARCHAR(255) NULL,
    `start_time` DATETIME NOT NULL,
    `end_time` DATETIME NULL,
    `duration_seconds` INT(11) NULL,
    `status` ENUM('scheduled', 'in_progress', 'completed', 'cancelled') DEFAULT 'scheduled',
    `weather_conditions` VARCHAR(100) NULL,
    `notes` TEXT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `users`(`id`) ON DELETE CASCADE,
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_session_type` (`session_type`),
    INDEX `idx_start_time` (`start_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $sessions_table, "Training sessions table created");

// 3. Video Recordings Table
$videos_table = "CREATE TABLE IF NOT EXISTS `video_recordings` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `session_id` INT(11) NOT NULL,
    `user_id` INT(11) NOT NULL,
    `video_type` ENUM('batting', 'bowling', 'fielding', 'fitness') NOT NULL,
    `file_path` TEXT NOT NULL,
    `file_size_mb` DECIMAL(10,2) NULL,
    `duration_seconds` INT(11) NULL,
    `resolution` VARCHAR(20) NULL,
    `frame_rate` INT(11) NULL,
    `thumbnail_path` TEXT NULL,
    `is_processed` BOOLEAN DEFAULT FALSE,
    `upload_status` ENUM('uploading', 'completed', 'failed') DEFAULT 'uploading',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`session_id`) REFERENCES `training_sessions`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`) REFERENCES `users`(`id`) ON DELETE CASCADE,
    INDEX `idx_session_id` (`session_id`),
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_video_type` (`video_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $videos_table, "Video recordings table created");

// 4. AI Analysis Results Table
$ai_analysis_table = "CREATE TABLE IF NOT EXISTS `ai_analysis_results` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `video_id` INT(11) NOT NULL,
    `session_id` INT(11) NOT NULL,
    `user_id` INT(11) NOT NULL,
    `analysis_type` ENUM('batting', 'bowling', 'fielding', 'fitness') NOT NULL,
    `model_version` VARCHAR(50) NULL,
    `confidence_score` DECIMAL(5,2) NULL,
    `status` ENUM('pending', 'processing', 'completed', 'failed') DEFAULT 'pending',
    `raw_analysis_data` JSON NULL,
    `processed_at` DATETIME NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`video_id`) REFERENCES `video_recordings`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`session_id`) REFERENCES `training_sessions`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`) REFERENCES `users`(`id`) ON DELETE CASCADE,
    INDEX `idx_video_id` (`video_id`),
    INDEX `idx_session_id` (`session_id`),
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_analysis_type` (`analysis_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $ai_analysis_table, "AI analysis results table created");

// 5. Batting Analysis Details Table
$batting_analysis_table = "CREATE TABLE IF NOT EXISTS `batting_analysis` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `analysis_id` INT(11) NOT NULL,
    `stance_score` DECIMAL(5,2) NULL,
    `backlift_score` DECIMAL(5,2) NULL,
    `footwork_score` DECIMAL(5,2) NULL,
    `shot_selection_score` DECIMAL(5,2) NULL,
    `timing_score` DECIMAL(5,2) NULL,
    `overall_score` DECIMAL(5,2) NULL,
    `shots_played` INT(11) DEFAULT 0,
    `defensive_shots` INT(11) DEFAULT 0,
    `attacking_shots` INT(11) DEFAULT 0,
    `recommendations` TEXT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`analysis_id`) REFERENCES `ai_analysis_results`(`id`) ON DELETE CASCADE,
    INDEX `idx_analysis_id` (`analysis_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $batting_analysis_table, "Batting analysis table created");

// 6. Bowling Analysis Details Table
$bowling_analysis_table = "CREATE TABLE IF NOT EXISTS `bowling_analysis` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `analysis_id` INT(11) NOT NULL,
    `run_up_score` DECIMAL(5,2) NULL,
    `action_score` DECIMAL(5,2) NULL,
    `release_score` DECIMAL(5,2) NULL,
    `follow_through_score` DECIMAL(5,2) NULL,
    `overall_score` DECIMAL(5,2) NULL,
    `total_deliveries` INT(11) DEFAULT 0,
    `line_accuracy` DECIMAL(5,2) NULL,
    `length_accuracy` DECIMAL(5,2) NULL,
    `pace_avg_kmh` DECIMAL(5,2) NULL,
    `spin_rpm` DECIMAL(5,2) NULL,
    `recommendations` TEXT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`analysis_id`) REFERENCES `ai_analysis_results`(`id`) ON DELETE CASCADE,
    INDEX `idx_analysis_id` (`analysis_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $bowling_analysis_table, "Bowling analysis table created");

// 7. Fielding Analysis Details Table
$fielding_analysis_table = "CREATE TABLE IF NOT EXISTS `fielding_analysis` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `analysis_id` INT(11) NOT NULL,
    `positioning_score` DECIMAL(5,2) NULL,
    `movement_score` DECIMAL(5,2) NULL,
    `catching_score` DECIMAL(5,2) NULL,
    `throwing_score` DECIMAL(5,2) NULL,
    `overall_score` DECIMAL(5,2) NULL,
    `catches_attempted` INT(11) DEFAULT 0,
    `catches_successful` INT(11) DEFAULT 0,
    `throws_attempted` INT(11) DEFAULT 0,
    `throws_accurate` INT(11) DEFAULT 0,
    `recommendations` TEXT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`analysis_id`) REFERENCES `ai_analysis_results`(`id`) ON DELETE CASCADE,
    INDEX `idx_analysis_id` (`analysis_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $fielding_analysis_table, "Fielding analysis table created");

// 8. Fitness Analysis Details Table
$fitness_analysis_table = "CREATE TABLE IF NOT EXISTS `fitness_analysis` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `analysis_id` INT(11) NOT NULL,
    `endurance_score` DECIMAL(5,2) NULL,
    `speed_score` DECIMAL(5,2) NULL,
    `agility_score` DECIMAL(5,2) NULL,
    `strength_score` DECIMAL(5,2) NULL,
    `flexibility_score` DECIMAL(5,2) NULL,
    `overall_score` DECIMAL(5,2) NULL,
    `heart_rate_avg` INT(11) NULL,
    `heart_rate_max` INT(11) NULL,
    `calories_burned` INT(11) NULL,
    `distance_covered_km` DECIMAL(5,2) NULL,
    `recommendations` TEXT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`analysis_id`) REFERENCES `ai_analysis_results`(`id`) ON DELETE CASCADE,
    INDEX `idx_analysis_id` (`analysis_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $fitness_analysis_table, "Fitness analysis table created");

// 9. Performance Metrics Table
$metrics_table = "CREATE TABLE IF NOT EXISTS `performance_metrics` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `user_id` INT(11) NOT NULL,
    `session_id` INT(11) NULL,
    `metric_type` ENUM('batting', 'bowling', 'fielding', 'fitness', 'overall') NOT NULL,
    `metric_name` VARCHAR(100) NOT NULL,
    `metric_value` DECIMAL(10,2) NOT NULL,
    `unit` VARCHAR(20) NULL,
    `recorded_at` DATETIME NOT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `users`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`session_id`) REFERENCES `training_sessions`(`id`) ON DELETE SET NULL,
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_session_id` (`session_id`),
    INDEX `idx_metric_type` (`metric_type`),
    INDEX `idx_recorded_at` (`recorded_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $metrics_table, "Performance metrics table created");

// 10. App Settings/Configuration Table
$settings_table = "CREATE TABLE IF NOT EXISTS `app_settings` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `setting_key` VARCHAR(100) NOT NULL UNIQUE,
    `setting_value` TEXT NULL,
    `setting_type` ENUM('string', 'number', 'boolean', 'json') DEFAULT 'string',
    `description` TEXT NULL,
    `is_public` BOOLEAN DEFAULT FALSE,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    `updated_by` INT(11) NULL,
    INDEX `idx_setting_key` (`setting_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $settings_table, "App settings table created");

// 11. Notifications Table
$notifications_table = "CREATE TABLE IF NOT EXISTS `notifications` (
    `id` INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    `user_id` INT(11) NOT NULL,
    `title` VARCHAR(255) NOT NULL,
    `message` TEXT NOT NULL,
    `type` ENUM('info', 'success', 'warning', 'error', 'analysis_complete') DEFAULT 'info',
    `is_read` BOOLEAN DEFAULT FALSE,
    `related_id` INT(11) NULL,
    `related_type` VARCHAR(50) NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `users`(`id`) ON DELETE CASCADE,
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_is_read` (`is_read`),
    INDEX `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

executeSQL($conn, $notifications_table, "Notifications table created");

// ============================================
// INSERT DEFAULT SETTINGS
// ============================================

$default_settings = [
    ['app_version', '1.0', 'string', 'Current app version', true],
    ['ai_model_version', 'v1.0', 'string', 'AI model version being used', true],
    ['max_video_size_mb', '500', 'number', 'Maximum video file size in MB', true],
    ['offline_mode_enabled', 'true', 'boolean', 'Enable offline mode', true],
    ['auto_analysis_enabled', 'true', 'boolean', 'Enable automatic AI analysis', true],
    ['retention_days', '365', 'number', 'Data retention period in days', false],
];

foreach ($default_settings as $setting) {
    $key = $conn->real_escape_string($setting[0]);
    $value = $conn->real_escape_string($setting[1]);
    $type = $conn->real_escape_string($setting[2]);
    $desc = $conn->real_escape_string($setting[3]);
    $public = $setting[4] ? 1 : 0;
    
    $insert_setting = "INSERT IGNORE INTO `app_settings` (`setting_key`, `setting_value`, `setting_type`, `description`, `is_public`) 
                       VALUES ('$key', '$value', '$type', '$desc', $public)";
    executeSQL($conn, $insert_setting, "Default setting '$key' inserted");
}

// ============================================
// SUMMARY
// ============================================

echo "<hr>";
echo "<h3>Setup Complete!</h3>";
echo "<p><strong>Database:</strong> $db_name</p>";

// Count tables
$tables_result = $conn->query("SHOW TABLES");
$table_count = $tables_result->num_rows;
echo "<p><strong>Total Tables Created:</strong> $table_count</p>";

echo "<h4>Tables Created:</h4>";
echo "<ul>";
while ($row = $tables_result->fetch_array()) {
    echo "<li>" . $row[0] . "</li>";
}
echo "</ul>";

echo "<p style='color: green; font-weight: bold;'>✓ Database setup completed successfully!</p>";
echo "<p>You can now use this database in your Android app.</p>";

// Close connection
$conn->close();
?>


