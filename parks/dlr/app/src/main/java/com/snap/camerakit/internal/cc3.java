package com.snap.camerakit.internal;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cc3 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ bn3 a;

    public cc3(bn3 bn3Var) {
        this.a = bn3Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws IOException {
        vc0.j(surfaceTexture, "surface");
        bn3 bn3Var = this.a;
        if (((Closeable) bn3Var.e.get()) != null) {
            return;
        }
        Closeable closeableConnectOutput = bn3Var.b.connectOutput(dk0.b.f(surfaceTexture, bn3Var.d, 0, 4, (Object) null), bn3Var.c);
        while (!a0.d1.a(bn3Var.e, (Object) null, closeableConnectOutput)) {
            Closeable closeable = (Closeable) bn3Var.e.getAndSet(null);
            if (closeable != null) {
                closeable.close();
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws IOException {
        vc0.j(surfaceTexture, "surface");
        Closeable closeable = (Closeable) this.a.e.getAndSet(null);
        if (closeable == null) {
            return true;
        }
        closeable.close();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        vc0.j(surfaceTexture, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        vc0.j(surfaceTexture, "surface");
    }
}
