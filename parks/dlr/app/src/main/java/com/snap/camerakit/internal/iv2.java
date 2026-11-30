package com.snap.camerakit.internal;

import android.content.Context;
import android.hardware.display.DisplayManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iv2 implements xa2, DisplayManager.DisplayListener {
    public final DisplayManager a;
    public w02 b;

    public iv2(DisplayManager displayManager) {
        this.a = displayManager;
    }

    public static iv2 b(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager != null) {
            return new iv2(displayManager);
        }
        return null;
    }

    @Override // com.snap.camerakit.internal.xa2
    public final void a(w02 w02Var) {
        this.b = w02Var;
        this.a.registerDisplayListener(this, up3.i(null));
        w02Var.a(this.a.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        w02 w02Var = this.b;
        if (w02Var == null || i != 0) {
            return;
        }
        w02Var.a(this.a.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }

    @Override // com.snap.camerakit.internal.xa2
    public final void a() {
        this.a.unregisterDisplayListener(this);
        this.b = null;
    }
}
