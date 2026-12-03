package p074p;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p098u.C1402x;

/* JADX INFO: compiled from: DynamicRangesCompatApi33Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class h implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicRangeProfiles f19257a;

    h(Object obj) {
        this.f19257a = (DynamicRangeProfiles) obj;
    }

    private Long d(C1402x c1402x) {
        return d.a(c1402x, this.f19257a);
    }

    private static Set<C1402x> e(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(f(it.next().longValue()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static C1402x f(long j5) {
        return (C1402x) p062m0.h.h(d.b(j5), "Dynamic range profile cannot be converted to a DynamicRange object: " + j5);
    }

    @Override // p.g.a
    public DynamicRangeProfiles a() {
        return this.f19257a;
    }

    @Override // p.g.a
    public Set<C1402x> b(C1402x c1402x) {
        Long lD = d(c1402x);
        p062m0.h.b(lD != null, "DynamicRange is not supported: " + c1402x);
        return e(this.f19257a.getProfileCaptureRequestConstraints(lD.longValue()));
    }

    @Override // p.g.a
    public Set<C1402x> c() {
        return e(this.f19257a.getSupportedProfiles());
    }
}
