package xg0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a1 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ k a;

    public a1(k kVar) {
        this.a = kVar;
    }

    public final void a(SurfaceTexture surfaceTexture) {
        k kVar = this.a;
        kVar.e = surfaceTexture;
        kVar.b.a.r();
    }

    public final void b() {
        if (this.a.e != null) {
            zg0.e.g(this, "Releasing SurfaceTexture", new Object[0]);
            this.a.e.release();
            this.a.e = null;
        }
    }

    public final /* synthetic */ void c(SurfaceTexture surfaceTexture) {
        this.a.e = surfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(final SurfaceTexture surfaceTexture, int i, int i2) {
        zg0.e.g(this, "SurfaceTexture has become available (size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.a.b.a.y.get()) {
            return;
        }
        this.a.a.b(new Runnable() { // from class: xg0.z0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(surfaceTexture);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zg0.e.g(this, "SurfaceTexture is about to be destroyed", new Object[0]);
        i iVar = this.a.a;
        if (iVar == null) {
            zg0.e.g(this, "Immediately releasing SurfaceTexture", new Object[0]);
            return true;
        }
        iVar.b(new Runnable() { // from class: xg0.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(final SurfaceTexture surfaceTexture, int i, int i2) {
        zg0.e.g(this, "SurfaceTexture has changed size (new size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.a.b.a.y.get()) {
            return;
        }
        this.a.a.b(new Runnable() { // from class: xg0.y0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(surfaceTexture);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
