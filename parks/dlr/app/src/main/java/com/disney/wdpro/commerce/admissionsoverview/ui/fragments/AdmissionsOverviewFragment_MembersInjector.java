package com.disney.wdpro.commerce.admissionsoverview.ui.fragments;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.mvp.presenters.AdmissionsOverviewPresenter;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager;
import com.disney.wdpro.commons.g;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewFragment_MembersInjector implements b<AdmissionsOverviewFragment> {
    private final j<AdmissionsOverviewPresenter> admissionsOverviewPresenterProvider;
    private final j<AdmissionsOverviewResourceManager> admissionsOverviewResourceManagerProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<AdmissionOverviewConfiguration> specialEventCommerceConfigurationProvider;

    private AdmissionsOverviewFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<AdmissionOverviewConfiguration> jVar9, j<AdmissionsOverviewPresenter> jVar10, j<AdmissionsOverviewResourceManager> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.specialEventCommerceConfigurationProvider = jVar9;
        this.admissionsOverviewPresenterProvider = jVar10;
        this.admissionsOverviewResourceManagerProvider = jVar11;
    }

    public static b<AdmissionsOverviewFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<AdmissionOverviewConfiguration> jVar9, j<AdmissionsOverviewPresenter> jVar10, j<AdmissionsOverviewResourceManager> jVar11) {
        return new AdmissionsOverviewFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAdmissionsOverviewPresenter(AdmissionsOverviewFragment admissionsOverviewFragment, AdmissionsOverviewPresenter admissionsOverviewPresenter) {
        admissionsOverviewFragment.admissionsOverviewPresenter = admissionsOverviewPresenter;
    }

    public static void injectAdmissionsOverviewResourceManager(AdmissionsOverviewFragment admissionsOverviewFragment, AdmissionsOverviewResourceManager admissionsOverviewResourceManager) {
        admissionsOverviewFragment.admissionsOverviewResourceManager = admissionsOverviewResourceManager;
    }

    public void injectMembers(AdmissionsOverviewFragment admissionsOverviewFragment) {
        g.d(admissionsOverviewFragment, (StickyEventBus) this.busProvider.get());
        g.a(admissionsOverviewFragment, (k) this.analyticsHelperProvider.get());
        g.c(admissionsOverviewFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(admissionsOverviewFragment, (o) this.crashHelperProvider.get());
        g.f(admissionsOverviewFragment, (c.b) this.navigationListenerProvider.get());
        g.g(admissionsOverviewFragment, (Optional) this.screenReporterProvider.get());
        g.h(admissionsOverviewFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(admissionsOverviewFragment, (f) this.androidInjectorProvider.get());
        AdmissionOverviewBaseFragment_MembersInjector.injectSpecialEventCommerceConfiguration(admissionsOverviewFragment, (AdmissionOverviewConfiguration) this.specialEventCommerceConfigurationProvider.get());
        injectAdmissionsOverviewPresenter(admissionsOverviewFragment, (AdmissionsOverviewPresenter) this.admissionsOverviewPresenterProvider.get());
        injectAdmissionsOverviewResourceManager(admissionsOverviewFragment, (AdmissionsOverviewResourceManager) this.admissionsOverviewResourceManagerProvider.get());
    }
}
