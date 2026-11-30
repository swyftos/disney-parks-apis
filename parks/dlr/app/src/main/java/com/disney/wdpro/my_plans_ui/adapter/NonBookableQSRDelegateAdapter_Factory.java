package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class NonBookableQSRDelegateAdapter_Factory implements tk0.e<NonBookableQSRDelegateAdapter> {
    private final tk0.j<MyPlansManager> myPlansManagerProvider;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<x> timeProvider;

    private NonBookableQSRDelegateAdapter_Factory(tk0.j<x> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<MyPlansRepository> jVar3) {
        this.timeProvider = jVar;
        this.myPlansManagerProvider = jVar2;
        this.myPlansRepositoryProvider = jVar3;
    }

    public static NonBookableQSRDelegateAdapter_Factory create(tk0.j<x> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<MyPlansRepository> jVar3) {
        return new NonBookableQSRDelegateAdapter_Factory(jVar, jVar2, jVar3);
    }

    public static NonBookableQSRDelegateAdapter newInstance(x xVar, MyPlansManager myPlansManager, MyPlansRepository myPlansRepository) {
        return new NonBookableQSRDelegateAdapter(xVar, myPlansManager, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NonBookableQSRDelegateAdapter m196get() {
        return newInstance((x) this.timeProvider.get(), (MyPlansManager) this.myPlansManagerProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
