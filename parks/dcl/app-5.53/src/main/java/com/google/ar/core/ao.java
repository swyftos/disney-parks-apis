package com.google.ar.core;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.view.Surface;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SharedCamera.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class ao {
    private CameraDevice a = null;
    private final Map b = new HashMap();
    private SurfaceTexture c = null;
    private Surface d = null;

    private ao() {
    }

    public final CameraDevice a() {
        return this.a;
    }

    public final void b(CameraDevice cameraDevice) {
        this.a = cameraDevice;
    }

    public final void c(String str, List list) {
        this.b.put(str, list);
    }

    public final SurfaceTexture d() {
        return this.c;
    }

    public final void e(SurfaceTexture surfaceTexture) {
        this.c = surfaceTexture;
    }

    public final Surface f() {
        return this.d;
    }

    public final void g(Surface surface) {
        this.d = surface;
    }

    /* synthetic */ ao(byte[] bArr) {
    }
}
