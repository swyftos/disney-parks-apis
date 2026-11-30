package com.disney.wdpro.secommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.presenters.LearnMorePresenter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class LearnMoreFragment_MembersInjector implements sk0.b<LearnMoreFragment> {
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
    private final j<LearnMorePresenter> learnMorePresenterProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private LearnMoreFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<LearnMorePresenter> jVar14, j<CBCommerceSpecialEventsManager> jVar15) {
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
        this.learnMorePresenterProvider = jVar14;
        this.cbCommerceSpecialEventsManagerProvider2 = jVar15;
    }

    public static sk0.b<LearnMoreFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<SpecialEventCommerceConfiguration> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<com.disney.wdpro.commons.j> jVar12, j<CBCommerceSpecialEventsManager> jVar13, j<LearnMorePresenter> jVar14, j<CBCommerceSpecialEventsManager> jVar15) {
        return new LearnMoreFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectCbCommerceSpecialEventsManager(LearnMoreFragment learnMoreFragment, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        learnMoreFragment.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    public static void injectLearnMorePresenter(LearnMoreFragment learnMoreFragment, LearnMorePresenter learnMorePresenter) {
        learnMoreFragment.learnMorePresenter = learnMorePresenter;
    }

    public void injectMembers(LearnMoreFragment learnMoreFragment) {
        g.d(learnMoreFragment, (StickyEventBus) this.busProvider.get());
        g.a(learnMoreFragment, (k) this.analyticsHelperProvider.get());
        g.c(learnMoreFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(learnMoreFragment, (o) this.crashHelperProvider.get());
        g.f(learnMoreFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(learnMoreFragment, (Optional) this.screenReporterProvider.get());
        g.h(learnMoreFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(learnMoreFragment, (f) this.androidInjectorProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectConfiguration(learnMoreFragment, (SpecialEventCommerceConfiguration) this.configurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectRemoteConfiguration(learnMoreFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectAppVersionUtils(learnMoreFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCommonsEnvironment(learnMoreFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        SpecialEventCommerceBaseFragment_MembersInjector.injectCbCommerceSpecialEventsManager(learnMoreFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
        injectLearnMorePresenter(learnMoreFragment, (LearnMorePresenter) this.learnMorePresenterProvider.get());
        injectCbCommerceSpecialEventsManager(learnMoreFragment, (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider2.get());
    }
}
