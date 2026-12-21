package com.microblink.blinkcard.view.surface;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.microblink.blinkcard.secured.llIlIIIIIl;
import com.microblink.blinkcard.view.CameraAspectMode;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface ICameraView {
    public static final float PREVIEW_SCALE_NO_ZOOM = 1.0f;

    /* JADX INFO: compiled from: line */
    public interface CameraViewEventListener {
        void onCameraPinchEvent(float f);

        void onCameraTapEvent(float f, float f2);
    }

    Rect convertRectangleToActualRect(RectF rectF);

    void dispose();

    View getView();

    int getVisibleHeight();

    int getVisibleWidth();

    void installCallback(llIlIIIIIl lliliiiiil);

    void removeCallback();

    void setAspectMode(CameraAspectMode cameraAspectMode);

    void setCameraViewEventListener(CameraViewEventListener cameraViewEventListener);

    void setDeviceNaturalOrientationLandscape(boolean z);

    void setHostActivityOrientation(int i);

    void setPreviewSize(int i, int i2);

    void setPreviewZoomScale(float f);

    void setRotation(int i);
}
