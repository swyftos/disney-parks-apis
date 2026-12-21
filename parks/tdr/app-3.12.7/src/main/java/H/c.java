package H;

import G.C;
import G.C0822z;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Map;
import p261u.C5151x;
import p261u.N;
import p261u.O;
import p261u.c0;

/* JADX INFO: compiled from: DualOpenGlRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends C0822z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2399n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2400o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final N f2401p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final N f2402q;

    public c(N n10, N n11) {
        this.f2401p = n10;
        this.f2402q = n11;
    }

    private static float[] u(Size size, Size size2, N n10) {
        float[] fArrL = I.d.l();
        float[] fArrL2 = I.d.l();
        float[] fArrL3 = I.d.l();
        Matrix.scaleM(fArrL, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArrL2, 0, n10.c() / n10.e(), n10.d() / n10.b(), 0.0f);
        Matrix.multiplyMM(fArrL3, 0, fArrL, 0, fArrL2, 0);
        return fArrL3;
    }

    private void w(I.g gVar, c0 c0Var, SurfaceTexture surfaceTexture, N n10, int i10, boolean z10) {
        s(i10);
        GLES20.glViewport(0, 0, gVar.c(), gVar.b());
        GLES20.glScissor(0, 0, gVar.c(), gVar.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        c0Var.s(fArr2, fArr, z10);
        I.d.f fVar = (I.d.f) p146l0.h.g(this.f2232k);
        if (fVar instanceof I.d.g) {
            ((I.d.g) fVar).h(fArr2);
        }
        fVar.e(u(new Size((int) (gVar.c() * n10.e()), (int) (gVar.b() * n10.b())), new Size(gVar.c(), gVar.b()), n10));
        fVar.d(n10.a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        I.d.g("glDrawArrays");
        GLES20.glDisable(3042);
    }

    @Override // G.C0822z
    public I.e h(C5151x c5151x, Map<I.d.e, C> map) {
        I.e eVarH = super.h(c5151x, map);
        this.f2399n = I.d.p();
        this.f2400o = I.d.p();
        return eVarH;
    }

    @Override // G.C0822z
    public void k() {
        super.k();
        this.f2399n = -1;
        this.f2400o = -1;
    }

    public int t(boolean z10) {
        I.d.i(this.f2222a, true);
        I.d.h(this.f2224c);
        return z10 ? this.f2399n : this.f2400o;
    }

    public void v(long j10, Surface surface, c0 c0Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        I.d.i(this.f2222a, true);
        I.d.h(this.f2224c);
        I.g gVarF = f(surface);
        if (gVarF == I.d.f2652l) {
            gVarF = c(surface);
            if (gVarF == null) {
                return;
            } else {
                this.f2223b.put(surface, gVarF);
            }
        }
        I.g gVar = gVarF;
        if (surface != this.f2230i) {
            i(gVar.a());
            this.f2230i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        w(gVar, c0Var, surfaceTexture, this.f2401p, this.f2399n, true);
        w(gVar, c0Var, surfaceTexture2, this.f2402q, this.f2400o, true);
        EGLExt.eglPresentationTimeANDROID(this.f2225d, gVar.a(), j10);
        if (EGL14.eglSwapBuffers(this.f2225d, gVar.a())) {
            return;
        }
        O.l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }
}
