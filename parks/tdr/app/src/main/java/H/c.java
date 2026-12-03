package H;

import G.C;
import G.C0368z;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Map;
import p098u.C1402x;
import p098u.N;
import p098u.O;
import p098u.c0;

/* JADX INFO: compiled from: DualOpenGlRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends C0368z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1122n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1123o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final N f1124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final N f1125q;

    public c(N n5, N n6) {
        this.f1124p = n5;
        this.f1125q = n6;
    }

    private static float[] u(Size size, Size size2, N n5) {
        float[] fArrL = I.d.l();
        float[] fArrL2 = I.d.l();
        float[] fArrL3 = I.d.l();
        Matrix.scaleM(fArrL, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArrL2, 0, n5.c() / n5.e(), n5.d() / n5.b(), 0.0f);
        Matrix.multiplyMM(fArrL3, 0, fArrL, 0, fArrL2, 0);
        return fArrL3;
    }

    private void w(I.g gVar, c0 c0Var, SurfaceTexture surfaceTexture, N n5, int i5, boolean z4) {
        s(i5);
        GLES20.glViewport(0, 0, gVar.c(), gVar.b());
        GLES20.glScissor(0, 0, gVar.c(), gVar.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        c0Var.r(fArr2, fArr, z4);
        I.d.f fVar = (I.d.f) p062m0.h.g(this.f1091k);
        if (fVar instanceof I.d.g) {
            ((I.d.g) fVar).h(fArr2);
        }
        fVar.e(u(new Size((int) (gVar.c() * n5.e()), (int) (gVar.b() * n5.b())), new Size(gVar.c(), gVar.b()), n5));
        fVar.d(n5.a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        I.d.g("glDrawArrays");
        GLES20.glDisable(3042);
    }

    @Override // G.C0368z
    public I.e h(C1402x c1402x, Map<I.d.e, C> map) {
        I.e eVarH = super.h(c1402x, map);
        this.f1122n = I.d.p();
        this.f1123o = I.d.p();
        return eVarH;
    }

    @Override // G.C0368z
    public void k() {
        super.k();
        this.f1122n = -1;
        this.f1123o = -1;
    }

    public int t(boolean z4) {
        I.d.i(this.f1081a, true);
        I.d.h(this.f1083c);
        return z4 ? this.f1122n : this.f1123o;
    }

    public void v(long j5, Surface surface, c0 c0Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        I.d.i(this.f1081a, true);
        I.d.h(this.f1083c);
        I.g gVarF = f(surface);
        if (gVarF == I.d.f1289l) {
            gVarF = c(surface);
            if (gVarF == null) {
                return;
            } else {
                this.f1082b.put(surface, gVarF);
            }
        }
        I.g gVar = gVarF;
        if (surface != this.f1089i) {
            i(gVar.a());
            this.f1089i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        w(gVar, c0Var, surfaceTexture, this.f1124p, this.f1122n, true);
        w(gVar, c0Var, surfaceTexture2, this.f1125q, this.f1123o, true);
        EGLExt.eglPresentationTimeANDROID(this.f1084d, gVar.a(), j5);
        if (EGL14.eglSwapBuffers(this.f1084d, gVar.a())) {
            return;
        }
        O.l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }
}
