package z5;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f24867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f24868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, a> f24869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, b> f24870e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f24872b;

        private a(String str, int i6) {
            this.f24871a = str;
            this.f24872b = i6;
        }

        public static a a(int i6, int i7) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i6, 35722, iArr, 0);
            int i8 = iArr[0];
            byte[] bArr = new byte[i8];
            GLES20.glGetActiveAttrib(i6, i7, i8, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, p.h(bArr));
            return new a(str, p.f(i6, str));
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f24874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f24875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f24876d = new float[16];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f24877e = new int[4];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f24878f = 9729;

        private b(String str, int i6, int i7) {
            this.f24873a = str;
            this.f24874b = i6;
            this.f24875c = i7;
        }

        public static b a(int i6, int i7) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i8 = iArr[0];
            byte[] bArr = new byte[i8];
            GLES20.glGetActiveUniform(i6, i7, i8, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, p.h(bArr));
            return new b(str, p.i(i6, str), iArr2[0]);
        }
    }

    public p(String str, String str2) throws q.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f24866a = iGlCreateProgram;
        q.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        q.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f24869d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f24867b = new a[iArr2[0]];
        for (int i6 = 0; i6 < iArr2[0]; i6++) {
            a aVarA = a.a(this.f24866a, i6);
            this.f24867b[i6] = aVarA;
            this.f24869d.put(aVarA.f24871a, aVarA);
        }
        this.f24870e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f24866a, 35718, iArr3, 0);
        this.f24868c = new b[iArr3[0]];
        for (int i7 = 0; i7 < iArr3[0]; i7++) {
            b bVarA = b.a(this.f24866a, i7);
            this.f24868c[i7] = bVarA;
            this.f24870e.put(bVarA.f24873a, bVarA);
        }
        q.b();
    }

    private static void d(int i6, int i7, String str) throws q.a {
        int iGlCreateShader = GLES20.glCreateShader(i7);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        q.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i6, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        q.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i6, String str) {
        return GLES20.glGetAttribLocation(i6, str);
    }

    private int g(String str) {
        return f(this.f24866a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i6 = 0; i6 < bArr.length; i6++) {
            if (bArr[i6] == 0) {
                return i6;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i6, String str) {
        return GLES20.glGetUniformLocation(i6, str);
    }

    public int e(String str) throws q.a {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        q.b();
        return iG;
    }

    public int j(String str) {
        return i(this.f24866a, str);
    }
}
