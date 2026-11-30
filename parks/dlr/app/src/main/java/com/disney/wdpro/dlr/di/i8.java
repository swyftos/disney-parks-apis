package com.disney.wdpro.dlr.di;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractor;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i8 implements tk0.e<GetMyPlansTtlInteractor> {
    private final h8 module;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;

    private i8(h8 h8Var, tk0.j<MyPlansRepository> jVar) {
        this.module = h8Var;
        this.myPlansRepositoryProvider = jVar;
    }

    public static i8 a(h8 h8Var, tk0.j<MyPlansRepository> jVar) {
        return new i8(h8Var, jVar);
    }

    public static GetMyPlansTtlInteractor c(h8 h8Var, MyPlansRepository myPlansRepository) {
        return (GetMyPlansTtlInteractor) tk0.i.e(h8Var.a(myPlansRepository));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GetMyPlansTtlInteractor get() {
        return c(this.module, (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
