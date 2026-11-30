package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmFragment_MembersInjector implements sk0.b<BookingConfirmFragment> {
    private final tk0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> activityViewModelFactoryProvider;
    private final tk0.j<AddOnSummaryProductDecorator> addOnSummaryProductDecoratorProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel>> bookingConfirmViewModelFactoryProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<DineConfirmAdapter> dineConfirmAdapterProvider;
    private final tk0.j<HeaderActions> headerActionsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private BookingConfirmFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<HeaderActions> jVar9, tk0.j<DineConfirmAdapter> jVar10, tk0.j<AddOnSummaryProductDecorator> jVar11, tk0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> jVar12, tk0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel>> jVar13, tk0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar14) {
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

    public static sk0.b<BookingConfirmFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<HeaderActions> jVar9, tk0.j<DineConfirmAdapter> jVar10, tk0.j<AddOnSummaryProductDecorator> jVar11, tk0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> jVar12, tk0.j<com.disney.wdpro.fnb.commons.k<BookingConfirmViewModel>> jVar13, tk0.j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar14) {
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
        com.disney.wdpro.commons.g.c(bookingConfirmFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(bookingConfirmFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(bookingConfirmFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(bookingConfirmFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(bookingConfirmFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(bookingConfirmFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(bookingConfirmFragment, (HeaderActions) this.headerActionsProvider.get());
        injectDineConfirmAdapter(bookingConfirmFragment, (DineConfirmAdapter) this.dineConfirmAdapterProvider.get());
        injectAddOnSummaryProductDecorator(bookingConfirmFragment, (AddOnSummaryProductDecorator) this.addOnSummaryProductDecoratorProvider.get());
        injectActivityViewModelFactory(bookingConfirmFragment, (com.disney.wdpro.fnb.commons.k) this.activityViewModelFactoryProvider.get());
        injectBookingConfirmViewModelFactory(bookingConfirmFragment, (com.disney.wdpro.fnb.commons.k) this.bookingConfirmViewModelFactoryProvider.get());
        injectCommonActivityViewModelFactory(bookingConfirmFragment, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
    }
}
