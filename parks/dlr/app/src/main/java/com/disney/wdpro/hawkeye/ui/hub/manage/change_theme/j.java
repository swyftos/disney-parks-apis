package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<HawkeyeChangeThemeAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> getMagicBandPlusHubWithVidProvider;
    private final tk0.j<ts.a> getMbpAssetsProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> getMbpPhysicalDeviceUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h> saveThemeUseCaseProvider;
    private final tk0.j<tq.b<mr.b>> screenContentRepositoryProvider;
    private final tk0.j<tq.b<List<nr.b>>> themeCategoriesContentRepositoryProvider;
    private final tk0.j<k> viewTypeFactoryProvider;

    private j(tk0.j<tq.b<mr.b>> jVar, tk0.j<tq.b<List<nr.b>>> jVar2, tk0.j<k> jVar3, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar5, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, tk0.j<o> jVar7, tk0.j<HawkeyeChangeThemeAnalyticsHelper> jVar8, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar9, tk0.j<ts.a> jVar10) {
        this.screenContentRepositoryProvider = jVar;
        this.themeCategoriesContentRepositoryProvider = jVar2;
        this.viewTypeFactoryProvider = jVar3;
        this.saveThemeUseCaseProvider = jVar4;
        this.getMbpPhysicalDeviceUseCaseProvider = jVar5;
        this.headlessApiProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.analyticsHelperProvider = jVar8;
        this.getMagicBandPlusHubWithVidProvider = jVar9;
        this.getMbpAssetsProvider = jVar10;
    }

    public static j a(tk0.j<tq.b<mr.b>> jVar, tk0.j<tq.b<List<nr.b>>> jVar2, tk0.j<k> jVar3, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar5, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, tk0.j<o> jVar7, tk0.j<HawkeyeChangeThemeAnalyticsHelper> jVar8, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar9, tk0.j<ts.a> jVar10) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static i c(tq.b<mr.b> bVar, tq.b<List<nr.b>> bVar2, k kVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h hVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar, com.disney.wdpro.hawkeye.headless.api.c cVar, o oVar, HawkeyeChangeThemeAnalyticsHelper hawkeyeChangeThemeAnalyticsHelper, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, ts.a aVar2) {
        return new i(bVar, bVar2, kVar, hVar, fVar, cVar, oVar, hawkeyeChangeThemeAnalyticsHelper, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((tq.b) this.screenContentRepositoryProvider.get(), (tq.b) this.themeCategoriesContentRepositoryProvider.get(), (k) this.viewTypeFactoryProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h) this.saveThemeUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f) this.getMbpPhysicalDeviceUseCaseProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (o) this.crashHelperProvider.get(), (HawkeyeChangeThemeAnalyticsHelper) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.getMagicBandPlusHubWithVidProvider.get(), (ts.a) this.getMbpAssetsProvider.get());
    }
}
