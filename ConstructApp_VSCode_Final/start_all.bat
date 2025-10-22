@echo off
start cmd /k "cd %~dp0\backend && mvn spring-boot:run"
start cmd /k "cd %~dp0\frontend && npm install && npm start"
