package com.disney.wdpro.dine.mvvm.booking.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.dine.mvvm.booking.BookingFlowNavigator;
import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import com.disney.wdpro.dine.mvvm.booking.order.OrderCreatorOrchestratorBookingFlow;
import com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions;
import com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailNavigator;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapperImpl;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u0016J\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0007¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/di/DineSearchActivityModule;", "", "<init>", "()V", "provideSearchResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapper;", "impl", "Lcom/disney/wdpro/dine/mvvm/booking/search/resources/SearchResourceWrapperImpl;", "provideRestaurantDetailResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapperImpl;", "provideSearchNavigateActions", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchNavigateActions;", "bookingFlowNavigator", "Lcom/disney/wdpro/dine/mvvm/booking/BookingFlowNavigator;", "provideOrderCreatorOrchestrator", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreatorOrchestratorBookingFlow", "Lcom/disney/wdpro/dine/mvvm/booking/order/OrderCreatorOrchestratorBookingFlow;", "provideOrderCreatorOrchestrator$dine_ui_release", "provideConflictResolutionNavigator", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;", "provideConflictResolutionNavigator$dine_ui_release", "provideRestaurantDetailNavigator", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;", "provideRestaurantDetailNavigator$dine_ui_release", "providesBookingConfirmNavigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityNavigator;", "providePaymentWidgetHandler", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineSearchActivityModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/di/DineSearchActivityModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivity;", "activity", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "providesNavigatorProvider", "(Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivity;)Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "provideHeaderActions", "(Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "provideConfirmSessionProvider", "(Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDineSearchActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineSearchActivityModule.kt\ncom/disney/wdpro/dine/mvvm/booking/di/DineSearchActivityModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,90:1\n19#2,3:91\n22#2:95\n19#2,3:96\n22#2:100\n19#3:94\n19#3:99\n*S KotlinDebug\n*F\n+ 1 DineSearchActivityModule.kt\ncom/disney/wdpro/dine/mvvm/booking/di/DineSearchActivityModule$Companion\n*L\n45#1:91,3\n45#1:95\n50#1:96,3\n50#1:100\n45#1:94\n50#1:99\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConfirmSessionProvider provideConfirmSessionProvider(@NotNull DineSearchActivity activity, @NotNull k<BookingConfirmActivityViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(BookingConfirmActivityViewModel.class);
        }

        @NotNull
        public final HeaderActions provideHeaderActions(@NotNull DineSearchActivity activity, @NotNull k<HeaderViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(HeaderViewModel.class);
        }

        @NotNull
        public final NavigatorProvider providesNavigatorProvider(@NotNull DineSearchActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity;
        }

        private Companion() {
        }
    }

    @NotNull
    public final ConflictResolutionNavigator provideConflictResolutionNavigator$dine_ui_release(@NotNull BookingFlowNavigator bookingFlowNavigator) {
        Intrinsics.checkNotNullParameter(bookingFlowNavigator, "bookingFlowNavigator");
        return bookingFlowNavigator;
    }

    @NotNull
    public final OrderCreatorOrchestrator provideOrderCreatorOrchestrator$dine_ui_release(@NotNull OrderCreatorOrchestratorBookingFlow orderCreatorOrchestratorBookingFlow) {
        Intrinsics.checkNotNullParameter(orderCreatorOrchestratorBookingFlow, "orderCreatorOrchestratorBookingFlow");
        return orderCreatorOrchestratorBookingFlow;
    }

    @NotNull
    public final PaymentDpayWidgetHandler providePaymentWidgetHandler() {
        return new PaymentDpayWidgetHandler();
    }

    @NotNull
    public final RestaurantDetailNavigator provideRestaurantDetailNavigator$dine_ui_release(@NotNull BookingFlowNavigator bookingFlowNavigator) {
        Intrinsics.checkNotNullParameter(bookingFlowNavigator, "bookingFlowNavigator");
        return bookingFlowNavigator;
    }

    @NotNull
    public final RestaurantDetailResourceWrapper provideRestaurantDetailResourceWrapper(@NotNull RestaurantDetailResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SearchNavigateActions provideSearchNavigateActions(@NotNull BookingFlowNavigator bookingFlowNavigator) {
        Intrinsics.checkNotNullParameter(bookingFlowNavigator, "bookingFlowNavigator");
        return bookingFlowNavigator;
    }

    @NotNull
    public final SearchResourceWrapper provideSearchResourceWrapper(@NotNull SearchResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BookingConfirmNavigator providesBookingConfirmNavigator(@NotNull BookingConfirmActivityNavigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return navigator;
    }
}
