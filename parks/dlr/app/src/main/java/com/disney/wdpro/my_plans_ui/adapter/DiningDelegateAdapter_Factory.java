package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class DiningDelegateAdapter_Factory implements tk0.e<DiningDelegateAdapter> {
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<x> timeProvider;

    private DiningDelegateAdapter_Factory(tk0.j<x> jVar, tk0.j<MyPlansRepository> jVar2) {
        this.timeProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static DiningDelegateAdapter_Factory create(tk0.j<x> jVar, tk0.j<MyPlansRepository> jVar2) {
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
