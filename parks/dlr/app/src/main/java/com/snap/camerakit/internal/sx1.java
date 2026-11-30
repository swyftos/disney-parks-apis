package com.snap.camerakit.internal;

import android.opengl.GLES20;
import java.io.Closeable;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sx1 implements Closeable {
    public final zb3 a;
    public int c;
    public FloatBuffer d;
    public FloatBuffer e;
    public un1 b = un1.CREATED;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;

    public sx1(zb3 zb3Var) {
        this.a = zb3Var;
    }

    public final void a(ma maVar, ma maVar2) throws q72 {
        un1 un1Var = this.b;
        if (un1Var != un1.CREATED && un1Var != un1.RELEASED) {
            throw new IllegalArgumentException("Cannot setup, already set up or released!");
        }
        this.d = zt1.a(qh2.a);
        zb3 zb3Var = this.a;
        zb3Var.e();
        int iGlCreateProgram = GLES20.glCreateProgram();
        zb3Var.f("glCreateProgram");
        if (iGlCreateProgram == 0) {
            throw new q72("glCreateProgram failed");
        }
        this.c = iGlCreateProgram;
        zb3 zb3Var2 = this.a;
        int i = maVar.c;
        zb3Var2.e();
        GLES20.glAttachShader(iGlCreateProgram, i);
        zb3Var2.f("glAttachShader");
        zb3 zb3Var3 = this.a;
        int i2 = this.c;
        int i3 = maVar2.c;
        zb3Var3.e();
        GLES20.glAttachShader(i2, i3);
        zb3Var3.f("glAttachShader");
        zb3 zb3Var4 = this.a;
        int i4 = this.c;
        String str = String.format("%s,%s", Arrays.copyOf(new Object[]{maVar, maVar2}, 2));
        zb3Var4.e();
        GLES20.glLinkProgram(i4);
        int[] iArr = new int[1];
        zb3Var4.e();
        GLES20.glGetProgramiv(i4, 35714, iArr, 0);
        zb3Var4.f("glGetProgramiv");
        if (iArr[0] != 1) {
            zb3Var4.e();
            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(i4);
            zb3Var4.f("glGetProgramInfoLog");
            vc0.i(strGlGetProgramInfoLog, "program: Int): String {\n…nfoLog(program)\n        }");
            fu0.a.a("Gles20Wrapper", "Could not link program: ".concat(strGlGetProgramInfoLog), new Object[0]);
            zb3Var4.e();
            GLES20.glDeleteProgram(i4);
            zb3Var4.f("glDeleteProgram");
            throw new q72("Could not link program: " + strGlGetProgramInfoLog + ", debugInfo: " + str);
        }
        zb3 zb3Var5 = this.a;
        int i5 = this.c;
        zb3Var5.e();
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i5, "aPosition");
        zb3Var5.c(iGlGetAttribLocation, "glGetAttribLocation");
        this.f = iGlGetAttribLocation;
        if (iGlGetAttribLocation == -1) {
            throw new q72("No position attribute");
        }
        zb3 zb3Var6 = this.a;
        int i6 = this.c;
        zb3Var6.e();
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(i6, "aTexCoord");
        zb3Var6.c(iGlGetAttribLocation2, "glGetAttribLocation");
        this.g = iGlGetAttribLocation2;
        if (iGlGetAttribLocation2 == -1) {
            throw new q72("No tex coord attribute");
        }
        zb3 zb3Var7 = this.a;
        int i7 = this.c;
        zb3Var7.e();
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i7, "sVideoTexture");
        zb3Var7.c(iGlGetUniformLocation, "glGetUniformLocation");
        this.h = iGlGetUniformLocation;
        if (iGlGetUniformLocation == -1) {
            throw new q72("No video texture uniform");
        }
        zb3 zb3Var8 = this.a;
        int i8 = this.c;
        zb3Var8.e();
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i8, "uModelViewProjectionMatrix");
        zb3Var8.c(iGlGetUniformLocation2, "glGetUniformLocation");
        this.i = iGlGetUniformLocation2;
        if (iGlGetUniformLocation2 == -1) {
            throw new q72("Could not get attribute location for uModelViewProjectionMatrix");
        }
        zb3 zb3Var9 = this.a;
        int i9 = this.c;
        zb3Var9.e();
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(i9, "uTexCoordMatrix");
        zb3Var9.c(iGlGetUniformLocation3, "glGetUniformLocation");
        this.j = iGlGetUniformLocation3;
        if (iGlGetUniformLocation3 == -1) {
            throw new q72("Could not get attribute location for uTexCoordMatrix");
        }
        zb3.d("TexturedQuad.setup");
        this.b = un1.SET_UP;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws q72 {
        if (this.b != un1.SET_UP) {
            return;
        }
        this.d = null;
        this.e = null;
        zb3 zb3Var = this.a;
        on5 on5Var = new on5(this.c);
        zb3Var.e();
        on5Var.a();
        zb3Var.f("glDeleteProgram");
        this.f = -1;
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.b = un1.RELEASED;
    }
}
