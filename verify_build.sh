#!/bin/bash

echo "🔍 Universal ATAK Plugin - Build Verification"
echo "============================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Verification functions
check_file() {
    if [ -f "$1" ]; then
        echo -e "${GREEN}✅${NC} $1"
        return 0
    else
        echo -e "${RED}❌${NC} $1 (missing)"
        return 1
    fi
}

check_directory() {
    if [ -d "$1" ]; then
        echo -e "${GREEN}✅${NC} $1/"
        return 0
    else
        echo -e "${RED}❌${NC} $1/ (missing)"
        return 1
    fi
}

echo "📁 Checking project structure..."

# Essential files
check_file "build.gradle"
check_file "gradle.properties"
check_file "gradlew"
check_file "settings.gradle"
check_file "README.md"
check_file "LICENSE"
check_file "CONTRIBUTING.md"
check_file ".gitignore"

# Essential directories
check_directory "app"
check_directory "app/src/main/java"
check_directory "app/src/main/res"
check_directory "gradle"

echo ""
echo "📱 Checking Android configuration..."

# Android files
check_file "app/build.gradle"
check_file "app/src/main/AndroidManifest.xml"
check_directory "app/src/main/res/values"
check_directory "app/src/main/res/layout"
check_directory "app/src/main/res/drawable"

echo ""
echo "☕ Checking Java source files..."

# Core Java files
check_file "app/src/main/java/com/atak/universalplugin/core/UniversalPluginTool.java"
check_file "app/src/main/java/com/atak/universalplugin/core/UniversalPluginLifecycle.java"
check_file "app/src/main/java/com/atak/universalplugin/core/UniversalPluginMapComponent.java"
check_file "app/src/main/java/com/atak/universalplugin/ui/UniversalPluginView.java"
check_file "app/src/main/java/com/atak/universalplugin/ui/UniversalPluginDropDownReceiver.java"

echo ""
echo "🎨 Checking UI resources..."

# UI resources
check_file "app/src/main/res/values/strings.xml"
check_file "app/src/main/res/layout/universal_plugin_main.xml"
check_file "app/src/main/res/drawable/ic_launcher.png"

echo ""
echo "📋 Checking documentation..."

# Documentation
check_file "SETUP.md"
check_file "DEVELOPMENT_CHECKLIST.md"
check_file "CHANGELOG.md"

echo ""
echo "🏗️ Testing basic build..."

if [ ! -f "local.properties" ]; then
    echo -e "${YELLOW}⚠️${NC} local.properties not found, creating from template..."
    if [ -f "template.local.properties" ]; then
        cp template.local.properties local.properties
        echo -e "${GREEN}✅${NC} Created local.properties from template"
    else
        echo -e "${RED}❌${NC} template.local.properties not found"
    fi
fi

# Test gradlew permissions
if [ ! -x "gradlew" ]; then
    echo -e "${YELLOW}⚠️${NC} Making gradlew executable..."
    chmod +x gradlew
fi

# Test basic gradle tasks
echo "Testing Gradle tasks..."
if ./gradlew tasks --quiet > /dev/null 2>&1; then
    echo -e "${GREEN}✅${NC} Gradle tasks working"
else
    echo -e "${RED}❌${NC} Gradle tasks failed"
fi

echo ""
echo "🎉 Build verification complete!"
echo ""
echo "Next steps:"
echo "1. Configure local.properties with your Android SDK path"
echo "2. Run: ./gradlew assembleCivDebug"
echo "3. Check the README.md for full instructions"
