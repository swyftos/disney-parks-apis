package I;

import G.N;
import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;
import p117y.q;

/* JADX INFO: compiled from: OutConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f {
    public static f h(int i5, int i6, Rect rect, Size size, int i7, boolean z4) {
        return i(i5, i6, rect, size, i7, z4, false);
    }

    public static f i(int i5, int i6, Rect rect, Size size, int i7, boolean z4, boolean z5) {
        return new b(UUID.randomUUID(), i5, i6, rect, size, i7, z4, z5);
    }

    public static f j(N n5) {
        return h(n5.t(), n5.p(), n5.n(), q.f(n5.n(), n5.q()), n5.q(), n5.w());
    }

    public abstract Rect a();

    public abstract int b();

    public abstract int c();

    public abstract Size d();

    public abstract int e();

    abstract UUID f();

    public abstract boolean g();

    public abstract boolean k();
}
