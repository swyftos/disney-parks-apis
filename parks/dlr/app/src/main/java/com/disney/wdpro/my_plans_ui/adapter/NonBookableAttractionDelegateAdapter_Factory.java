package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class NonBookableAttractionDelegateAdapter_Factory implements tk0.e<NonBookableAttractionDelegateAdapter> {
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<x> timeProvider;

    private NonBookableAttractionDelegateAdapter_Factory(tk0.j<x> jVar, tk0.j<MyPlansRepository> jVar2) {
        this.timeProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static NonBookableAttractionDelegateAdapter_Factory create(tk0.j<x> jVar, tk0.j<MyPlansRepository> jVar2) {
        return new NonBookableAttractionDelegateAdapter_Factory(jVar, jVar2);
    }

    public static NonBookableAttractionDelegateAdapter newInstance(x xVar, MyPlansRepository myPlansRepository) {
        return new NonBookableAttractionDelegateAdapter(xVar, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NonBookableAttractionDelegateAdapter m192get() {
        return newInstance((x) this.timeProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
