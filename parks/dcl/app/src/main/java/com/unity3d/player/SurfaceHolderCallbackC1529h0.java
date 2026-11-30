package com.unity3d.player;

import android.view.SurfaceHolder;

/* JADX INFO: renamed from: com.unity3d.player.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class SurfaceHolderCallbackC1529h0 implements SurfaceHolder.Callback {
    final /* synthetic */ C1531i0 a;

    SurfaceHolderCallbackC1529h0(C1531i0 c1531i0) {
        this.a = c1531i0;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.b.updateGLDisplay(0, surfaceHolder.getSurface());
        this.a.b.sendSurfaceChangedEvent();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.a.b.updateGLDisplay(0, surfaceHolder.getSurface());
        C1531i0 c1531i0 = this.a;
        K k = c1531i0.c;
        UnityPlayer unityPlayer = c1531i0.b;
        J j = k.b;
        if (j == null || j.getParent() != null) {
            return;
        }
        unityPlayer.addView(k.b);
        unityPlayer.bringChildToFront(k.b);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C1531i0 c1531i0 = this.a;
        K k = c1531i0.c;
        C1524f c1524f = c1531i0.a;
        k.getClass();
        AbstractC1564z.Log(3, "PersistentUnitySurface.preserveContent: " + c1524f);
        if (PlatformSupport.NOUGAT_SUPPORT && k.a != null) {
            if (k.b == null) {
                k.b = new J(k.a);
            }
            k.b.a(c1524f);
        }
        this.a.b.updateGLDisplay(0, null);
    }
}
