package p074p;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import p062m0.h;
import p098u.C1402x;

/* JADX INFO: compiled from: DynamicRangesCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class i implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f19258a = new g(new i());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<C1402x> f19259b = Collections.singleton(C1402x.f20154d);

    i() {
    }

    @Override // p.g.a
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // p.g.a
    public Set<C1402x> b(C1402x c1402x) {
        h.b(C1402x.f20154d.equals(c1402x), "DynamicRange is not supported: " + c1402x);
        return f19259b;
    }

    @Override // p.g.a
    public Set<C1402x> c() {
        return f19259b;
    }
}
