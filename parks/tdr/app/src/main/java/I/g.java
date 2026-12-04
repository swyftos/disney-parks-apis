package I;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: OutputSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class g {
    public static g d(EGLSurface eGLSurface, int i5, int i6) {
        return new c(eGLSurface, i5, i6);
    }

    public abstract EGLSurface a();

    public abstract int b();

    public abstract int c();
}
