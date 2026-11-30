package com.snap.camerakit.internal;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gw1 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final cn0 b;
    public boolean c;

    public gw1(cn0 cn0Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = cn0Var;
        this.a = z;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.c) {
                    cn0 cn0Var = this.b;
                    cn0Var.b.getClass();
                    cn0Var.b.sendEmptyMessage(2);
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
