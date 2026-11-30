package com.disney.wdpro.itinerary_cache.domain.interactor;

import mw.t1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b1 implements dl0.e<a1> {
    private final dl0.j<mw.n> guestDaoProvider;
    private final dl0.j<t1> personalScheduleItemDaoProvider;

    private b1(dl0.j<mw.n> jVar, dl0.j<t1> jVar2) {
        this.guestDaoProvider = jVar;
        this.personalScheduleItemDaoProvider = jVar2;
    }

    public static b1 a(dl0.j<mw.n> jVar, dl0.j<t1> jVar2) {
        return new b1(jVar, jVar2);
    }

    public static a1 c(mw.n nVar, t1 t1Var) {
        return new a1(nVar, t1Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a1 get() {
        return c((mw.n) this.guestDaoProvider.get(), (t1) this.personalScheduleItemDaoProvider.get());
    }
}
