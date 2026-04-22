# 🔧 **TESTNG PLUGIN INSTALLATION GUIDE**

## 🎯 **STEP-BY-STEP INSTALLATION**

The TestNG button isn't appearing because TestNG plugin isn't installed in your IDE. Follow these steps:

---

## 🟦 **FOR ECLIPSE IDE:**

### **Method 1: Install from Marketplace**
1. **Open Eclipse**
2. **Go to Help → Eclipse Marketplace**
3. **Search for "TestNG"**
4. **Click "Install" on TestNG Plugin**
5. **Restart Eclipse** when prompted
6. **TestNG button will appear!**

### **Method 2: Install from Update Sites**
1. **Help → Install New Software**
2. **Add this URL**: `http://beust.com/testng-plugin/update-site/`
3. **Check "TestNG"** and click Next
4. **Accept terms** and install
5. **Restart Eclipse**

---

## 🟦 **FOR INTELLIJ IDEA:**

### **Method 1: Built-in TestNG**
1. **File → Settings** (Ctrl+Alt+S)
2. **Plugins → Search "TestNG"**
3. **Install TestNG Plugin**
4. **Restart IntelliJ**

### **Method 2: Verify TestNG is Enabled**
1. **File → Settings → Build Tools → TestNG**
2. **Check "Enable TestNG"**
3. **Apply and restart**

---

## 🟦 **FOR VS CODE:**

### **Install TestNG Extension**
1. **Open VS Code**
2. **Extensions (Ctrl+Shift+X)**
3. **Search "TestNG Runner"**
4. **Install "TestNG Runner for Java"**
5. **Reload VS Code**

---

## 🎯 **AFTER INSTALLATION:**

### **Verify TestNG is Working:**
1. **Right-click on `EndToEndWorkflowTests.java`**
2. **Look for "Run As → TestNG Test"** (Eclipse)
3. **Look for "Run 'EndToEndWorkflowTests'"** (IntelliJ)
4. **Look for "Run TestNG Test"** (VS Code)

### **Alternative: Use Maven Command**
If TestNG button still doesn't appear:
```bash
# This will run all TestNG tests
mvn test

# This will run specific test class
mvn test -Dtest=EndToEndWorkflowTests
```

---

## 🔍 **TROUBLESHOOTING:**

### **If TestNG Still Not Visible:**
1. **Check IDE version** (should support TestNG)
2. **Verify installation** in Help → About → Plugins
3. **Clean and rebuild project**: `mvn clean compile`
4. **Restart IDE completely**
5. **Check if Maven dependencies resolved**

### **Check TestNG Installation:**
**In Eclipse:**
- Help → About → Installation Details → Look for TestNG

**In IntelliJ:**
- File → Settings → Plugins → Search "TestNG"

**In VS Code:**
- Extensions → Search "TestNG"

---

## 🎊 **QUICK TEST:**

**After installation, try this:**
1. **Right-click on `EndToEndWorkflowTests.java`**
2. **You should see TestNG options!**
3. **Click TestNG Test option**
4. **All 8 tests should run automatically**

---

## 📞 **STILL HAVING ISSUES?**

**Try this command first:**
```bash
cd "c:\Users\RamanjaneyuluManikat\Rest assure demo"
mvn clean test
```

**If this works, TestNG is installed correctly, just the IDE button is missing.**

**🎯 The Maven command proves TestNG is working perfectly!**
