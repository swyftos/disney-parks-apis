package androidx.media3.common.util;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: GlProgram.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f19267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0229b[] f19268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, a> f19269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, C0229b> f19270e;

    /* JADX INFO: compiled from: GlProgram.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f19271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19272b;

        private a(String str, int i10) {
            this.f19271a = str;
            this.f19272b = i10;
        }

        public static a a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new a(str, b.f(i10, str));
        }
    }

    /* JADX INFO: renamed from: androidx.media3.common.util.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlProgram.java */
    private static final class C0229b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f19273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f19276d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f19277e = new int[4];

        private C0229b(String str, int i10, int i11) {
            this.f19273a = str;
            this.f19274b = i10;
            this.f19275c = i11;
        }

        public static C0229b a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new C0229b(str, b.i(i10, str), iArr2[0]);
        }
    }

    public b(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f19266a = iGlCreateProgram;
        GlUtil.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f19269d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f19267b = new a[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            a aVarA = a.a(this.f19266a, i10);
            this.f19267b[i10] = aVarA;
            this.f19269d.put(aVarA.f19271a, aVarA);
        }
        this.f19270e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f19266a, 35718, iArr3, 0);
        this.f19268c = new C0229b[iArr3[0]];
        for (int i11 = 0; i11 < iArr3[0]; i11++) {
            C0229b c0229bA = C0229b.a(this.f19266a, i11);
            this.f19268c[i11] = c0229bA;
            this.f19270e.put(c0229bA.f19273a, c0229bA);
        }
        GlUtil.b();
    }

    private static void d(int i10, int i11, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    private int g(String str) {
        return f(this.f19266a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    public int e(String str) throws GlUtil.GlException {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        GlUtil.b();
        return iG;
    }

    public int j(String str) {
        return i(this.f19266a, str);
    }
}
