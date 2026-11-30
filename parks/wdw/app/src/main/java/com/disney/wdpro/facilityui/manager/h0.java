package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements jm0.e<g0> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<oo.d> charactersRepositoryProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.l> facilityCategoryRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<ko.h> facilitySearchApiClientProvider;
    private final jm0.j<m> facilityTypeContainerProvider;
    private final jm0.j<gp.y> finderItemSorterProvider;
    private final jm0.j<oo.x> glueTextRepositoryProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationManagerMonitorProvider;
    private final jm0.j<oo.a0> mealPeriodRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<List<gp.b0>> propertiesProvider;
    private final jm0.j<oo.e0> schedulesRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;
    private final jm0.j<oo.n> waitTimesApiClientProvider;

    private h0(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<oo.m> jVar3, jm0.j<oo.e0> jVar4, jm0.j<oo.d> jVar5, jm0.j<oo.a0> jVar6, jm0.j<oo.n> jVar7, jm0.j<ko.h> jVar8, jm0.j<List<gp.b0>> jVar9, jm0.j<m> jVar10, jm0.j<gp.y> jVar11, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar12, jm0.j<Vendomatic> jVar13, jm0.j<com.disney.wdpro.commons.monitor.l> jVar14, jm0.j<oo.l> jVar15, jm0.j<com.disney.wdpro.commons.n> jVar16, jm0.j<AuthenticationManager> jVar17, jm0.j<oo.x> jVar18, jm0.j<LiveConfigurations> jVar19) {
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

    public static h0 a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<oo.m> jVar3, jm0.j<oo.e0> jVar4, jm0.j<oo.d> jVar5, jm0.j<oo.a0> jVar6, jm0.j<oo.n> jVar7, jm0.j<ko.h> jVar8, jm0.j<List<gp.b0>> jVar9, jm0.j<m> jVar10, jm0.j<gp.y> jVar11, jm0.j<com.disney.wdpro.facilityui.fragments.y0> jVar12, jm0.j<Vendomatic> jVar13, jm0.j<com.disney.wdpro.commons.monitor.l> jVar14, jm0.j<oo.l> jVar15, jm0.j<com.disney.wdpro.commons.n> jVar16, jm0.j<AuthenticationManager> jVar17, jm0.j<oo.x> jVar18, jm0.j<LiveConfigurations> jVar19) {
        return new h0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static g0 c(Context context, com.disney.wdpro.commons.x xVar, oo.m mVar, oo.e0 e0Var, oo.d dVar, oo.a0 a0Var, oo.n nVar, ko.h hVar, List<gp.b0> list, m mVar2, gp.y yVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, Vendomatic vendomatic, com.disney.wdpro.commons.monitor.l lVar, oo.l lVar2, com.disney.wdpro.commons.n nVar2, AuthenticationManager authenticationManager, oo.x xVar2, LiveConfigurations liveConfigurations) {
        return new g0(context, xVar, mVar, e0Var, dVar, a0Var, nVar, hVar, list, mVar2, yVar, y0Var, vendomatic, lVar, lVar2, nVar2, authenticationManager, xVar2, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (oo.m) this.facilityRepositoryProvider.get(), (oo.e0) this.schedulesRepositoryProvider.get(), (oo.d) this.charactersRepositoryProvider.get(), (oo.a0) this.mealPeriodRepositoryProvider.get(), (oo.n) this.waitTimesApiClientProvider.get(), (ko.h) this.facilitySearchApiClientProvider.get(), (List) this.propertiesProvider.get(), (m) this.facilityTypeContainerProvider.get(), (gp.y) this.finderItemSorterProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationManagerMonitorProvider.get(), (oo.l) this.facilityCategoryRepositoryProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (oo.x) this.glueTextRepositoryProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
