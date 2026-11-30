package com.disney.wdpro.dine.mvvm.modify.search;

import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityViewModel;
import com.disney.wdpro.dine.mvvm.modify.search.di.ModifyReservationModule;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationFragment_MembersInjector implements im0.b<ModifyReservationFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel>> dineActivityViewModelFactoryProvider;
    private final jm0.j<HeaderActions> headerActionsProvider;
    private final jm0.j<com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g>> modifyReservationAdapterProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel>> modifyReservationViewModelFactoryProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private ModifyReservationFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel>> jVar10, jm0.j<com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel>> jVar11, jm0.j<com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g>> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.dineActivityViewModelFactoryProvider = jVar10;
        this.modifyReservationViewModelFactoryProvider = jVar11;
        this.modifyReservationAdapterProvider = jVar12;
    }

    public static im0.b<ModifyReservationFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel>> jVar10, jm0.j<com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel>> jVar11, jm0.j<com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g>> jVar12) {
        return new ModifyReservationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectDineActivityViewModelFactory(ModifyReservationFragment modifyReservationFragment, com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel> kVar) {
        modifyReservationFragment.dineActivityViewModelFactory = kVar;
    }

    public static void injectHeaderActions(ModifyReservationFragment modifyReservationFragment, HeaderActions headerActions) {
        modifyReservationFragment.headerActions = headerActions;
    }

    @Named(ModifyReservationModule.ADAPTER)
    public static void injectModifyReservationAdapter(ModifyReservationFragment modifyReservationFragment, com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> eVar) {
        modifyReservationFragment.modifyReservationAdapter = eVar;
    }

    public static void injectModifyReservationViewModelFactory(ModifyReservationFragment modifyReservationFragment, com.disney.wdpro.fnb.commons.k<ModifyReservationViewModel> kVar) {
        modifyReservationFragment.modifyReservationViewModelFactory = kVar;
    }

    public void injectMembers(ModifyReservationFragment modifyReservationFragment) {
        com.disney.wdpro.commons.g.d(modifyReservationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(modifyReservationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(modifyReservationFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(modifyReservationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(modifyReservationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(modifyReservationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(modifyReservationFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(modifyReservationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(modifyReservationFragment, (HeaderActions) this.headerActionsProvider.get());
        injectDineActivityViewModelFactory(modifyReservationFragment, (com.disney.wdpro.fnb.commons.k) this.dineActivityViewModelFactoryProvider.get());
        injectModifyReservationViewModelFactory(modifyReservationFragment, (com.disney.wdpro.fnb.commons.k) this.modifyReservationViewModelFactoryProvider.get());
        injectModifyReservationAdapter(modifyReservationFragment, (com.disney.wdpro.commons.adapter.e) this.modifyReservationAdapterProvider.get());
    }
}
