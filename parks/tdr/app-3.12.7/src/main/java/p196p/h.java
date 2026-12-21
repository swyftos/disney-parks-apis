package p196p;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p261u.C5151x;

/* JADX INFO: compiled from: DynamicRangesCompatApi33Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class h implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicRangeProfiles f49808a;

    h(Object obj) {
        this.f49808a = (DynamicRangeProfiles) obj;
    }

    private Long d(C5151x c5151x) {
        return d.a(c5151x, this.f49808a);
    }

    private static Set<C5151x> e(Set<Long> set) {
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

    private static C5151x f(long j10) {
        return (C5151x) p146l0.h.h(d.b(j10), "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
    }

    @Override // p.g.a
    public DynamicRangeProfiles a() {
        return this.f49808a;
    }

    @Override // p.g.a
    public Set<C5151x> b(C5151x c5151x) {
        Long lD = d(c5151x);
        p146l0.h.b(lD != null, "DynamicRange is not supported: " + c5151x);
        return e(this.f49808a.getProfileCaptureRequestConstraints(lD.longValue()));
    }

    @Override // p.g.a
    public Set<C5151x> c() {
        return e(this.f49808a.getSupportedProfiles());
    }
}
