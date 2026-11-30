package com.disney.wdpro.dine.mvvm.conflict;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictResolutionAdapter;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionFragment_MembersInjector implements sk0.b<ConflictResolutionFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<ConflictResolutionAdapter> conflictAdapterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<ConflictResolutionViewModel>> conflictResolutionViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> dineActivityViewModelFactoryProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private ConflictResolutionFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<BookingErrorMessageHandler> jVar9, j<ConflictResolutionAdapter> jVar10, j<HeaderActions> jVar11, j<com.disney.wdpro.fnb.commons.k<ConflictResolutionViewModel>> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.bookingErrorMessageHandlerProvider = jVar9;
        this.conflictAdapterProvider = jVar10;
        this.headerActionsProvider = jVar11;
        this.conflictResolutionViewModelFactoryProvider = jVar12;
        this.dineActivityViewModelFactoryProvider = jVar13;
    }

    public static sk0.b<ConflictResolutionFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<BookingErrorMessageHandler> jVar9, j<ConflictResolutionAdapter> jVar10, j<HeaderActions> jVar11, j<com.disney.wdpro.fnb.commons.k<ConflictResolutionViewModel>> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13) {
        return new ConflictResolutionFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectBookingErrorMessageHandler(ConflictResolutionFragment conflictResolutionFragment, BookingErrorMessageHandler bookingErrorMessageHandler) {
        conflictResolutionFragment.bookingErrorMessageHandler = bookingErrorMessageHandler;
    }

    public static void injectConflictAdapter(ConflictResolutionFragment conflictResolutionFragment, ConflictResolutionAdapter conflictResolutionAdapter) {
        conflictResolutionFragment.conflictAdapter = conflictResolutionAdapter;
    }

    public static void injectConflictResolutionViewModelFactory(ConflictResolutionFragment conflictResolutionFragment, com.disney.wdpro.fnb.commons.k<ConflictResolutionViewModel> kVar) {
        conflictResolutionFragment.conflictResolutionViewModelFactory = kVar;
    }

    public static void injectDineActivityViewModelFactory(ConflictResolutionFragment conflictResolutionFragment, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        conflictResolutionFragment.dineActivityViewModelFactory = kVar;
    }

    public static void injectHeaderActions(ConflictResolutionFragment conflictResolutionFragment, HeaderActions headerActions) {
        conflictResolutionFragment.headerActions = headerActions;
    }

    public void injectMembers(ConflictResolutionFragment conflictResolutionFragment) {
        g.d(conflictResolutionFragment, (StickyEventBus) this.busProvider.get());
        g.a(conflictResolutionFragment, (k) this.analyticsHelperProvider.get());
        g.c(conflictResolutionFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(conflictResolutionFragment, (o) this.crashHelperProvider.get());
        g.f(conflictResolutionFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(conflictResolutionFragment, (Optional) this.screenReporterProvider.get());
        g.h(conflictResolutionFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(conflictResolutionFragment, (f) this.androidInjectorProvider.get());
        injectBookingErrorMessageHandler(conflictResolutionFragment, (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
        injectConflictAdapter(conflictResolutionFragment, (ConflictResolutionAdapter) this.conflictAdapterProvider.get());
        injectHeaderActions(conflictResolutionFragment, (HeaderActions) this.headerActionsProvider.get());
        injectConflictResolutionViewModelFactory(conflictResolutionFragment, (com.disney.wdpro.fnb.commons.k) this.conflictResolutionViewModelFactoryProvider.get());
        injectDineActivityViewModelFactory(conflictResolutionFragment, (com.disney.wdpro.fnb.commons.k) this.dineActivityViewModelFactoryProvider.get());
    }
}
