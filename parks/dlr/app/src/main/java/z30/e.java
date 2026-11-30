package z30;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e implements tk0.e<d> {
    private final j<com.disney.wdpro.park.monitor.j> speedTrackerProvider;

    private e(j<com.disney.wdpro.park.monitor.j> jVar) {
        this.speedTrackerProvider = jVar;
    }

    public static e a(j<com.disney.wdpro.park.monitor.j> jVar) {
        return new e(jVar);
    }

    public static d c(com.disney.wdpro.park.monitor.j jVar) {
        return new d(jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.park.monitor.j) this.speedTrackerProvider.get());
    }
}
