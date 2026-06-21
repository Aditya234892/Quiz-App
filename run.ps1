# Kill anything already on port 8080
$pids = (netstat -ano 2>$null | findstr ":8080" | ForEach-Object { ($_ -split '\s+')[-1] } | Sort-Object -Unique)
if ($pids) {
    foreach ($pid in $pids) { taskkill /PID $pid /F 2>$null }
    Write-Host "Cleared port 8080" -ForegroundColor Yellow
}

# Force Java 26
$env:JAVA_HOME = "C:\Program Files\Java\jdk-26.0.1"
$env:PATH = "$env:JAVA_HOME\bin;" + $env:PATH

Write-Host "Using Java: $(java -version 2>&1 | Select-Object -First 1)" -ForegroundColor Cyan
Write-Host "Starting Spring Boot app..." -ForegroundColor Green

mvn spring-boot:run
