#!/bin/bash

echo "🚀 Universal Plugin - Complete Build Test"
echo "========================================="

cd "/Users/bradleyquam/Documents/ATAK Tokens/UniversalPlugin"

# Set environment
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
export ANDROID_HOME="/Users/bradleyquam/Library/Android/sdk"

echo "📋 Environment:"
echo "JAVA_HOME: $JAVA_HOME"
echo "PWD: $(pwd)"
echo

# Clean build
echo "🧹 Cleaning build..."
./gradlew clean --quiet

if [ $? -eq 0 ]; then
    echo "✅ Clean successful"
else
    echo "❌ Clean failed"
    exit 1
fi

echo
echo "🔨 Building project..."
echo "Running: ./gradlew assembleCivDebug"

# Build and capture output
BUILD_OUTPUT=$(./gradlew assembleCivDebug --stacktrace 2>&1)
BUILD_EXIT_CODE=$?

echo "📊 Build completed with exit code: $BUILD_EXIT_CODE"
echo

if [ $BUILD_EXIT_CODE -eq 0 ]; then
    echo "🎉 BUILD SUCCESSFUL!"
    echo
    echo "📱 APK Location:"
    find . -name "*.apk" -type f 2>/dev/null | head -5
    echo
    echo "📋 Build artifacts:"
    ls -la app/build/outputs/apk/*/debug/*.apk 2>/dev/null || echo "No APK files found"
else
    echo "❌ BUILD FAILED"
    echo
    echo "🔍 Error output:"
    echo "$BUILD_OUTPUT" | grep -A 10 -B 5 "error:" || echo "$BUILD_OUTPUT" | tail -20
fi

echo
echo "📄 Full build log saved to: build_test.log"
echo "$BUILD_OUTPUT" > build_test.log

echo "🏁 Build test complete."
