package com.disney.wdpro.commerce.admissionsoverview.ui.fragments;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class AdmissionOverviewBaseFragment_MembersInjector implements b<AdmissionOverviewBaseFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<AdmissionOverviewConfiguration> specialEventCommerceConfigurationProvider;

    private AdmissionOverviewBaseFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<AdmissionOverviewConfiguration> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.specialEventCommerceConfigurationProvider = jVar9;
    }

    public static b<AdmissionOverviewBaseFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<AdmissionOverviewConfiguration> jVar9) {
        return new AdmissionOverviewBaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectSpecialEventCommerceConfiguration(AdmissionOverviewBaseFragment admissionOverviewBaseFragment, AdmissionOverviewConfiguration admissionOverviewConfiguration) {
        admissionOverviewBaseFragment.specialEventCommerceConfiguration = admissionOverviewConfiguration;
    }

    public void injectMembers(AdmissionOverviewBaseFragment admissionOverviewBaseFragment) {
        g.d(admissionOverviewBaseFragment, (StickyEventBus) this.busProvider.get());
        g.a(admissionOverviewBaseFragment, (k) this.analyticsHelperProvider.get());
        g.c(admissionOverviewBaseFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(admissionOverviewBaseFragment, (o) this.crashHelperProvider.get());
        g.f(admissionOverviewBaseFragment, (c.b) this.navigationListenerProvider.get());
        g.g(admissionOverviewBaseFragment, (Optional) this.screenReporterProvider.get());
        g.h(admissionOverviewBaseFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(admissionOverviewBaseFragment, (f) this.androidInjectorProvider.get());
        injectSpecialEventCommerceConfiguration(admissionOverviewBaseFragment, (AdmissionOverviewConfiguration) this.specialEventCommerceConfigurationProvider.get());
    }
}
