package com.disney.wdpro.facilityui.datasources;

import android.content.Context;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<x> {
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.mappers.c> characterMapperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.a> charactersFetcherProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.d> facilityFetcherProvider;
    private final jm0.j<t> facilityFlowProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.h> finderCategoryFetcherProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.j> finderFiltersFetcherProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.mappers.f> finderListItemMapperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> finderMapPinMapperProvider;
    private final jm0.j<l0> mainDispatcherProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> schedulesFetcherProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.m> travelTimeProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> waitTimesFetcherProvider;
    private final jm0.j<String> waitTimesSortOrderRegexProvider;

    private y(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.h> jVar2, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.j> jVar3, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.d> jVar4, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.a> jVar5, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> jVar6, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> jVar7, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.f> jVar8, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> jVar9, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.c> jVar10, jm0.j<String> jVar11, jm0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar12, jm0.j<l0> jVar13, jm0.j<l0> jVar14, jm0.j<t> jVar15) {
        this.contextProvider = jVar;
        this.finderCategoryFetcherProvider = jVar2;
        this.finderFiltersFetcherProvider = jVar3;
        this.facilityFetcherProvider = jVar4;
        this.charactersFetcherProvider = jVar5;
        this.waitTimesFetcherProvider = jVar6;
        this.schedulesFetcherProvider = jVar7;
        this.finderListItemMapperProvider = jVar8;
        this.finderMapPinMapperProvider = jVar9;
        this.characterMapperProvider = jVar10;
        this.waitTimesSortOrderRegexProvider = jVar11;
        this.travelTimeProvider = jVar12;
        this.backgroundDispatcherProvider = jVar13;
        this.mainDispatcherProvider = jVar14;
        this.facilityFlowProvider = jVar15;
    }

    public static y a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.h> jVar2, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.j> jVar3, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.d> jVar4, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.a> jVar5, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> jVar6, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> jVar7, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.f> jVar8, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> jVar9, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.c> jVar10, jm0.j<String> jVar11, jm0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar12, jm0.j<l0> jVar13, jm0.j<l0> jVar14, jm0.j<t> jVar15) {
        return new y(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static x c(Context context, com.disney.wdpro.facilityui.datasources.fetchers.h hVar, com.disney.wdpro.facilityui.datasources.fetchers.j jVar, com.disney.wdpro.facilityui.datasources.fetchers.d dVar, com.disney.wdpro.facilityui.datasources.fetchers.a aVar, com.disney.wdpro.facilityui.datasources.fetchers.n nVar, com.disney.wdpro.facilityui.datasources.fetchers.l lVar, com.disney.wdpro.facilityui.datasources.mappers.f fVar, com.disney.wdpro.facilityui.datasources.mappers.i iVar, com.disney.wdpro.facilityui.datasources.mappers.c cVar, String str, com.disney.wdpro.facilityui.maps.provider.m mVar, l0 l0Var, l0 l0Var2, t tVar) {
        return new x(context, hVar, jVar, dVar, aVar, nVar, lVar, fVar, iVar, cVar, str, mVar, l0Var, l0Var2, tVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.h) this.finderCategoryFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.j) this.finderFiltersFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.d) this.facilityFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.a) this.charactersFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.n) this.waitTimesFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.l) this.schedulesFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.mappers.f) this.finderListItemMapperProvider.get(), (com.disney.wdpro.facilityui.datasources.mappers.i) this.finderMapPinMapperProvider.get(), (com.disney.wdpro.facilityui.datasources.mappers.c) this.characterMapperProvider.get(), (String) this.waitTimesSortOrderRegexProvider.get(), (com.disney.wdpro.facilityui.maps.provider.m) this.travelTimeProvider.get(), (l0) this.backgroundDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get(), (t) this.facilityFlowProvider.get());
    }
}
