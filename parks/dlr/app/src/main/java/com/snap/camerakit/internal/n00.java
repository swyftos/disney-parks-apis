package com.snap.camerakit.internal;

import android.view.Surface;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n00 extends fd3 {
    public n00(IllegalStateException illegalStateException, do3 do3Var, Surface surface) {
        super(illegalStateException, do3Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
    }
}
