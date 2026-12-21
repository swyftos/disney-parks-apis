package p196p;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import p146l0.h;
import p261u.C5151x;

/* JADX INFO: compiled from: DynamicRangesCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class i implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f49809a = new g(new i());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<C5151x> f49810b = Collections.singleton(C5151x.f54835d);

    i() {
    }

    @Override // p.g.a
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // p.g.a
    public Set<C5151x> b(C5151x c5151x) {
        h.b(C5151x.f54835d.equals(c5151x), "DynamicRange is not supported: " + c5151x);
        return f49810b;
    }

    @Override // p.g.a
    public Set<C5151x> c() {
        return f49810b;
    }
}
