<?php
/**
 * Database Configuration for AI Cricket App
 * Update these values according to your phpMyAdmin setup
 */

// Database connection settings
define('DB_HOST', 'localhost');
define('DB_USERNAME', 'root');      // Change to your phpMyAdmin username
define('DB_PASSWORD', '');           // Change to your phpMyAdmin password
define('DB_NAME', 'ai_cricket_db');

// Create database connection
function getDBConnection() {
    $conn = new mysqli(DB_HOST, DB_USERNAME, DB_PASSWORD, DB_NAME);
    
    // Check connection
    if ($conn->connect_error) {
        die("Connection failed: " . $conn->connect_error);
    }
    
    // Set charset to utf8mb4 for proper Unicode support
    $conn->set_charset("utf8mb4");
    
    return $conn;
}

// Close database connection
function closeDBConnection($conn) {
    if ($conn) {
        $conn->close();
    }
}

// API Response helper
function sendJSONResponse($data, $status_code = 200) {
    http_response_code($status_code);
    header('Content-Type: application/json; charset=utf-8');
    echo json_encode($data, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
    exit;
}

// Error response helper
function sendErrorResponse($message, $status_code = 400) {
    sendJSONResponse([
        'success' => false,
        'error' => $message
    ], $status_code);
}

// Success response helper
function sendSuccessResponse($data = null, $message = 'Success') {
    $response = [
        'success' => true,
        'message' => $message
    ];
    
    if ($data !== null) {
        $response['data'] = $data;
    }
    
    sendJSONResponse($response);
}
?>


