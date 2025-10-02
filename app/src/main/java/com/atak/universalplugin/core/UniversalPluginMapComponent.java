package com.atak.universalplugin.core;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.atak.universalplugin.ui.UniversalPluginDropDownReceiver;

/**
 * Universal Plugin Map Component - Simplified
 * 
 * Handles integration with ATAK's map framework and manages
 * the plugin's interaction with map-based features.
 * 
 * Simplified version without ATAK dependencies for basic compilation.
 */
public class UniversalPluginMapComponent {
    
    private static final String TAG = "UniversalPluginMapComponent";
    
    private Context context;
    private UniversalPluginDropDownReceiver dropDownReceiver;
    
    public void onCreate(Context context, Intent intent) {
        this.context = context;
        
        Log.d(TAG, "UniversalPluginMapComponent onCreate (simplified)");
        
        // Initialize the dropdown receiver
        dropDownReceiver = new UniversalPluginDropDownReceiver(context);
        
        Log.i(TAG, "Universal Plugin Map Component initialized successfully");
    }
    
    public void onDestroy(Context context) {
        if (dropDownReceiver != null) {
            dropDownReceiver.dispose();
            dropDownReceiver = null;
        }
        
        Log.d(TAG, "UniversalPluginMapComponent destroyed");
    }
    
    /**
     * Get the dropdown receiver for this plugin
     * @return UniversalPluginDropDownReceiver instance
     */
    public UniversalPluginDropDownReceiver getDropDownReceiver() {
        return dropDownReceiver;
    }
    
    /**
     * Get the plugin context
     * @return Context instance
     */
    public Context getPluginContext() {
        return context;
    }
}
