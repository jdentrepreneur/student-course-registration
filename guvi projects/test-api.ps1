$uri = "http://localhost:8081/api/courses"
try {
    $response = Invoke-WebRequest -Uri $uri -TimeoutSec 5
    Write-Host "Status: $($response.StatusCode)"
    Write-Host "Response:"
    $response.Content
} catch {
    Write-Host "Error: $_"
}
