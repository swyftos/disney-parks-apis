package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class BaseAvatarSelectorFragment_MembersInjector implements sk0.b<BaseAvatarSelectorFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<AvatarSorter> avatarSorterProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private BaseAvatarSelectorFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<AvatarSorter> jVar9, j<v> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.avatarSorterProvider = jVar9;
        this.reachabilityMonitorProvider = jVar10;
    }

    public static sk0.b<BaseAvatarSelectorFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<AvatarSorter> jVar9, j<v> jVar10) {
        return new BaseAvatarSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectAvatarSorter(BaseAvatarSelectorFragment baseAvatarSelectorFragment, AvatarSorter avatarSorter) {
        baseAvatarSelectorFragment.avatarSorter = avatarSorter;
    }

    public static void injectReachabilityMonitor(BaseAvatarSelectorFragment baseAvatarSelectorFragment, v vVar) {
        baseAvatarSelectorFragment.reachabilityMonitor = vVar;
    }

    public void injectMembers(BaseAvatarSelectorFragment baseAvatarSelectorFragment) {
        g.d(baseAvatarSelectorFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseAvatarSelectorFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseAvatarSelectorFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseAvatarSelectorFragment, (o) this.crashHelperProvider.get());
        g.f(baseAvatarSelectorFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(baseAvatarSelectorFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseAvatarSelectorFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseAvatarSelectorFragment, (f) this.androidInjectorProvider.get());
        injectAvatarSorter(baseAvatarSelectorFragment, (AvatarSorter) this.avatarSorterProvider.get());
        injectReachabilityMonitor(baseAvatarSelectorFragment, (v) this.reachabilityMonitorProvider.get());
    }
}
