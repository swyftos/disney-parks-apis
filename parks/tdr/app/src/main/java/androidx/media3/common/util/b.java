package androidx.media3.common.util;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: GlProgram.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f9915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0113b[] f9916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, a> f9917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, C0113b> f9918e;

    /* JADX INFO: compiled from: GlProgram.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9920b;

        private a(String str, int i5) {
            this.f9919a = str;
            this.f9920b = i5;
        }

        public static a a(int i5, int i6) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i5, 35722, iArr, 0);
            int i7 = iArr[0];
            byte[] bArr = new byte[i7];
            GLES20.glGetActiveAttrib(i5, i6, i7, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new a(str, b.f(i5, str));
        }
    }

    /* JADX INFO: renamed from: androidx.media3.common.util.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlProgram.java */
    private static final class C0113b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f9924d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f9925e = new int[4];

        private C0113b(String str, int i5, int i6) {
            this.f9921a = str;
            this.f9922b = i5;
            this.f9923c = i6;
        }

        public static C0113b a(int i5, int i6) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i5, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i7 = iArr[0];
            byte[] bArr = new byte[i7];
            GLES20.glGetActiveUniform(i5, i6, i7, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new C0113b(str, b.i(i5, str), iArr2[0]);
        }
    }

    public b(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f9914a = iGlCreateProgram;
        GlUtil.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f9917d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f9915b = new a[iArr2[0]];
        for (int i5 = 0; i5 < iArr2[0]; i5++) {
            a aVarA = a.a(this.f9914a, i5);
            this.f9915b[i5] = aVarA;
            this.f9917d.put(aVarA.f9919a, aVarA);
        }
        this.f9918e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f9914a, 35718, iArr3, 0);
        this.f9916c = new C0113b[iArr3[0]];
        for (int i6 = 0; i6 < iArr3[0]; i6++) {
            C0113b c0113bA = C0113b.a(this.f9914a, i6);
            this.f9916c[i6] = c0113bA;
            this.f9918e.put(c0113bA.f9921a, c0113bA);
        }
        GlUtil.b();
    }

    private static void d(int i5, int i6, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i6);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i5, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i5, String str) {
        return GLES20.glGetAttribLocation(i5, str);
    }

    private int g(String str) {
        return f(this.f9914a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i5 = 0; i5 < bArr.length; i5++) {
            if (bArr[i5] == 0) {
                return i5;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i5, String str) {
        return GLES20.glGetUniformLocation(i5, str);
    }

    public int e(String str) throws GlUtil.GlException {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        GlUtil.b();
        return iG;
    }

    public int j(String str) {
        return i(this.f9914a, str);
    }
}
