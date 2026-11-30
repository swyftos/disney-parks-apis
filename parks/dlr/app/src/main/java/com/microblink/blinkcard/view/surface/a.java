package com.microblink.blinkcard.view.surface;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.microblink.blinkcard.view.CameraAspectMode;
import dg0.r4;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface a {

    /* JADX INFO: renamed from: com.microblink.blinkcard.view.surface.a$a, reason: collision with other inner class name */
    public interface InterfaceC0077a {
        void a(float f, float f2);

        void b(float f);
    }

    void a();

    void b(r4 r4Var);

    void c(int i, int i2);

    Rect d(RectF rectF);

    void dispose();

    View getView();

    void setAspectMode(CameraAspectMode cameraAspectMode);

    void setCameraViewEventListener(InterfaceC0077a interfaceC0077a);

    void setDeviceNaturalOrientationLandscape(boolean z);

    void setHostActivityOrientation(int i);

    void setPreviewZoomScale(float f);

    void setRotation(int i);
}
