package z5;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.Matrix;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f24879a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f24880b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f24881c = {12445, 13120, 12344, 12344};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f24882d = {12445, 13632, 12344, 12344};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f24883e = {12344};

    public static final class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.common.collect.j0<Integer> f24884a;

        public a(String str) {
            this(str, com.google.common.collect.j0.w());
        }

        public a(String str, List<Integer> list) {
            super(str);
            this.f24884a = com.google.common.collect.j0.q(list);
        }
    }

    public static void a(int i6, int i7, int i8) throws a {
        GLES20.glBindTexture(i6, i7);
        b();
        GLES20.glTexParameteri(i6, 10240, i8);
        b();
        GLES20.glTexParameteri(i6, 10241, i8);
        b();
        GLES20.glTexParameteri(i6, 10242, 33071);
        b();
        GLES20.glTexParameteri(i6, 10243, 33071);
        b();
    }

    public static void b() throws a {
        StringBuilder sb = new StringBuilder();
        com.google.common.collect.j0.a aVar = new com.google.common.collect.j0.a();
        boolean z6 = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z6) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            aVar.i(Integer.valueOf(iGlGetError));
            z6 = true;
        }
        if (z6) {
            throw new a(sb.toString(), aVar.m());
        }
    }

    public static void c(boolean z6, String str) throws a {
        if (!z6) {
            throw new a(str);
        }
    }

    private static FloatBuffer d(int i6) {
        return ByteBuffer.allocateDirect(i6 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static FloatBuffer e(float[] fArr) {
        return (FloatBuffer) d(fArr.length).put(fArr).flip();
    }

    public static int f() throws a {
        int iG = g();
        a(36197, iG, 9729);
        return iG;
    }

    public static int g() throws a {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b();
        return iArr[0];
    }

    public static EGLDisplay h() throws a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        c(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
        c(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
        b();
        return eGLDisplayEglGetDisplay;
    }

    public static boolean i() throws a {
        return l("EGL_EXT_gl_colorspace_bt2020_hlg");
    }

    public static boolean j() throws a {
        return Build.VERSION.SDK_INT >= 33 && l("EGL_EXT_gl_colorspace_bt2020_pq");
    }

    public static boolean k(int i6) throws a {
        if (i6 == 6) {
            return j();
        }
        if (i6 == 7) {
            return i();
        }
        return true;
    }

    private static boolean l(String str) throws a {
        String strEglQueryString = EGL14.eglQueryString(h(), 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    public static boolean m(Context context) throws a {
        return l("EGL_EXT_protected_content");
    }

    public static boolean n() throws a {
        return l("EGL_KHR_surfaceless_context");
    }

    public static void o(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }
}
