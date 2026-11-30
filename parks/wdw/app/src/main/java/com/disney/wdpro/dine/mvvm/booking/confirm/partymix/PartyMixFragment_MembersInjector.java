package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class PartyMixFragment_MembersInjector implements im0.b<PartyMixFragment> {
    private final jm0.j<k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<HeaderActions> headerActionsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<PartyMixViewModel>> partyMixViewModelFactoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private PartyMixFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<com.disney.wdpro.fnb.commons.k<PartyMixViewModel>> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.partyMixViewModelFactoryProvider = jVar10;
    }

    public static im0.b<PartyMixFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<com.disney.wdpro.fnb.commons.k<PartyMixViewModel>> jVar10) {
        return new PartyMixFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectHeaderActions(PartyMixFragment partyMixFragment, HeaderActions headerActions) {
        partyMixFragment.headerActions = headerActions;
    }

    public static void injectPartyMixViewModelFactory(PartyMixFragment partyMixFragment, com.disney.wdpro.fnb.commons.k<PartyMixViewModel> kVar) {
        partyMixFragment.partyMixViewModelFactory = kVar;
    }

    public void injectMembers(PartyMixFragment partyMixFragment) {
        com.disney.wdpro.commons.g.d(partyMixFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(partyMixFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(partyMixFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(partyMixFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(partyMixFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(partyMixFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(partyMixFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(partyMixFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(partyMixFragment, (HeaderActions) this.headerActionsProvider.get());
        injectPartyMixViewModelFactory(partyMixFragment, (com.disney.wdpro.fnb.commons.k) this.partyMixViewModelFactoryProvider.get());
    }
}
