package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: classes10.dex */
public final class DiningDelegateAdapter_Factory implements jm0.e<DiningDelegateAdapter> {
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final jm0.j<x> timeProvider;

    private DiningDelegateAdapter_Factory(jm0.j<x> jVar, jm0.j<MyPlansRepository> jVar2) {
        this.timeProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static DiningDelegateAdapter_Factory create(jm0.j<x> jVar, jm0.j<MyPlansRepository> jVar2) {
        return new DiningDelegateAdapter_Factory(jVar, jVar2);
    }

    public static DiningDelegateAdapter newInstance(x xVar, MyPlansRepository myPlansRepository) {
        return new DiningDelegateAdapter(xVar, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningDelegateAdapter m177get() {
        return newInstance((x) this.timeProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
