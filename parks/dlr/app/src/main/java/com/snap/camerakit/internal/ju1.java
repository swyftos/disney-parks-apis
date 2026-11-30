package com.snap.camerakit.internal;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ju1 implements ya4, r03, k90, oa2, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, c74, js1 {
    public final /* synthetic */ le2 a;

    public ju1(le2 le2Var) {
        this.a = le2Var;
    }

    @Override // com.snap.camerakit.internal.r03
    public final void A(th4 th4Var, cc1 cc1Var) {
        this.a.getClass();
        this.a.f.A(th4Var, cc1Var);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void B(th4 th4Var, cc1 cc1Var) {
        this.a.getClass();
        this.a.f.B(th4Var, cc1Var);
    }

    @Override // com.snap.camerakit.internal.r03
    public final void C(int i, long j, long j2) {
        this.a.f.C(i, j, j2);
    }

    @Override // com.snap.camerakit.internal.r03
    public final void D(xm xmVar) {
        this.a.f.D(xmVar);
        this.a.getClass();
        this.a.getClass();
    }

    @Override // com.snap.camerakit.internal.r03
    public final void G(String str, long j, long j2) {
        this.a.f.G(str, j, j2);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void H(String str, long j, long j2) {
        this.a.f.H(str, j, j2);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void J(int i, long j) {
        this.a.f.J(i, j);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void L(Object obj, long j) {
        this.a.f.L(obj, j);
        le2 le2Var = this.a;
        if (le2Var.n == obj) {
            Iterator it = le2Var.e.iterator();
            while (it.hasNext()) {
                ((gj4) it.next()).a();
            }
        }
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void a(String str) {
        this.a.f.a(str);
    }

    @Override // com.snap.camerakit.internal.r03
    public final void b(String str) {
        this.a.f.b(str);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void d(int i, long j) {
        this.a.f.d(i, j);
    }

    @Override // com.snap.camerakit.internal.c74
    public final void e(int i, boolean z) {
        le2.q(this.a);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void i(in4 in4Var) {
        this.a.getClass();
        this.a.f.i(in4Var);
        Iterator it = this.a.e.iterator();
        while (it.hasNext()) {
            ((gj4) it.next()).i(in4Var);
        }
    }

    @Override // com.snap.camerakit.internal.r03
    public final void l(boolean z) {
        le2 le2Var = this.a;
        if (le2Var.t == z) {
            return;
        }
        le2Var.t = z;
        le2Var.f.l(z);
        Iterator it = le2Var.e.iterator();
        while (it.hasNext()) {
            ((gj4) it.next()).l(le2Var.t);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        le2.r(this.a, surfaceTexture);
        this.a.l(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.a.o(null);
        this.a.l(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.a.l(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.l(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.a.getClass();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.a.getClass();
        this.a.l(0, 0);
    }

    @Override // com.snap.camerakit.internal.r03
    public final void t(xm xmVar) {
        this.a.getClass();
        this.a.f.t(xmVar);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void u(xm xmVar) {
        this.a.f.u(xmVar);
        this.a.getClass();
        this.a.getClass();
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void v(xm xmVar) {
        this.a.getClass();
        this.a.f.v(xmVar);
    }

    @Override // com.snap.camerakit.internal.r03
    public final void w(Exception exc) {
        this.a.f.w(exc);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void x(Exception exc) {
        this.a.f.x(exc);
    }

    @Override // com.snap.camerakit.internal.r03
    public final void z(Exception exc) {
        this.a.f.z(exc);
    }

    @Override // com.snap.camerakit.internal.r03
    public final void a(long j) {
        this.a.f.a(j);
    }

    @Override // com.snap.camerakit.internal.c74
    public final void a(boolean z) {
        this.a.getClass();
    }

    @Override // com.snap.camerakit.internal.c74
    public final void a(int i) {
        le2.q(this.a);
    }
}
