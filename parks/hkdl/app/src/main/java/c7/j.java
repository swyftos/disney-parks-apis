package c7;

import android.view.Surface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class j extends q6.o {
    public final int d;
    public final boolean e;

    public j(Throwable th2, q6.p pVar, Surface surface) {
        super(th2, pVar);
        this.d = System.identityHashCode(surface);
        this.e = surface == null || surface.isValid();
    }
}
