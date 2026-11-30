package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class MembershipsAndPassesFragment_MembersInjector implements sk0.b<MembershipsAndPassesFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfilePluginProvider> profilePluginProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;

    private MembershipsAndPassesFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<x> jVar9, j<ProfilePluginProvider> jVar10, j<ProfileConfiguration> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.timeProvider = jVar9;
        this.profilePluginProvider = jVar10;
        this.profileConfigurationProvider = jVar11;
    }

    public static sk0.b<MembershipsAndPassesFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<x> jVar9, j<ProfilePluginProvider> jVar10, j<ProfileConfiguration> jVar11) {
        return new MembershipsAndPassesFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectProfileConfiguration(MembershipsAndPassesFragment membershipsAndPassesFragment, ProfileConfiguration profileConfiguration) {
        membershipsAndPassesFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectProfilePluginProvider(MembershipsAndPassesFragment membershipsAndPassesFragment, ProfilePluginProvider profilePluginProvider) {
        membershipsAndPassesFragment.profilePluginProvider = profilePluginProvider;
    }

    public static void injectTime(MembershipsAndPassesFragment membershipsAndPassesFragment, x xVar) {
        membershipsAndPassesFragment.time = xVar;
    }

    public void injectMembers(MembershipsAndPassesFragment membershipsAndPassesFragment) {
        g.d(membershipsAndPassesFragment, (StickyEventBus) this.busProvider.get());
        g.a(membershipsAndPassesFragment, (k) this.analyticsHelperProvider.get());
        g.c(membershipsAndPassesFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(membershipsAndPassesFragment, (o) this.crashHelperProvider.get());
        g.f(membershipsAndPassesFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(membershipsAndPassesFragment, (Optional) this.screenReporterProvider.get());
        g.h(membershipsAndPassesFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(membershipsAndPassesFragment, (f) this.androidInjectorProvider.get());
        injectTime(membershipsAndPassesFragment, (x) this.timeProvider.get());
        injectProfilePluginProvider(membershipsAndPassesFragment, (ProfilePluginProvider) this.profilePluginProvider.get());
        injectProfileConfiguration(membershipsAndPassesFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
