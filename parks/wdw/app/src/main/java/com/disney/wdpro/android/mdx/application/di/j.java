package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractor;

/* JADX INFO: loaded from: classes32.dex */
public final class j implements jm0.e<GetMyPlansTtlInteractor> {
    private final d module;
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;

    private j(d dVar, jm0.j<MyPlansRepository> jVar) {
        this.module = dVar;
        this.myPlansRepositoryProvider = jVar;
    }

    public static j a(d dVar, jm0.j<MyPlansRepository> jVar) {
        return new j(dVar, jVar);
    }

    public static GetMyPlansTtlInteractor c(d dVar, MyPlansRepository myPlansRepository) {
        return (GetMyPlansTtlInteractor) jm0.i.e(dVar.f(myPlansRepository));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GetMyPlansTtlInteractor get() {
        return c(this.module, (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
