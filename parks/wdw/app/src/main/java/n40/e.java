package n40;

import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class e implements jm0.e<d> {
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
