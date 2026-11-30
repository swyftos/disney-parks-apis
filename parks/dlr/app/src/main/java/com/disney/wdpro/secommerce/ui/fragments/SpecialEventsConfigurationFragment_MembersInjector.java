package com.disney.wdpro.secommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.presenters.SpecialEventsConfigurationPresenter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsConfigurationFragment_MembersInjector implements sk0.b<SpecialEventsConfigurationFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider2;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<SpecialEventCommerceConfiguration> configurationProvider;
    private final j<SpecialEventCommerceConfiguration> configurationProvider2;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<SpecialEventsConfigurationPresenter> presenterProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private SpecialEventsConfigurationFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<SpecialEventsConfigurationPresenter> jVar14, j<UniversalCheckoutDataManager> jVar15, j<SpecialEventCommerceConfiguration> jVar16, j<CBCommerceSpecialEventsManager> jVar17) {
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
        this.presenterProvider = jVar14;
        this.universalCheckoutDataManagerProvider = jVar15;
        this.configurationProvider2 = jVar16;
        this.cbCommerceSpecialEventsManagerProvider2 = jVar17;
    }

    public static sk0.b<SpecialEventsConfigurationFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<SpecialEventsConfigurationPresenter> jVar14, j<UniversalCheckoutDataManager> jVar15, j<SpecialEventCommerceConfiguration> jVar16, j<CBCommerceSpecialEventsManager> jVar17) {
        return new SpecialEventsConfigurationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectCbCommerceSpecialEventsManager(SpecialEventsConfigurationFragment specialEventsConfigurationFragment, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        specialEventsConfigurationFragment.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    public static void injectConfiguration(SpecialEventsConfigurationFragment specialEventsConfigurationFragment, SpecialEventCommerceConfiguration specialEventCommerceConfiguration) {
        specialEventsConfigurationFragment.configuration = specialEventCommerceConfiguration;
    }

    public static void injectPresenter(SpecialEventsConfigurationFragment specialEventsConfigurationFragment, SpecialEventsConfigurationPresenter specialEventsConfigurationPresenter) {
        specialEventsConfigurationFragment.presenter = specialEventsConfigurationPresenter;
    }

    public static void injectUniversalCheckoutDataManager(SpecialEventsConfigurationFragment specialEventsConfigurationFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        specialEventsConfigurationFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(SpecialEventsConfigurationFragment specialEventsConfigurationFragment) {
        g.d(specialEventsConfigurationFragment, (StickyEventBus) this.busProvider.get());
        g.a(specialEventsConfigurationFragment, (k) this.analyticsHelperProvider.get());
        g.c(specialEventsConfigurationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(specialEventsConfigurationFragment, (o) this.crashHelperProvider.get());
        g.f(specialEventsConfigurationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(specialEventsConfigurationFragment, (Optional) this.screenReporterProvider.get());
        g.h(specialEventsConfigurationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(specialEventsConfigurationFragment, (f) this.androidInjectorProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectConfiguration(specialEventsConfigurationFragment, (SpecialEventCommerceConfiguration) this.configurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectRemoteConfiguration(specialEventsConfigurationFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectAppVersionUtils(specialEventsConfigurationFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCommonsEnvironment(specialEventsConfigurationFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCbCommerceSpecialEventsManager(specialEventsConfigurationFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
        injectPresenter(specialEventsConfigurationFragment, (SpecialEventsConfigurationPresenter) this.presenterProvider.get());
        injectUniversalCheckoutDataManager(specialEventsConfigurationFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectConfiguration(specialEventsConfigurationFragment, (SpecialEventCommerceConfiguration) this.configurationProvider2.get());
        injectCbCommerceSpecialEventsManager(specialEventsConfigurationFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider2.get());
    }
}
