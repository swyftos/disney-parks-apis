package us;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m implements dl0.e<l> {
    private final dl0.j<Bus> busProvider;
    private final dl0.j<qt.m> facilityManagerProvider;

    private m(dl0.j<qt.m> jVar, dl0.j<Bus> jVar2) {
        this.facilityManagerProvider = jVar;
        this.busProvider = jVar2;
    }

    public static m a(dl0.j<qt.m> jVar, dl0.j<Bus> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(qt.m mVar, Bus bus) {
        return new l(mVar, bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((qt.m) this.facilityManagerProvider.get(), (Bus) this.busProvider.get());
    }
}
