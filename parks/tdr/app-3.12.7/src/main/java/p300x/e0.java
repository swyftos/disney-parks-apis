package p300x;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: OutputSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class e0 {
    public static e0 a(Surface surface, Size size, int i10) {
        return new C5655c(surface, size, i10);
    }

    public abstract int b();

    public abstract Size c();

    public abstract Surface d();
}
