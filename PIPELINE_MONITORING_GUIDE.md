# 🔍 **HOW TO CHECK CI/CD PIPELINE STATUS**

## ✅ **MULTIPLE WAYS TO MONITOR PIPELINE**

---

## 🌐 **METHOD 1: GITHUB ACTIONS (RECOMMENDED)**

### **Step 1: Access GitHub Actions**
1. **Go to your GitHub repository**
2. **Click "Actions" tab** in the top navigation
3. **Select "Daily Test Execution"** workflow from the left sidebar

### **Step 2: Check Status**
- **Green Checkmark** ✅ = Pipeline running successfully
- **Red X** ❌ = Pipeline failed
- **Yellow Circle** 🟡 = Pipeline in progress
- **Gray Circle** ⚪ = Pipeline not started

### **Step 3: View Details**
- **Click on any workflow run** to see detailed logs
- **Check "Jobs" tab** for build steps
- **View "Artifacts"** for generated reports

---

## 🖥️ **METHOD 2: LOCAL MONITORING**

### **Step 1: Check Process Status**
```bash
# Check if Maven process is running
tasklist | findstr java

# Check for surefire processes
tasklist | findstr surefire
```

### **Step 2: Monitor Build Files**
```bash
# Check if target directory is being updated
dir target\surefire-reports /O:D

# Check for recent log files
dir target\surefire-reports\*.txt /O:D
```

### **Step 3: Run Manual Check**
```bash
# Run quick test to verify pipeline
cd "c:\Users\RamanjaneyuluManikat\Rest assure demo"
mvn test -Dtest=EndToEndWorkflowTests
```

---

## 📊 **METHOD 3: REPORT MONITORING**

### **Step 1: Check TestNG Reports**
1. **Open**: `target/surefire-reports/index.html`
2. **Look for**: Recent timestamp on report
3. **Verify**: All 16 tests show "PASSED"

### **Step 2: Check Build Logs**
1. **Check**: Maven console output
2. **Look for**: "BUILD SUCCESS" message
3. **Verify**: "Tests run: 16, Failures: 0"

### **Step 3: Monitor Artifacts**
```bash
# Check if reports are recent
dir target\*.html /O:D

# Check for Allure data
dir target\allure-results\ /O:D
```

---

## 🔄 **METHOD 4: AUTOMATED MONITORING**

### **Step 1: Create Status Script**
Create `check-pipeline.bat`:
```batch
@echo off
title Pipeline Status Check
echo ========================================
echo   🔍 PIPELINE STATUS CHECK
echo ========================================
echo.

echo 📅 Current Time: %date% %time%
echo.

echo 🔄 Checking GitHub Actions...
echo    1. Open your GitHub repository
echo    2. Click "Actions" tab
echo    3. Look for "Daily Test Execution"
echo.

echo 📊 Checking Local Reports...
if exist "target\surefire-reports\index.html" (
    echo ✅ TestNG reports found
    for %%f in ("target\surefire-reports\index.html") do (
        echo    📅 Last modified: %%~tf
    )
) else (
    echo ❌ No TestNG reports found
)

echo.
echo 🌐 Opening GitHub Actions...
start https://github.com/YOUR_USERNAME/YOUR_REPO/actions

pause
```

### **Step 2: Schedule Status Checks**
```bash
# Windows Task Scheduler
# Schedule "check-pipeline.bat" to run every hour

# Linux/Mac Cron
# Add to crontab: 0 * * * * /path/to/check-pipeline.sh
```

---

## 🎯 **QUICK STATUS CHECKS:**

### **✅ Pipeline Running Indicators:**
- **GitHub Actions**: Green checkmark in Actions tab
- **Recent Reports**: Files updated within last 24 hours
- **Build Success**: "BUILD SUCCESS" in logs
- **All Tests Pass**: 16/16 tests showing passed

### **❌ Pipeline Failure Indicators:**
- **GitHub Actions**: Red X in Actions tab
- **Build Failure**: "BUILD FAILURE" in logs
- **Test Failures**: Any tests showing failed status
- **Missing Reports**: No recent report files

---

## 📱 **REAL-TIME MONITORING:**

### **GitHub Mobile App:**
1. **Install GitHub mobile app**
2. **Enable notifications** for your repository
3. **Get instant alerts** for pipeline status

### **Email Notifications:**
1. **Go to GitHub Settings**
2. **Notifications** → **Email notifications**
3. **Enable "Actions"** notifications

### **Slack Integration:**
1. **Install GitHub Slack app**
2. **Connect your repository**
3. **Configure webhook** for pipeline updates

---

## 🚨 **TROUBLESHOOTING:**

### **Pipeline Not Running:**
1. **Check GitHub token** permissions
2. **Verify workflow file** syntax
3. **Check runner availability**
4. **Review repository settings**

### **Tests Failing:**
1. **Check API dependencies**
2. **Verify network connectivity**
3. **Review recent code changes**
4. **Check Maven configuration**

### **Reports Not Generating:**
1. **Verify Maven plugins**
2. **Check file permissions**
3. **Ensure target directory exists**
4. **Review build logs**

---

## 🎯 **BEST PRACTICES:**

### **Daily Monitoring:**
- ✅ **Check GitHub Actions** every morning
- ✅ **Review build logs** for any issues
- ✅ **Verify test reports** are generating
- ✅ **Monitor success rate** over time

### **Weekly Review:**
- ✅ **Analyze test trends**
- ✅ **Review failure patterns**
- ✅ **Optimize pipeline performance**
- ✅ **Update dependencies** if needed

---

## 🎉 **SUMMARY:**

**Your CI/CD pipeline can be monitored through:**
- 🌐 **GitHub Actions** - Primary method
- 🖥️ **Local scripts** - Manual checks
- 📊 **Report monitoring** - File-based checks
- 🔄 **Automated alerts** - Real-time notifications

**🚀 Regular monitoring ensures your pipeline runs smoothly and catches issues early!**
