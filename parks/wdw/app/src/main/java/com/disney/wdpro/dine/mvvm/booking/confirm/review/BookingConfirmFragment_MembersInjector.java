package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmFragment_MembersInjector implements im0.b<BookingConfirmFragment> {
    private final jm0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> activityViewModelFactoryProvider;
    private final jm0.j<AddOnSummaryProductDecorator> addOnSummaryProductDecoratorProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel>> bookingConfirmViewModelFactoryProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<DineConfirmAdapter> dineConfirmAdapterProvider;
    private final jm0.j<HeaderActions> headerActionsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private BookingConfirmFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<DineConfirmAdapter> jVar10, jm0.j<AddOnSummaryProductDecorator> jVar11, jm0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> jVar12, jm0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel>> jVar13, jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar14) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.dineConfirmAdapterProvider = jVar10;
        this.addOnSummaryProductDecoratorProvider = jVar11;
        this.activityViewModelFactoryProvider = jVar12;
        this.bookingConfirmViewModelFactoryProvider = jVar13;
        this.commonActivityViewModelFactoryProvider = jVar14;
    }

    public static im0.b<BookingConfirmFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<HeaderActions> jVar9, jm0.j<DineConfirmAdapter> jVar10, jm0.j<AddOnSummaryProductDecorator> jVar11, jm0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> jVar12, jm0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel>> jVar13, jm0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar14) {
        return new BookingConfirmFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectActivityViewModelFactory(BookingConfirmFragment bookingConfirmFragment, com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel> kVar) {
        bookingConfirmFragment.activityViewModelFactory = kVar;
    }

    public static void injectAddOnSummaryProductDecorator(BookingConfirmFragment bookingConfirmFragment, AddOnSummaryProductDecorator addOnSummaryProductDecorator) {
        bookingConfirmFragment.addOnSummaryProductDecorator = addOnSummaryProductDecorator;
    }

    public static void injectBookingConfirmViewModelFactory(BookingConfirmFragment bookingConfirmFragment, com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel> kVar) {
        bookingConfirmFragment.bookingConfirmViewModelFactory = kVar;
    }

    public static void injectCommonActivityViewModelFactory(BookingConfirmFragment bookingConfirmFragment, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        bookingConfirmFragment.commonActivityViewModelFactory = kVar;
    }

    public static void injectDineConfirmAdapter(BookingConfirmFragment bookingConfirmFragment, DineConfirmAdapter dineConfirmAdapter) {
        bookingConfirmFragment.dineConfirmAdapter = dineConfirmAdapter;
    }

    public static void injectHeaderActions(BookingConfirmFragment bookingConfirmFragment, HeaderActions headerActions) {
        bookingConfirmFragment.headerActions = headerActions;
    }

    public void injectMembers(BookingConfirmFragment bookingConfirmFragment) {
        com.disney.wdpro.commons.g.d(bookingConfirmFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(bookingConfirmFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(bookingConfirmFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(bookingConfirmFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(bookingConfirmFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(bookingConfirmFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(bookingConfirmFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(bookingConfirmFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(bookingConfirmFragment, (HeaderActions) this.headerActionsProvider.get());
        injectDineConfirmAdapter(bookingConfirmFragment, (DineConfirmAdapter) this.dineConfirmAdapterProvider.get());
        injectAddOnSummaryProductDecorator(bookingConfirmFragment, (AddOnSummaryProductDecorator) this.addOnSummaryProductDecoratorProvider.get());
        injectActivityViewModelFactory(bookingConfirmFragment, (com.disney.wdpro.fnb.commons.k) this.activityViewModelFactoryProvider.get());
        injectBookingConfirmViewModelFactory(bookingConfirmFragment, (com.disney.wdpro.fnb.commons.k) this.bookingConfirmViewModelFactoryProvider.get());
        injectCommonActivityViewModelFactory(bookingConfirmFragment, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
    }
}
