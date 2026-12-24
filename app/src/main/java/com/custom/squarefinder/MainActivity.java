package com.custom.squarefinder;

import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.FrameLayout;

import com.sony.scalar.hardware.CameraEx;

import java.io.IOException;

public class MainActivity extends BaseActivity implements SurfaceHolder.Callback {
    private static final String TAG = "Square";

    private SurfaceHolder surfaceHolder;
    private CameraEx camera;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);

        SurfaceView surfaceView = new SurfaceView(this);
        surfaceHolder = surfaceView.getHolder();
        surfaceHolder.setType(SurfaceHolder.SURFACE_TYPE_PUSH_BUFFERS);
        root.addView(surfaceView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        root.addView(new AspectOverlayView(this), new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        camera = CameraEx.open(0, null);
        surfaceHolder.addCallback(this);
    }

    @Override
    protected void onPause() {
        try {
            CameraEx activeCamera = camera;
            camera = null;
            if (activeCamera != null) {
                try {
                    activeCamera.getNormalCamera().stopPreview();
                } finally {
                    activeCamera.release();
                }
            }
        } finally {
            surfaceHolder.removeCallback(this);
            super.onPause();
        }
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        if (camera == null) {
            return;
        }
        try {
            camera.getNormalCamera().setPreviewDisplay(holder);
            camera.getNormalCamera().startPreview();
        } catch (IOException e) {
            Log.e(TAG, "Could not start camera preview", e);
        }
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
    }

    @Override
    protected boolean onFocusKeyDown() {
        if (camera != null) {
            camera.getNormalCamera().autoFocus(null);
        }
        return true;
    }

    @Override
    protected boolean onFocusKeyUp() {
        if (camera != null) {
            camera.getNormalCamera().cancelAutoFocus();
        }
        return true;
    }

    @Override
    protected boolean onShutterKeyDown() {
        if (camera != null) {
            camera.getNormalCamera().takePicture(null, null, null);
        }
        return true;
    }

    @Override
    protected boolean onShutterKeyUp() {
        if (camera != null) {
            camera.cancelTakePicture();
        }
        return true;
    }

    @Override
    protected boolean onUpperDialChanged(int value) {
        if (camera != null) {
            if (value > 0) {
                camera.incrementShutterSpeed();
            } else {
                camera.decrementShutterSpeed();
            }
        }
        return true;
    }

    @Override
    protected boolean onLowerDialChanged(int value) {
        if (camera != null) {
            if (value > 0) {
                camera.incrementAperture();
            } else {
                camera.decrementAperture();
            }
        }
        return true;
    }

    @Override
    protected boolean onMenuKeyDown() {
        finish();
        return true;
    }

    @Override
    protected boolean onDeleteKeyDown() {
        finish();
        return true;
    }

    @Override
    protected void setColorDepth(boolean highQuality) {
        super.setColorDepth(false);
    }
}
