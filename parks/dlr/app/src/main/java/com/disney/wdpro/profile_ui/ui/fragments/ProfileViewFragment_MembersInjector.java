package com.disney.wdpro.profile_ui.ui.fragments;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import kotlinx.coroutines.l0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileViewFragment_MembersInjector implements sk0.b<ProfileViewFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelProviderFactoryProvider;

    private ProfileViewFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<ProfileConfiguration> jVar9, j<l0> jVar10, j<u1.c> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.profileConfigurationProvider = jVar9;
        this.coroutineDispatcherProvider = jVar10;
        this.viewModelProviderFactoryProvider = jVar11;
    }

    public static sk0.b<ProfileViewFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<ProfileConfiguration> jVar9, j<l0> jVar10, j<u1.c> jVar11) {
        return new ProfileViewFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectCoroutineDispatcher(ProfileViewFragment profileViewFragment, l0 l0Var) {
        profileViewFragment.coroutineDispatcher = l0Var;
    }

    public static void injectProfileConfiguration(ProfileViewFragment profileViewFragment, ProfileConfiguration profileConfiguration) {
        profileViewFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectViewModelProviderFactory(ProfileViewFragment profileViewFragment, u1.c cVar) {
        profileViewFragment.viewModelProviderFactory = cVar;
    }

    public void injectMembers(ProfileViewFragment profileViewFragment) {
        g.d(profileViewFragment, (StickyEventBus) this.busProvider.get());
        g.a(profileViewFragment, (k) this.analyticsHelperProvider.get());
        g.c(profileViewFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(profileViewFragment, (o) this.crashHelperProvider.get());
        g.f(profileViewFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(profileViewFragment, (Optional) this.screenReporterProvider.get());
        g.h(profileViewFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(profileViewFragment, (f) this.androidInjectorProvider.get());
        injectProfileConfiguration(profileViewFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectCoroutineDispatcher(profileViewFragment, (l0) this.coroutineDispatcherProvider.get());
        injectViewModelProviderFactory(profileViewFragment, (u1.c) this.viewModelProviderFactoryProvider.get());
    }
}
