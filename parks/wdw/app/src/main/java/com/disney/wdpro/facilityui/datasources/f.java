package com.disney.wdpro.facilityui.datasources;

import android.content.Context;
import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.mappers.c> characterMapperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.k> extendedCategoriesRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityUIManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.mappers.f> finderListItemMapperProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> finderMapPinItemMapperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<l0> mainDispatcherProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> schedulesFetcherProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.m> travelTimeProvider;
    private final jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> waitTimesFetcherProvider;
    private final jm0.j<String> waitTimesSortOrderRegexProvider;

    private f(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> jVar2, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> jVar3, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.f> jVar4, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> jVar5, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.c> jVar6, jm0.j<String> jVar7, jm0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar8, jm0.j<oo.k> jVar9, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar10, jm0.j<Bus> jVar11, jm0.j<com.disney.wdpro.commons.utils.l> jVar12, jm0.j<com.disney.wdpro.commons.utils.a> jVar13, jm0.j<l0> jVar14, jm0.j<l0> jVar15) {
        this.contextProvider = jVar;
        this.waitTimesFetcherProvider = jVar2;
        this.schedulesFetcherProvider = jVar3;
        this.finderListItemMapperProvider = jVar4;
        this.finderMapPinItemMapperProvider = jVar5;
        this.characterMapperProvider = jVar6;
        this.waitTimesSortOrderRegexProvider = jVar7;
        this.travelTimeProvider = jVar8;
        this.extendedCategoriesRepositoryProvider = jVar9;
        this.facilityUIManagerProvider = jVar10;
        this.busProvider = jVar11;
        this.glueTextUtilProvider = jVar12;
        this.appVersionUtilsProvider = jVar13;
        this.backgroundDispatcherProvider = jVar14;
        this.mainDispatcherProvider = jVar15;
    }

    public static f a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.n> jVar2, jm0.j<com.disney.wdpro.facilityui.datasources.fetchers.l> jVar3, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.f> jVar4, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.i> jVar5, jm0.j<com.disney.wdpro.facilityui.datasources.mappers.c> jVar6, jm0.j<String> jVar7, jm0.j<com.disney.wdpro.facilityui.maps.provider.m> jVar8, jm0.j<oo.k> jVar9, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar10, jm0.j<Bus> jVar11, jm0.j<com.disney.wdpro.commons.utils.l> jVar12, jm0.j<com.disney.wdpro.commons.utils.a> jVar13, jm0.j<l0> jVar14, jm0.j<l0> jVar15) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static e c(Context context, com.disney.wdpro.facilityui.datasources.fetchers.n nVar, com.disney.wdpro.facilityui.datasources.fetchers.l lVar, com.disney.wdpro.facilityui.datasources.mappers.f fVar, com.disney.wdpro.facilityui.datasources.mappers.i iVar, com.disney.wdpro.facilityui.datasources.mappers.c cVar, String str, com.disney.wdpro.facilityui.maps.provider.m mVar, oo.k kVar, com.disney.wdpro.facilityui.manager.p pVar, Bus bus, com.disney.wdpro.commons.utils.l lVar2, com.disney.wdpro.commons.utils.a aVar, l0 l0Var, l0 l0Var2) {
        return new e(context, nVar, lVar, fVar, iVar, cVar, str, mVar, kVar, pVar, bus, lVar2, aVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.n) this.waitTimesFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.fetchers.l) this.schedulesFetcherProvider.get(), (com.disney.wdpro.facilityui.datasources.mappers.f) this.finderListItemMapperProvider.get(), (com.disney.wdpro.facilityui.datasources.mappers.i) this.finderMapPinItemMapperProvider.get(), (com.disney.wdpro.facilityui.datasources.mappers.c) this.characterMapperProvider.get(), (String) this.waitTimesSortOrderRegexProvider.get(), (com.disney.wdpro.facilityui.maps.provider.m) this.travelTimeProvider.get(), (oo.k) this.extendedCategoriesRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.p) this.facilityUIManagerProvider.get(), (Bus) this.busProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (l0) this.backgroundDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
