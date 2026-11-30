package com.disney.wdpro.secommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.presenters.ImportantDetailsPresenter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class ImportantDetailsFragment_MembersInjector implements sk0.b<ImportantDetailsFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider2;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<SpecialEventCommerceConfiguration> configurationProvider;
    private final j<o> crashHelperProvider;
    private final j<ImportantDetailsPresenter> importantDetailsPresenterProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private ImportantDetailsFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<ImportantDetailsPresenter> jVar14, j<CBCommerceSpecialEventsManager> jVar15) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.configurationProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.commonsEnvironmentProvider = jVar12;
        this.cbCommerceSpecialEventsManagerProvider = jVar13;
        this.importantDetailsPresenterProvider = jVar14;
        this.cbCommerceSpecialEventsManagerProvider2 = jVar15;
    }

    public static sk0.b<ImportantDetailsFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<ImportantDetailsPresenter> jVar14, j<CBCommerceSpecialEventsManager> jVar15) {
        return new ImportantDetailsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectCbCommerceSpecialEventsManager(ImportantDetailsFragment importantDetailsFragment, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        importantDetailsFragment.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    public static void injectImportantDetailsPresenter(ImportantDetailsFragment importantDetailsFragment, ImportantDetailsPresenter importantDetailsPresenter) {
        importantDetailsFragment.importantDetailsPresenter = importantDetailsPresenter;
    }

    public void injectMembers(ImportantDetailsFragment importantDetailsFragment) {
        g.d(importantDetailsFragment, (StickyEventBus) this.busProvider.get());
        g.a(importantDetailsFragment, (k) this.analyticsHelperProvider.get());
        g.c(importantDetailsFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(importantDetailsFragment, (o) this.crashHelperProvider.get());
        g.f(importantDetailsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(importantDetailsFragment, (Optional) this.screenReporterProvider.get());
        g.h(importantDetailsFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(importantDetailsFragment, (f) this.androidInjectorProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectConfiguration(importantDetailsFragment, (SpecialEventCommerceConfiguration) this.configurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectRemoteConfiguration(importantDetailsFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectAppVersionUtils(importantDetailsFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCommonsEnvironment(importantDetailsFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCbCommerceSpecialEventsManager(importantDetailsFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
        injectImportantDetailsPresenter(importantDetailsFragment, (ImportantDetailsPresenter) this.importantDetailsPresenterProvider.get());
        injectCbCommerceSpecialEventsManager(importantDetailsFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider2.get());
    }
}
