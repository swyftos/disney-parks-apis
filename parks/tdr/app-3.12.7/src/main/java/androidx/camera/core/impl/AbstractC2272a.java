package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import java.util.List;
import p261u.C5151x;
import p300x.u0;

/* JADX INFO: renamed from: androidx.camera.core.impl.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2272a {
    AbstractC2272a() {
    }

    public static AbstractC2272a a(u0 u0Var, int i10, Size size, C5151x c5151x, List<E.b> list, k kVar, Range<Integer> range) {
        return new C2273b(u0Var, i10, size, c5151x, list, kVar, range);
    }

    public abstract List<E.b> b();

    public abstract C5151x c();

    public abstract int d();

    public abstract k e();

    public abstract Size f();

    public abstract u0 g();

    public abstract Range<Integer> h();

    public x i(k kVar) {
        x.a aVarD = x.a(f()).b(c()).d(kVar);
        if (h() != null) {
            aVarD.c(h());
        }
        return aVarD.a();
    }
}
