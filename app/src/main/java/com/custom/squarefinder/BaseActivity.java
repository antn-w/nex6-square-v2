package com.custom.squarefinder;

import android.app.Activity;
import android.content.Intent;
import android.view.KeyEvent;

import com.github.ma1co.openmemories.framework.DisplayManager;
import com.sony.scalar.sysutil.ScalarInput;

public class BaseActivity extends Activity {
    private DisplayManager displayManager;

    @Override
    protected void onResume() {
        super.onResume();
        displayManager = DisplayManager.create(this);
        setColorDepth(true);
        Intent intent = new Intent(
                "com.android.server.DAConnectionManagerService.AppInfoReceive");
        intent.putExtra("package_name", getComponentName().getPackageName());
        intent.putExtra("class_name", getComponentName().getClassName());
        sendBroadcast(intent);
    }

    @Override
    protected void onPause() {
        try {
            if (displayManager != null) {
                setColorDepth(false);
            }
            if (displayManager != null) {
                displayManager.release();
                displayManager = null;
            }
        } finally {
            super.onPause();
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        switch (event.getScanCode()) {
            case ScalarInput.ISV_KEY_MENU:
            case ScalarInput.ISV_KEY_SK1:
                return onMenuKeyDown();
            case ScalarInput.ISV_KEY_DELETE:
            case ScalarInput.ISV_KEY_SK2:
                return onDeleteKeyDown();
            case ScalarInput.ISV_KEY_S1_1:
                return onFocusKeyDown();
            case ScalarInput.ISV_KEY_S2:
                return onShutterKeyDown();
            case ScalarInput.ISV_DIAL_1_CLOCKWISE:
                return onUpperDialChanged(1);
            case ScalarInput.ISV_DIAL_1_COUNTERCLOCKWISE:
                return onUpperDialChanged(-1);
            case ScalarInput.ISV_DIAL_2_CLOCKWISE:
                return onLowerDialChanged(1);
            case ScalarInput.ISV_DIAL_2_COUNTERCLOCKWISE:
                return onLowerDialChanged(-1);
            default:
                return super.onKeyDown(keyCode, event);
        }
    }

    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        switch (event.getScanCode()) {
            case ScalarInput.ISV_KEY_S1_1:
                return onFocusKeyUp();
            case ScalarInput.ISV_KEY_S2:
                return onShutterKeyUp();
            default:
                return super.onKeyUp(keyCode, event);
        }
    }

    protected void setColorDepth(boolean highQuality) {
        displayManager.setColorDepth(highQuality
                ? DisplayManager.ColorDepth.HIGH
                : DisplayManager.ColorDepth.LOW);
    }

    protected boolean onMenuKeyDown() {
        return false;
    }

    protected boolean onDeleteKeyDown() {
        return false;
    }

    protected boolean onFocusKeyDown() {
        return false;
    }

    protected boolean onFocusKeyUp() {
        return false;
    }

    protected boolean onShutterKeyDown() {
        return false;
    }

    protected boolean onShutterKeyUp() {
        return false;
    }

    protected boolean onUpperDialChanged(int value) {
        return false;
    }

    protected boolean onLowerDialChanged(int value) {
        return false;
    }
}
