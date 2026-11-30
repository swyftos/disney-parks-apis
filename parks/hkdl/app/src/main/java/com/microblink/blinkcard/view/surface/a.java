package com.microblink.blinkcard.view.surface;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.microblink.blinkcard.view.CameraAspectMode;
import xg0.q4;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface a {

    /* JADX INFO: renamed from: com.microblink.blinkcard.view.surface.a$a, reason: collision with other inner class name */
    public interface InterfaceC0059a {
        void a(float f, float f2);

        void b(float f);
    }

    void a();

    void b(q4 q4Var);

    void c(int i, int i2);

    Rect d(RectF rectF);

    void dispose();

    View getView();

    void setAspectMode(CameraAspectMode cameraAspectMode);

    void setCameraViewEventListener(InterfaceC0059a interfaceC0059a);

    void setDeviceNaturalOrientationLandscape(boolean z);

    void setHostActivityOrientation(int i);

    void setPreviewZoomScale(float f);

    void setRotation(int i);
}
