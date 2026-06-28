@echo off
set "LLM_BASE_URL=https://api.siliconflow.cn/v1"
set "LLM_API_KEY=sk-cwynvnkcrnuzpoxazktrqyqmedmvinfpinqiymjjenmwqfbn"
start "" /b "C:\Program Files\Java\jdk-17.0.18\bin\java.exe" -jar "D:\software\dev\code\personal-website-backend\target\personal-website-backend-1.0.0.jar" > "D:\software\dev\code\personal-website-backend\app.log" 2>&1
