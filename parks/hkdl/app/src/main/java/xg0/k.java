package xg0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class k implements b5 {
    public final i a;
    public final m0 b;
    public c2 f;
    public SurfaceHolder c = null;
    public boolean d = false;
    public SurfaceTexture e = null;
    public final v0 g = new v0(this);
    public final a1 h = new a1(this);

    public k(i iVar, m0 m0Var) {
        this.a = iVar;
        this.b = m0Var;
    }

    @Override // xg0.b5
    public final SurfaceHolder.Callback a() {
        return this.g;
    }

    @Override // xg0.b5
    public final TextureView.SurfaceTextureListener b() {
        return this.h;
    }

    public final Surface c() {
        SurfaceHolder surfaceHolder = this.c;
        if (surfaceHolder != null) {
            return surfaceHolder.getSurface();
        }
        SurfaceTexture surfaceTexture = this.e;
        c2 c2Var = this.f;
        surfaceTexture.setDefaultBufferSize(c2Var.a, c2Var.b);
        return new Surface(this.e);
    }

    public final void d() {
        SurfaceHolder surfaceHolder = this.c;
        if (surfaceHolder != null) {
            c2 c2Var = this.f;
            surfaceHolder.setFixedSize(c2Var.a, c2Var.b);
        }
    }

    public final void e(c2 c2Var, c1 c1Var) {
        this.f = c2Var;
        if (this.c != null) {
            c1Var.a.post(new Runnable() { // from class: xg0.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            });
        }
    }
}
