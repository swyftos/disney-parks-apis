package com.disney.wdpro.itinerary_cache.domain.interactor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class t implements dl0.e<s> {
    private final dl0.j<mw.l> geniePlusItemDaoProvider;
    private final dl0.j<mw.n> guestDaoProvider;

    private t(dl0.j<mw.n> jVar, dl0.j<mw.l> jVar2) {
        this.guestDaoProvider = jVar;
        this.geniePlusItemDaoProvider = jVar2;
    }

    public static t a(dl0.j<mw.n> jVar, dl0.j<mw.l> jVar2) {
        return new t(jVar, jVar2);
    }

    public static s c(mw.n nVar, mw.l lVar) {
        return new s(nVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((mw.n) this.guestDaoProvider.get(), (mw.l) this.geniePlusItemDaoProvider.get());
    }
}
