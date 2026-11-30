package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f0 implements tk0.e<e0> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<yn.c> charactersRepositoryProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.k> facilityCategoryRepositoryProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<un.h> facilitySearchApiClientProvider;
    private final tk0.j<k> facilityTypeContainerProvider;
    private final tk0.j<ro.y> finderItemSorterProvider;
    private final tk0.j<yn.w> glueTextRepositoryProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationManagerMonitorProvider;
    private final tk0.j<yn.z> mealPeriodRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<List<ro.a0>> propertiesProvider;
    private final tk0.j<yn.c0> schedulesRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<Vendomatic> vendomaticProvider;
    private final tk0.j<yn.m> waitTimesApiClientProvider;

    private f0(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<yn.l> jVar3, tk0.j<yn.c0> jVar4, tk0.j<yn.c> jVar5, tk0.j<yn.z> jVar6, tk0.j<yn.m> jVar7, tk0.j<un.h> jVar8, tk0.j<List<ro.a0>> jVar9, tk0.j<k> jVar10, tk0.j<ro.y> jVar11, tk0.j<y0> jVar12, tk0.j<Vendomatic> jVar13, tk0.j<com.disney.wdpro.commons.monitor.l> jVar14, tk0.j<yn.k> jVar15, tk0.j<com.disney.wdpro.commons.n> jVar16, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar17, tk0.j<yn.w> jVar18, tk0.j<LiveConfigurations> jVar19) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.schedulesRepositoryProvider = jVar4;
        this.charactersRepositoryProvider = jVar5;
        this.mealPeriodRepositoryProvider = jVar6;
        this.waitTimesApiClientProvider = jVar7;
        this.facilitySearchApiClientProvider = jVar8;
        this.propertiesProvider = jVar9;
        this.facilityTypeContainerProvider = jVar10;
        this.finderItemSorterProvider = jVar11;
        this.facilityConfigProvider = jVar12;
        this.vendomaticProvider = jVar13;
        this.locationManagerMonitorProvider = jVar14;
        this.facilityCategoryRepositoryProvider = jVar15;
        this.parkAppConfigurationProvider = jVar16;
        this.authenticationManagerProvider = jVar17;
        this.glueTextRepositoryProvider = jVar18;
        this.liveConfigurationsProvider = jVar19;
    }

    public static f0 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<yn.l> jVar3, tk0.j<yn.c0> jVar4, tk0.j<yn.c> jVar5, tk0.j<yn.z> jVar6, tk0.j<yn.m> jVar7, tk0.j<un.h> jVar8, tk0.j<List<ro.a0>> jVar9, tk0.j<k> jVar10, tk0.j<ro.y> jVar11, tk0.j<y0> jVar12, tk0.j<Vendomatic> jVar13, tk0.j<com.disney.wdpro.commons.monitor.l> jVar14, tk0.j<yn.k> jVar15, tk0.j<com.disney.wdpro.commons.n> jVar16, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar17, tk0.j<yn.w> jVar18, tk0.j<LiveConfigurations> jVar19) {
        return new f0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static e0 c(Context context, com.disney.wdpro.commons.x xVar, yn.l lVar, yn.c0 c0Var, yn.c cVar, yn.z zVar, yn.m mVar, un.h hVar, List<ro.a0> list, k kVar, ro.y yVar, y0 y0Var, Vendomatic vendomatic, com.disney.wdpro.commons.monitor.l lVar2, yn.k kVar2, com.disney.wdpro.commons.n nVar, com.disney.wdpro.httpclient.authentication.f fVar, yn.w wVar, LiveConfigurations liveConfigurations) {
        return new e0(context, xVar, lVar, c0Var, cVar, zVar, mVar, hVar, list, kVar, yVar, y0Var, vendomatic, lVar2, kVar2, nVar, fVar, wVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (yn.c0) this.schedulesRepositoryProvider.get(), (yn.c) this.charactersRepositoryProvider.get(), (yn.z) this.mealPeriodRepositoryProvider.get(), (yn.m) this.waitTimesApiClientProvider.get(), (un.h) this.facilitySearchApiClientProvider.get(), (List) this.propertiesProvider.get(), (k) this.facilityTypeContainerProvider.get(), (ro.y) this.finderItemSorterProvider.get(), (y0) this.facilityConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationManagerMonitorProvider.get(), (yn.k) this.facilityCategoryRepositoryProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (yn.w) this.glueTextRepositoryProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
