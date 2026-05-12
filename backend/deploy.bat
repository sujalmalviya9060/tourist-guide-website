@echo off

set CATALINA_HOME=C:\Server\apache-tomcat-9.0.109

echo =====================================
echo STOPPING TOMCAT
echo =====================================

call "%CATALINA_HOME%\bin\shutdown.bat"

ping 127.0.0.1 -n 6 > nul

echo =====================================
echo BUILDING PROJECT
echo =====================================

call mvn clean package

if %ERRORLEVEL% neq 0 (
    echo BUILD FAILED
    pause
    exit /b
)

echo =====================================
echo REMOVING OLD DEPLOYMENT
echo =====================================

rmdir /s /q "%CATALINA_HOME%\webapps\tourist-guide-backend"

del /f /q "%CATALINA_HOME%\webapps\tourist-guide-backend.war"

echo =====================================
echo COPYING NEW WAR
echo =====================================

copy /y target\tourist-guide-backend.war "%CATALINA_HOME%\webapps\"

echo =====================================
echo STARTING TOMCAT
echo =====================================

call "%CATALINA_HOME%\bin\startup.bat"

echo =====================================
echo DEPLOYMENT COMPLETE
echo =====================================

pause