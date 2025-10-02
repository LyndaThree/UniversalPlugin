# Universal Plugin for ATAK

A comprehensive, professionally structured ATAK plugin template providing a solid foundation for custom plugin development. This plugin demonstrates best practices for ATAK integration, UI development, and lifecycle management.

![Build Status](https://img.shields.io/badge/build-passing-brightgreen)
![ATAK Version](https://img.shields.io/badge/ATAK-5.3.0-blue)
![Android API](https://img.shields.io/badge/Android%20API-21+-green)
![License](https://img.shields.io/badge/license-Apache%202.0-blue)

## 🚀 Features

- ✅ **Clean Architecture** - Professional plugin structure with separation of concerns
- ✅ **Modern UI System** - Custom dropdown interface with fallback mechanisms
- ✅ **Lifecycle Management** - Proper initialization and cleanup procedures
- ✅ **Error Handling** - Robust error handling with comprehensive logging
- ✅ **ATAK Integration Ready** - Structured for easy ATAK SDK integration
- ✅ **Extensible Design** - Modular components for easy customization
- ✅ **Multi-Variant Support** - CIV, MIL, and GOV build variants

## 📋 Table of Contents

- [Quick Start](#quick-start)
- [Project Structure](#project-structure)
- [Building the Plugin](#building-the-plugin)
- [Adding ATAK Dependencies](#adding-atak-dependencies)
- [Custom UI Development](#custom-ui-development)
- [Testing and Debugging](#testing-and-debugging)
- [Deployment](#deployment)
- [Contributing](#contributing)

## 🚀 Quick Start

### Prerequisites

- **Android Studio** 2023.1+ with Embedded JDK
- **Android SDK** API 35 (Android 14)
- **ATAK** 5.3.0 or compatible version
- **Gradle** 8.0+
- **Java** 11 or higher

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/universal-atak-plugin.git
   cd universal-atak-plugin
   ```

2. **Configure local properties:**
   ```bash
   cp template.local.properties local.properties
   # Edit local.properties with your paths
   ```

3. **Open in Android Studio:**
   ```bash
   # Open Android Studio and import the project
   # File > Open > Select project directory
   ```

4. **Build the plugin:**
   ```bash
   ./gradlew assembleCivDebug
   ```

### Installation in ATAK

1. **Install the generated APK:**
   ```bash
   adb install app/build/outputs/apk/civ/debug/ATAK-Plugin-UniversalPlugin-*.apk
   ```

2. **Launch ATAK** and look for the Universal Plugin in the navigation menu.

## 📁 Project Structure

```
UniversalPlugin/
├── 📁 app/
│   ├── 📁 src/main/
│   │   ├── 📁 java/com/atak/universalplugin/
│   │   │   ├── 📁 core/              # Core plugin functionality
│   │   │   │   ├── UniversalPluginTool.java
│   │   │   │   ├── UniversalPluginLifecycle.java
│   │   │   │   └── UniversalPluginMapComponent.java
│   │   │   ├── 📁 ui/                # User interface components
│   │   │   │   ├── UniversalPluginView.java
│   │   │   │   └── UniversalPluginDropDownReceiver.java
│   │   │   ├── 📁 data/              # Data management (ready for extension)
│   │   │   ├── 📁 network/           # Network services (ready for extension)
│   │   │   └── 📁 utils/             # Utility classes (ready for extension)
│   │   ├── 📁 res/
│   │   │   ├── 📁 drawable/          # Icons and graphics
│   │   │   ├── 📁 layout/            # XML layouts
│   │   │   └── 📁 values/            # Strings and resources
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── 📁 gradle/wrapper/
├── build.gradle
├── gradle.properties
├── local.properties
└── README.md
```

### Key Components

#### Core Classes
- **`UniversalPluginTool`** - Main plugin entry point and tool registration
- **`UniversalPluginLifecycle`** - Manages plugin lifecycle and initialization
- **`UniversalPluginMapComponent`** - Handles ATAK map integration

#### UI Classes
- **`UniversalPluginView`** - Custom UI implementation with fallback support
- **`UniversalPluginDropDownReceiver`** - ATAK dropdown interface handler

## 🔨 Building the Plugin

### Development Build
```bash
# Clean build
./gradlew clean

# Debug build for testing
./gradlew assembleCivDebug

# Release build for distribution
./gradlew assembleCivRelease
```

### Multi-Variant Builds
```bash
# CIV (Civilian) variant
./gradlew assembleCivDebug

# MIL (Military) variant
./gradlew assembleMilDebug

# GOV (Government) variant
./gradlew assembleGovDebug
```

### Build Verification
```bash
# Run comprehensive build test
./complete_build_test.sh

# Verify APK generation
ls -la app/build/outputs/apk/*/debug/
```

## 🔌 Adding ATAK Dependencies

The plugin is currently built with simplified dependencies for maximum compatibility. To add full ATAK SDK integration:

### Step 1: Update Import Statements

**In `UniversalPluginTool.java`:**
```java
// Current (simplified):
import android.content.Context;
import android.content.Intent;
import android.util.Log;

// Add ATAK imports:
import com.atakmap.android.ipc.AtakBroadcast;
import com.atakmap.util.Disposable;
import com.atakmap.android.navigation.NavButtonManager;
import com.atakmap.android.navigation.models.NavButtonModel;
```

**In `UniversalPluginDropDownReceiver.java`:**
```java
// Current (simplified):
public class UniversalPluginDropDownReceiver {

// Change to ATAK inheritance:
import com.atakmap.android.dropdown.DropDown;
import com.atakmap.android.dropdown.DropDownReceiver;
import com.atakmap.android.maps.MapView;

public class UniversalPluginDropDownReceiver extends DropDownReceiver 
    implements DropDown.OnStateListener {
```

### Step 2: Restore ATAK Functionality

**Enable Broadcast Communication:**
```java
// In UniversalPluginTool.java - showPlugin() method:
public void showPlugin() {
    try {
        Log.d(TAG, "Showing Universal Plugin");
        
        // Re-enable ATAK broadcast:
        Intent intent = new Intent(SHOW_PLUGIN);
        AtakBroadcast.getInstance().sendBroadcast(intent);
        
    } catch (Exception e) {
        Log.e(TAG, "Error showing Universal Plugin", e);
    }
}
```

**Restore Dropdown Inheritance:**
```java
// In UniversalPluginDropDownReceiver.java:
public UniversalPluginDropDownReceiver(MapView mapView, Context context) {
    super(mapView);  // Restore ATAK parent constructor
    this.mapView = mapView;
    this.pluginContext = context;
    
    Log.d(TAG, "UniversalPluginDropDownReceiver initialized with ATAK");
}

@Override
public void disposeImpl() {
    // Restore ATAK disposal pattern
    if (pluginView != null) {
        pluginView.dispose();
        pluginView = null;
    }
    Log.d(TAG, "UniversalPluginDropDownReceiver disposed");
}
```

### Step 3: Update Build Configuration

**Verify ATAK SDK Access:**
```groovy
// In app/build.gradle - ensure takdev plugin is properly configured:
dependencies {
    // ATAK dependencies will be provided by takdev plugin
    implementation fileTree(dir: 'libs', include: '*.jar')
}
```

**Check local.properties:**
```properties
# Ensure takdev plugin path is correct:
takdev.plugin=/path/to/your/atak-gradle-takdev-2.4.1.jar
```

### Step 4: Test ATAK Integration

1. **Build with ATAK dependencies:**
   ```bash
   ./gradlew clean
   ./gradlew assembleCivDebug
   ```

2. **Verify ATAK classes resolve** in Android Studio (no red underlines)

3. **Test in ATAK environment** for proper integration

### Step 5: Advanced ATAK Features

**Tool Registration:**
```java
// Full ATAK tool registration in UniversalPluginTool.java:
public static void registerTool(MapView mapView, Context context) {
    try {
        ToolDescriptor descriptor = new ToolDescriptor(
            TOOL_IDENTIFIER,
            "Universal Plugin",
            "Universal ATAK Plugin Tool",
            context.getResources().getDrawable(R.drawable.ic_launcher),
            new UniversalPluginTool(mapView, context)
        );
        
        Intent intent = new Intent(ToolManagerBroadcastReceiver.REGISTER_TOOL);
        intent.putExtra("tool_descriptor", descriptor);
        AtakBroadcast.getInstance().sendBroadcast(intent);
        
    } catch (Exception e) {
        Log.e(TAG, "Error registering tool", e);
    }
}
```

**Navigation Integration:**
```java
// Add navigation button in UniversalPluginTool.java:
NavButtonModel navButton = new NavButtonModel(
    "Universal Plugin",
    context.getResources().getDrawable(R.drawable.ic_launcher),
    SHOW_PLUGIN
);
NavButtonManager.getInstance().addButton(navButton);
```

## 🎨 Custom UI Development

### Creating Custom Layouts

#### Step 1: Design Your Layout

**Create new layout file** `res/layout/my_custom_layout.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp"
    android:background="#2E2E2E">

    <!-- Custom Header -->
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:gravity="center_vertical">

        <ImageView
            android:id="@+id/custom_icon"
            android:layout_width="48dp"
            android:layout_height="48dp"
            android:src="@drawable/ic_launcher" />

        <TextView
            android:id="@+id/custom_title"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="My Custom Plugin"
            android:textColor="#FFFFFF"
            android:textSize="20sp"
            android:layout_marginStart="16dp" />

    </LinearLayout>

    <!-- Custom Content Area -->
    <ScrollView
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:layout_marginTop="16dp">

        <LinearLayout
            android:id="@+id/custom_content"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical">

            <!-- Add your custom UI components here -->
            
        </LinearLayout>

    </ScrollView>

    <!-- Custom Action Bar -->
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:layout_marginTop="16dp">

        <Button
            android:id="@+id/custom_action1"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Action 1"
            android:background="@drawable/new_dark_button_bg"
            android:textColor="#FFFFFF"
            android:layout_marginEnd="8dp" />

        <Button
            android:id="@+id/custom_action2"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Action 2"
            android:background="@drawable/new_dark_button_bg"
            android:textColor="#FFFFFF"
            android:layout_marginStart="8dp" />

    </LinearLayout>

</LinearLayout>
```

#### Step 2: Create Custom View Class

**Create** `ui/MyCustomView.java`:
```java
package com.atak.universalplugin.ui;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.atak.universalplugin.R;

public class MyCustomView {
    
    private static final String TAG = "MyCustomView";
    
    private final Context context;
    private View rootView;
    
    // UI Components
    private ImageView customIcon;
    private TextView customTitle;
    private LinearLayout customContent;
    private Button customAction1;
    private Button customAction2;
    
    public MyCustomView(Context context) {
        this.context = context;
        initializeView();
        setupEventHandlers();
    }
    
    private void initializeView() {
        try {
            LayoutInflater inflater = LayoutInflater.from(context);
            rootView = inflater.inflate(R.layout.my_custom_layout, null);
            
            // Initialize components
            customIcon = rootView.findViewById(R.id.custom_icon);
            customTitle = rootView.findViewById(R.id.custom_title);
            customContent = rootView.findViewById(R.id.custom_content);
            customAction1 = rootView.findViewById(R.id.custom_action1);
            customAction2 = rootView.findViewById(R.id.custom_action2);
            
            Log.d(TAG, "Custom view initialized");
            
        } catch (Exception e) {
            Log.e(TAG, "Error initializing custom view", e);
            createFallbackView();
        }
    }
    
    private void setupEventHandlers() {
        if (customAction1 != null) {
            customAction1.setOnClickListener(v -> {
                Log.d(TAG, "Custom Action 1 clicked");
                handleAction1();
            });
        }
        
        if (customAction2 != null) {
            customAction2.setOnClickListener(v -> {
                Log.d(TAG, "Custom Action 2 clicked");
                handleAction2();
            });
        }
    }
    
    // Implement your custom actions
    private void handleAction1() {
        // Add your custom logic here
        updateTitle("Action 1 Executed");
    }
    
    private void handleAction2() {
        // Add your custom logic here
        updateTitle("Action 2 Executed");
    }
    
    // Utility methods
    public void updateTitle(String title) {
        if (customTitle != null) {
            customTitle.setText(title);
        }
    }
    
    public void addCustomContent(View view) {
        if (customContent != null) {
            customContent.addView(view);
        }
    }
    
    public View getView() {
        return rootView;
    }
    
    public void dispose() {
        Log.d(TAG, "Disposing custom view");
        rootView = null;
    }
    
    private void createFallbackView() {
        // Create simple fallback if layout loading fails
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        
        TextView title = new TextView(context);
        title.setText("Custom Plugin (Fallback)");
        layout.addView(title);
        
        rootView = layout;
    }
}
```

#### Step 3: Integrate Custom View

**Update** `UniversalPluginDropDownReceiver.java`:
```java
// Import your custom view
import com.atak.universalplugin.ui.MyCustomView;

public class UniversalPluginDropDownReceiver {
    
    private MyCustomView customView;
    
    private void showDropDown() {
        try {
            if (customView == null) {
                customView = new MyCustomView(pluginContext);
            }
            
            // Use your custom view instead of the default
            Log.i(TAG, "Showing custom plugin interface");
            
        } catch (Exception e) {
            Log.e(TAG, "Error showing custom interface", e);
        }
    }
}
```

### Advanced UI Customization

#### Dynamic Content Loading
```java
// In your custom view class:
public void loadDynamicContent() {
    // Create dynamic UI elements
    for (int i = 0; i < dataItems.size(); i++) {
        View itemView = createItemView(dataItems.get(i));
        customContent.addView(itemView);
    }
}

private View createItemView(DataItem item) {
    LinearLayout itemLayout = new LinearLayout(context);
    itemLayout.setOrientation(LinearLayout.HORIZONTAL);
    itemLayout.setPadding(8, 8, 8, 8);
    
    TextView title = new TextView(context);
    title.setText(item.getTitle());
    title.setTextColor(Color.WHITE);
    itemLayout.addView(title);
    
    Button action = new Button(context);
    action.setText("Action");
    action.setOnClickListener(v -> handleItemAction(item));
    itemLayout.addView(action);
    
    return itemLayout;
}
```

#### Custom Styling and Themes
```xml
<!-- Create custom drawable resources -->
<!-- res/drawable/custom_button_style.xml -->
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:state_pressed="true">
        <shape android:shape="rectangle">
            <solid android:color="#4CAF50" />
            <corners android:radius="4dp" />
        </shape>
    </item>
    <item>
        <shape android:shape="rectangle">
            <solid android:color="#2E7D32" />
            <corners android:radius="4dp" />
        </shape>
    </item>
</selector>
```

#### Interactive Components
```java
// Add interactive elements to your custom view:
private void addInteractiveComponents() {
    // Progress bars
    ProgressBar progressBar = new ProgressBar(context, null, 
        android.R.attr.progressBarStyleHorizontal);
    progressBar.setProgress(75);
    customContent.addView(progressBar);
    
    // Input fields
    EditText inputField = new EditText(context);
    inputField.setHint("Enter data...");
    inputField.setTextColor(Color.WHITE);
    inputField.setHintTextColor(Color.GRAY);
    customContent.addView(inputField);
    
    // Checkboxes
    CheckBox checkbox = new CheckBox(context);
    checkbox.setText("Enable feature");
    checkbox.setTextColor(Color.WHITE);
    customContent.addView(checkbox);
    
    // Spinners (dropdowns)
    Spinner spinner = new Spinner(context);
    ArrayAdapter<String> adapter = new ArrayAdapter<>(context,
        android.R.layout.simple_spinner_item, spinnerOptions);
    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    spinner.setAdapter(adapter);
    customContent.addView(spinner);
}
```

## 🧪 Testing and Debugging

### Debug Build Configuration
```bash
# Build debug variant with logging
./gradlew assembleCivDebug --debug --stacktrace
```

### Logging and Diagnostics
```java
// Enhanced logging in your classes:
private static final String TAG = "MyComponent";

public void debugMethod() {
    Log.v(TAG, "Verbose: Detailed information");
    Log.d(TAG, "Debug: Development information");
    Log.i(TAG, "Info: General information");
    Log.w(TAG, "Warning: Potential issues");
    Log.e(TAG, "Error: Error conditions", exception);
}
```

### ATAK Plugin Testing
```bash
# Install and test
adb install app/build/outputs/apk/civ/debug/*.apk
adb logcat | grep "Universal"  # Monitor plugin logs
```

### Unit Testing Setup
```java
// Add to app/src/test/java/com/atak/universalplugin/
@RunWith(AndroidJUnit4.class)
public class UniversalPluginToolTest {
    
    @Test
    public void testToolInitialization() {
        Context mockContext = mock(Context.class);
        UniversalPluginTool tool = UniversalPluginTool.getInstance(mockContext);
        assertNotNull(tool);
        assertEquals(UniversalPluginTool.TOOL_IDENTIFIER, tool.getIdentifier());
    }
}
```

## 📦 Deployment

### Release Build
```bash
# Create release build
./gradlew clean
./gradlew assembleRelease

# Sign APK (if configured)
./gradlew bundleRelease
```

### Distribution
```bash
# APK location for distribution
app/build/outputs/apk/civ/release/ATAK-Plugin-UniversalPlugin-*.apk
```

### Version Management
```groovy
// In app/build.gradle:
android {
    defaultConfig {
        versionCode 1
        versionName "1.0.0"
    }
}
```

## 🤝 Contributing

1. **Fork the repository**
2. **Create feature branch** (`git checkout -b feature/amazing-feature`)
3. **Commit changes** (`git commit -m 'Add amazing feature'`)
4. **Push to branch** (`git push origin feature/amazing-feature`)
5. **Open Pull Request**

### Development Guidelines
- Follow Android and ATAK development best practices
- Maintain compatibility with ATAK 5.3.0+
- Add comprehensive logging for debugging
- Include unit tests for new functionality
- Update documentation for new features

## 📄 License

This project is licensed under the Apache 2.0 License - see the [LICENSE](LICENSE) file for details.

## 📞 Support

- **Issues**: [GitHub Issues](https://github.com/yourusername/universal-atak-plugin/issues)
- **Documentation**: [Wiki](https://github.com/yourusername/universal-atak-plugin/wiki)
- **ATAK Community**: [ATAK Developer Resources](https://www.civtak.org/)

## 📈 Roadmap

- [ ] Enhanced ATAK SDK integration
- [ ] Advanced UI components library
- [ ] Network service integration
- [ ] Data persistence framework
- [ ] Plugin marketplace compatibility
- [ ] Comprehensive testing suite

---

**Built with ❤️ for the ATAK developer community**
