package com.disney.wdpro.dine.mvvm.guestpolicies;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class GuestPoliciesFragment_MembersInjector implements b<GuestPoliciesFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private GuestPoliciesFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<HeaderActions> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
    }

    public static b<GuestPoliciesFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<HeaderActions> jVar9) {
        return new GuestPoliciesFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectHeaderActions(GuestPoliciesFragment guestPoliciesFragment, HeaderActions headerActions) {
        guestPoliciesFragment.headerActions = headerActions;
    }

    public void injectMembers(GuestPoliciesFragment guestPoliciesFragment) {
        g.d(guestPoliciesFragment, (StickyEventBus) this.busProvider.get());
        g.a(guestPoliciesFragment, (k) this.analyticsHelperProvider.get());
        g.c(guestPoliciesFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(guestPoliciesFragment, (o) this.crashHelperProvider.get());
        g.f(guestPoliciesFragment, (c.b) this.navigationListenerProvider.get());
        g.g(guestPoliciesFragment, (Optional) this.screenReporterProvider.get());
        g.h(guestPoliciesFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(guestPoliciesFragment, (f) this.androidInjectorProvider.get());
        injectHeaderActions(guestPoliciesFragment, (HeaderActions) this.headerActionsProvider.get());
    }
}
