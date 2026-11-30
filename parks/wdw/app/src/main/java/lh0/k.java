package lh0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements c5 {
    public final i a;
    public final m0 b;
    public d2 f;
    public SurfaceHolder c = null;
    public boolean d = false;
    public SurfaceTexture e = null;
    public final v0 g = new v0(this);
    public final a1 h = new a1(this);

    public k(i iVar, m0 m0Var) {
        this.a = iVar;
        this.b = m0Var;
    }

    @Override // lh0.c5
    public final SurfaceHolder.Callback a() {
        return this.g;
    }

    @Override // lh0.c5
    public final TextureView.SurfaceTextureListener b() {
        return this.h;
    }

    public final Surface c() {
        SurfaceHolder surfaceHolder = this.c;
        if (surfaceHolder != null) {
            return surfaceHolder.getSurface();
        }
        SurfaceTexture surfaceTexture = this.e;
        d2 d2Var = this.f;
        surfaceTexture.setDefaultBufferSize(d2Var.a, d2Var.b);
        return new Surface(this.e);
    }

    public final void d() {
        SurfaceHolder surfaceHolder = this.c;
        if (surfaceHolder != null) {
            d2 d2Var = this.f;
            surfaceHolder.setFixedSize(d2Var.a, d2Var.b);
        }
    }

    public final void e(d2 d2Var, c1 c1Var) {
        this.f = d2Var;
        if (this.c != null) {
            c1Var.a.post(new Runnable() { // from class: lh0.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d();
                }
            });
        }
    }
}
