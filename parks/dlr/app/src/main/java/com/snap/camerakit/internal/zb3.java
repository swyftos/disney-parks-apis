package com.snap.camerakit.internal;

import android.opengl.GLES20;
import android.opengl.GLU;
import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zb3 {
    public final boolean a = false;

    public static void b() {
        GLES20.glFinish();
    }

    public static void d(String str) throws q72 {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": glError ");
        do {
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (iGlGetError == 1285) {
                strGluErrorString = strGluErrorString + t2.a();
            }
            if (sb.length() <= 1000) {
                sb.append(iGlGetError);
                sb.append(Constants.SINGLE_SPACE);
                sb.append(strGluErrorString);
                sb.append(", ");
            }
            iGlGetError = GLES20.glGetError();
        } while (iGlGetError != 0);
        String string = sb.toString();
        vc0.i(string, "stringBuilder.toString()");
        throw new q72(string);
    }

    public final String a(int i) throws q72 {
        e();
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(i);
        f("glGetShaderInfoLog");
        vc0.i(strGlGetShaderInfoLog, "result");
        return strGlGetShaderInfoLog;
    }

    public final void c(int i, String str) throws q72 {
        if (i == -1) {
            d(str);
        } else {
            f(str);
        }
    }

    public final void e() throws q72 {
        if (this.a) {
            d("precheck");
        }
    }

    public final void f(String str) throws q72 {
        if (this.a) {
            d(str);
        }
    }
}
