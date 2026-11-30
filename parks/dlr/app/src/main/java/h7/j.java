package h7;

import android.view.Surface;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class j extends u6.o {
    public final int d;
    public final boolean e;

    public j(Throwable th2, u6.p pVar, Surface surface) {
        super(th2, pVar);
        this.d = System.identityHashCode(surface);
        this.e = surface == null || surface.isValid();
    }
}
