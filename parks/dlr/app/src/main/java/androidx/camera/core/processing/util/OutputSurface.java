package androidx.camera.core.processing.util;

import android.opengl.EGLSurface;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class OutputSurface {
    public static OutputSurface of(EGLSurface eGLSurface, int i6, int i7) {
        return new AutoValue_OutputSurface(eGLSurface, i6, i7);
    }

    public abstract EGLSurface getEglSurface();

    public abstract int getHeight();

    public abstract int getWidth();
}
