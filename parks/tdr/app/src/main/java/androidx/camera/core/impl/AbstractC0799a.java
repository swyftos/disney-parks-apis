package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import java.util.List;
import p098u.C1402x;
import p112x.u0;

/* JADX INFO: renamed from: androidx.camera.core.impl.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0799a {
    AbstractC0799a() {
    }

    public static AbstractC0799a a(u0 u0Var, int i5, Size size, C1402x c1402x, List<E.b> list, k kVar, Range<Integer> range) {
        return new C0800b(u0Var, i5, size, c1402x, list, kVar, range);
    }

    public abstract List<E.b> b();

    public abstract C1402x c();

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
