#!/bin/bash

# Fix Gradle JDK Configuration for Universal Plugin
# This script ensures all Gradle configurations point to Android Studio's embedded JDK

echo "🔧 Fixing Gradle JDK Configuration..."

# Set the Android Studio JDK path
ANDROID_STUDIO_JDK="/Applications/Android Studio.app/Contents/jbr/Contents/Home"

# Verify Android Studio JDK exists
if [ ! -d "$ANDROID_STUDIO_JDK" ]; then
    echo "❌ Android Studio JDK not found at: $ANDROID_STUDIO_JDK"
    echo "Please check your Android Studio installation path"
    exit 1
fi

echo "✅ Found Android Studio JDK at: $ANDROID_STUDIO_JDK"

# Clean previous builds
echo "🧹 Cleaning previous builds..."
./gradlew clean || echo "Clean may have failed, continuing..."

# Remove Gradle cache that might have incorrect JDK references
echo "🗑️  Removing Gradle caches..."
rm -rf ~/.gradle/caches/
rm -rf .gradle/

# Set JAVA_HOME for this session
export JAVA_HOME="$ANDROID_STUDIO_JDK"
echo "📝 Set JAVA_HOME to: $JAVA_HOME"

# Verify Java version
echo "☕ Java version check:"
"$JAVA_HOME/bin/java" -version

# Test Gradle with correct JDK
echo "🧪 Testing Gradle configuration..."
./gradlew --version

# Attempt a basic Gradle task
echo "🔨 Testing basic Gradle task..."
./gradlew tasks --all

echo ""
echo "🎉 Gradle JDK configuration fix completed!"
echo ""
echo "Next steps:"
echo "1. Restart Android Studio"
echo "2. Go to File > Settings > Build > Gradle"
echo "3. Verify 'Gradle JDK' is set to: Use Embedded JDK"
echo "4. Click 'Apply' and 'OK'"
echo "5. Sync your project (File > Sync Project with Gradle Files)"
echo ""
echo "If you still encounter issues, try:"
echo "- File > Invalidate Caches and Restart"
echo "- Reimport the project"
