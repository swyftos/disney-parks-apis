package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.adapter.ParkPassDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class sb implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<ParkPassDelegateAdapter> delegateAdapterProvider;
    private final gb module;
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final jm0.j<com.disney.wdpro.support.recyclerview.d> recyclerViewAnalyticsModelProvider;

    private sb(gb gbVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<MyPlansRepository> jVar2, jm0.j<Context> jVar3, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar4, jm0.j<ParkPassDelegateAdapter> jVar5) {
        this.module = gbVar;
        this.appVersionUtilsProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
        this.contextProvider = jVar3;
        this.recyclerViewAnalyticsModelProvider = jVar4;
        this.delegateAdapterProvider = jVar5;
    }

    public static sb a(gb gbVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<MyPlansRepository> jVar2, jm0.j<Context> jVar3, jm0.j<com.disney.wdpro.support.recyclerview.d> jVar4, jm0.j<ParkPassDelegateAdapter> jVar5) {
        return new sb(gbVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, com.disney.wdpro.commons.utils.a aVar, MyPlansRepository myPlansRepository, Context context, com.disney.wdpro.support.recyclerview.d dVar, ParkPassDelegateAdapter parkPassDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.H(aVar, myPlansRepository, context, dVar, parkPassDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.support.recyclerview.d) this.recyclerViewAnalyticsModelProvider.get(), (ParkPassDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
