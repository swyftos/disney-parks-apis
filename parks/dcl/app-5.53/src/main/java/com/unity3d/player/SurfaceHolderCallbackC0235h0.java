package com.unity3d.player;

import android.view.SurfaceHolder;

/* JADX INFO: renamed from: com.unity3d.player.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class SurfaceHolderCallbackC0235h0 implements SurfaceHolder.Callback {
    final /* synthetic */ C0237i0 a;

    SurfaceHolderCallbackC0235h0(C0237i0 c0237i0) {
        this.a = c0237i0;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.b.updateGLDisplay(0, surfaceHolder.getSurface());
        this.a.b.sendSurfaceChangedEvent();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.a.b.updateGLDisplay(0, surfaceHolder.getSurface());
        C0237i0 c0237i0 = this.a;
        K k = c0237i0.c;
        UnityPlayer unityPlayer = c0237i0.b;
        J j = k.b;
        if (j == null || j.getParent() != null) {
            return;
        }
        unityPlayer.addView(k.b);
        unityPlayer.bringChildToFront(k.b);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C0237i0 c0237i0 = this.a;
        K k = c0237i0.c;
        C0230f c0230f = c0237i0.a;
        k.getClass();
        AbstractC0270z.Log(3, "PersistentUnitySurface.preserveContent: " + c0230f);
        if (PlatformSupport.NOUGAT_SUPPORT && k.a != null) {
            if (k.b == null) {
                k.b = new J(k.a);
            }
            k.b.a(c0230f);
        }
        this.a.b.updateGLDisplay(0, null);
    }
}
