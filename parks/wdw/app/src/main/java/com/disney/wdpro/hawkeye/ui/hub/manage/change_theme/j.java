package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<HawkeyeChangeThemeAnalyticsHelper> analyticsHelperProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> getMagicBandPlusHubWithVidProvider;
    private final jm0.j<gt.a> getMbpAssetsProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> getMbpPhysicalDeviceUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h> saveThemeUseCaseProvider;
    private final jm0.j<hr.b<as.b>> screenContentRepositoryProvider;
    private final jm0.j<hr.b<List<bs.b>>> themeCategoriesContentRepositoryProvider;
    private final jm0.j<k> viewTypeFactoryProvider;

    private j(jm0.j<hr.b<as.b>> jVar, jm0.j<hr.b<List<bs.b>>> jVar2, jm0.j<k> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar5, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, jm0.j<o> jVar7, jm0.j<HawkeyeChangeThemeAnalyticsHelper> jVar8, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar9, jm0.j<gt.a> jVar10) {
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

    public static j a(jm0.j<hr.b<as.b>> jVar, jm0.j<hr.b<List<bs.b>>> jVar2, jm0.j<k> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar5, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, jm0.j<o> jVar7, jm0.j<HawkeyeChangeThemeAnalyticsHelper> jVar8, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar9, jm0.j<gt.a> jVar10) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static i c(hr.b<as.b> bVar, hr.b<List<bs.b>> bVar2, k kVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h hVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar, com.disney.wdpro.hawkeye.headless.api.c cVar, o oVar, HawkeyeChangeThemeAnalyticsHelper hawkeyeChangeThemeAnalyticsHelper, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, gt.a aVar2) {
        return new i(bVar, bVar2, kVar, hVar, fVar, cVar, oVar, hawkeyeChangeThemeAnalyticsHelper, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((hr.b) this.screenContentRepositoryProvider.get(), (hr.b) this.themeCategoriesContentRepositoryProvider.get(), (k) this.viewTypeFactoryProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h) this.saveThemeUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f) this.getMbpPhysicalDeviceUseCaseProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (o) this.crashHelperProvider.get(), (HawkeyeChangeThemeAnalyticsHelper) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.getMagicBandPlusHubWithVidProvider.get(), (gt.a) this.getMbpAssetsProvider.get());
    }
}
