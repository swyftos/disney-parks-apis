package iu;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<qt.m> facilityManagerProvider;
    private final dl0.j<au.y> finderItemSorterProvider;

    private o(dl0.j<au.y> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<qt.m> jVar3) {
        this.finderItemSorterProvider = jVar;
        this.busProvider = jVar2;
        this.facilityManagerProvider = jVar3;
    }

    public static o a(dl0.j<au.y> jVar, dl0.j<StickyEventBus> jVar2, dl0.j<qt.m> jVar3) {
        return new o(jVar, jVar2, jVar3);
    }

    public static n c(au.y yVar, StickyEventBus stickyEventBus, qt.m mVar) {
        return new n(yVar, stickyEventBus, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((au.y) this.finderItemSorterProvider.get(), (StickyEventBus) this.busProvider.get(), (qt.m) this.facilityManagerProvider.get());
    }
}
