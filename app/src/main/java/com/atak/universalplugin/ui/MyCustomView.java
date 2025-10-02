package com.atak.universalplugin.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.atak.universalplugin.R;

/**
 * Example Custom View for Universal Plugin
 * 
 * This demonstrates how to create custom UI components for ATAK plugins.
 * Use this as a template for your own custom interfaces.
 */
public class MyCustomView {
    
    private static final String TAG = "MyCustomView";
    
    private final Context context;
    private View rootView;
    
    // UI Components
    private ImageView customIcon;
    private TextView customTitle;
    private LinearLayout customContent;
    private TextView statusValue;
    private TextView connectionValue;
    private Button customAction1;
    private Button customAction2;
    
    public MyCustomView(Context context) {
        this.context = context;
        initializeView();
        setupEventHandlers();
        Log.d(TAG, "MyCustomView initialized");
    }
    
    /**
     * Initialize the view and all UI components
     */
    private void initializeView() {
        try {
            LayoutInflater inflater = LayoutInflater.from(context);
            rootView = inflater.inflate(R.layout.my_custom_layout, null);
            
            // Initialize components
            customIcon = rootView.findViewById(R.id.custom_icon);
            customTitle = rootView.findViewById(R.id.custom_title);
            customContent = rootView.findViewById(R.id.custom_content);
            statusValue = rootView.findViewById(R.id.status_value);
            connectionValue = rootView.findViewById(R.id.connection_value);
            customAction1 = rootView.findViewById(R.id.custom_action1);
            customAction2 = rootView.findViewById(R.id.custom_action2);
            
            // Set initial values
            updateStatus("Ready");
            updateConnection("Disconnected");
            
            Log.d(TAG, "Custom view initialized successfully");
            
        } catch (Exception e) {
            Log.e(TAG, "Error initializing custom view", e);
            createFallbackView();
        }
    }
    
    /**
     * Set up event handlers for UI components
     */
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
    
    /**
     * Handle Action 1 - Example implementation
     */
    private void handleAction1() {
        // Example: Toggle connection status
        String currentConnection = connectionValue.getText().toString();
        if ("Connected".equals(currentConnection)) {
            updateConnection("Disconnected");
            updateStatus("Idle");
        } else {
            updateConnection("Connected");
            updateStatus("Active");
        }
        
        updateTitle("Action 1 Executed");
    }
    
    /**
     * Handle Action 2 - Example implementation  
     */
    private void handleAction2() {
        // Example: Show data processing
        updateStatus("Processing");
        updateTitle("Processing Data...");
        
        // Simulate async operation
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simulate work
                
                // Update UI on main thread
                if (rootView != null) {
                    rootView.post(() -> {
                        updateStatus("Complete");
                        updateTitle("Action 2 Complete");
                    });
                }
                
            } catch (InterruptedException e) {
                Log.e(TAG, "Processing interrupted", e);
            }
        }).start();
    }
    
    /**
     * Update the title text
     * @param title New title text
     */
    public void updateTitle(String title) {
        if (customTitle != null) {
            customTitle.setText(title);
            Log.d(TAG, "Title updated: " + title);
        }
    }
    
    /**
     * Update the status display
     * @param status New status text
     */
    public void updateStatus(String status) {
        if (statusValue != null) {
            statusValue.setText(status);
            
            // Change color based on status
            switch (status.toLowerCase()) {
                case "active":
                case "connected":
                case "complete":
                    statusValue.setTextColor(Color.GREEN);
                    break;
                case "processing":
                    statusValue.setTextColor(Color.YELLOW);
                    break;
                case "error":
                case "failed":
                    statusValue.setTextColor(Color.RED);
                    break;
                default:
                    statusValue.setTextColor(Color.GRAY);
                    break;
            }
        }
    }
    
    /**
     * Update the connection display
     * @param connection New connection status
     */
    public void updateConnection(String connection) {
        if (connectionValue != null) {
            connectionValue.setText(connection);
            
            // Change color based on connection
            if ("Connected".equalsIgnoreCase(connection)) {
                connectionValue.setTextColor(Color.GREEN);
            } else {
                connectionValue.setTextColor(Color.RED);
            }
        }
    }
    
    /**
     * Add custom content to the scrollable area
     * @param view View to add
     */
    public void addCustomContent(View view) {
        if (customContent != null) {
            customContent.addView(view);
            Log.d(TAG, "Added custom content view");
        }
    }
    
    /**
     * Create dynamic UI elements example
     */
    public void addDynamicContent() {
        // Example: Add dynamic status items
        String[] statusItems = {
            "GPS Status: Active",
            "Network Status: Connected", 
            "Battery Level: 85%",
            "Memory Usage: 45%"
        };
        
        for (String item : statusItems) {
            TextView statusItem = new TextView(context);
            statusItem.setText(item);
            statusItem.setTextColor(Color.WHITE);
            statusItem.setTextSize(14);
            statusItem.setPadding(16, 8, 16, 8);
            statusItem.setBackgroundColor(Color.parseColor("#4E4E4E"));
            
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 8);
            statusItem.setLayoutParams(params);
            
            addCustomContent(statusItem);
        }
    }
    
    /**
     * Get the root view for this custom interface
     * @return Root view instance
     */
    public View getView() {
        return rootView;
    }
    
    /**
     * Dispose of resources when the view is no longer needed
     */
    public void dispose() {
        Log.d(TAG, "Disposing MyCustomView");
        
        // Clean up any background tasks or resources
        rootView = null;
        customIcon = null;
        customTitle = null;
        customContent = null;
        statusValue = null;
        connectionValue = null;
        customAction1 = null;
        customAction2 = null;
    }
    
    /**
     * Create simple fallback view if layout loading fails
     */
    private void createFallbackView() {
        Log.w(TAG, "Creating fallback view due to layout error");
        
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        layout.setBackgroundColor(Color.parseColor("#2E2E2E"));
        
        TextView title = new TextView(context);
        title.setText("Custom Plugin (Fallback)");
        title.setTextColor(Color.WHITE);
        title.setTextSize(18);
        layout.addView(title);
        
        TextView message = new TextView(context);
        message.setText("Layout could not be loaded, using fallback interface.");
        message.setTextColor(Color.GRAY);
        message.setTextSize(14);
        layout.addView(message);
        
        Button testButton = new Button(context);
        testButton.setText("Test Action");
        testButton.setOnClickListener(v -> {
            Log.d(TAG, "Fallback test button clicked");
        });
        layout.addView(testButton);
        
        rootView = layout;
    }
}
