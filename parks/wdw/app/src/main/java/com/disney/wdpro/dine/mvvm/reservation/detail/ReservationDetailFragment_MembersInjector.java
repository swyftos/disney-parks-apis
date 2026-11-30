package com.disney.wdpro.dine.mvvm.reservation.detail;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAdapter;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailFragment_MembersInjector implements im0.b<ReservationDetailFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CBCommerceDineDetailManager> cbCommerceDineDetailManagerProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<HeaderActions> headerActionsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ReservationDetailAdapter> reservationDetailAdapterProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel>> reservationDetailViewModelFactoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private ReservationDetailFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<ReservationDetailAdapter> jVar10, jm0.j<com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel>> jVar11, jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar12, jm0.j<CBCommerceDineDetailManager> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.reservationDetailAdapterProvider = jVar10;
        this.reservationDetailViewModelFactoryProvider = jVar11;
        this.commonActivityViewModelFactoryProvider = jVar12;
        this.cbCommerceDineDetailManagerProvider = jVar13;
    }

    public static im0.b<ReservationDetailFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<ReservationDetailAdapter> jVar10, jm0.j<com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel>> jVar11, jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar12, jm0.j<CBCommerceDineDetailManager> jVar13) {
        return new ReservationDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectCbCommerceDineDetailManager(ReservationDetailFragment reservationDetailFragment, CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        reservationDetailFragment.cbCommerceDineDetailManager = cBCommerceDineDetailManager;
    }

    public static void injectCommonActivityViewModelFactory(ReservationDetailFragment reservationDetailFragment, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        reservationDetailFragment.commonActivityViewModelFactory = kVar;
    }

    public static void injectHeaderActions(ReservationDetailFragment reservationDetailFragment, HeaderActions headerActions) {
        reservationDetailFragment.headerActions = headerActions;
    }

    public static void injectReservationDetailAdapter(ReservationDetailFragment reservationDetailFragment, ReservationDetailAdapter reservationDetailAdapter) {
        reservationDetailFragment.reservationDetailAdapter = reservationDetailAdapter;
    }

    public static void injectReservationDetailViewModelFactory(ReservationDetailFragment reservationDetailFragment, com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel> kVar) {
        reservationDetailFragment.reservationDetailViewModelFactory = kVar;
    }

    public void injectMembers(ReservationDetailFragment reservationDetailFragment) {
        com.disney.wdpro.commons.g.d(reservationDetailFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(reservationDetailFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(reservationDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(reservationDetailFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(reservationDetailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(reservationDetailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(reservationDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(reservationDetailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(reservationDetailFragment, (HeaderActions) this.headerActionsProvider.get());
        injectReservationDetailAdapter(reservationDetailFragment, (ReservationDetailAdapter) this.reservationDetailAdapterProvider.get());
        injectReservationDetailViewModelFactory(reservationDetailFragment, (com.disney.wdpro.fnb.commons.k) this.reservationDetailViewModelFactoryProvider.get());
        injectCommonActivityViewModelFactory(reservationDetailFragment, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
        injectCbCommerceDineDetailManager(reservationDetailFragment, (CBCommerceDineDetailManager) this.cbCommerceDineDetailManagerProvider.get());
    }
}
