package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.dine.mvvm.booking.BookingFlowNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivity;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapperImpl;
import com.disney.wdpro.dine.mvvm.booking.order.OrderCreatorOrchestratorBookingFlow;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayUtils;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayUtilsImpl;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020!H\u0007¨\u0006#"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/di/BookingConfirmActivityModule;", "", "<init>", "()V", "provideBookingConfirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "impl", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapperImpl;", "providePartyMixResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixResourceWrapperImpl;", "provideSeatingAreaWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapperImpl;", "providesBookingConfirmNavigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityNavigator;", "providePaymentWidgetHandler", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "providesPaymentDpayUtils", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayUtils;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayUtilsImpl;", "provideConflictResolutionNavigator", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;", "bookingFlowNavigator", "Lcom/disney/wdpro/dine/mvvm/booking/BookingFlowNavigator;", "provideOrderCreatorOrchestrator", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreatorOrchestratorBookingFlow", "Lcom/disney/wdpro/dine/mvvm/booking/order/OrderCreatorOrchestratorBookingFlow;", "provideAddOnResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapperImpl;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BookingConfirmActivityModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/di/BookingConfirmActivityModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity;", "activity", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "provideNavigatorProvider", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity;)Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "provideHeaderActions", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "provideSpecialRequestStoreHelper", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "provideConfirmSessionProvider", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBookingConfirmActivityModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingConfirmActivityModule.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/di/BookingConfirmActivityModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,100:1\n19#2,3:101\n22#2:105\n19#2,3:106\n22#2:110\n19#2,3:111\n22#2:115\n19#3:104\n19#3:109\n19#3:114\n*S KotlinDebug\n*F\n+ 1 BookingConfirmActivityModule.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/di/BookingConfirmActivityModule$Companion\n*L\n46#1:101,3\n46#1:105\n51#1:106,3\n51#1:110\n56#1:111,3\n56#1:115\n46#1:104\n51#1:109\n56#1:114\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConfirmSessionProvider provideConfirmSessionProvider(@NotNull BookingConfirmActivity activity, @NotNull k<BookingConfirmActivityViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(BookingConfirmActivityViewModel.class);
        }

        @NotNull
        public final HeaderActions provideHeaderActions(@NotNull BookingConfirmActivity activity, @NotNull k<HeaderViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(HeaderViewModel.class);
        }

        @NotNull
        public final NavigatorProvider provideNavigatorProvider(@NotNull BookingConfirmActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity;
        }

        @NotNull
        public final SpecialRequestStoreHelper provideSpecialRequestStoreHelper(@NotNull BookingConfirmActivity activity, @NotNull k<BookingConfirmActivityViewModel> factory) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.f(activity, factory).a(BookingConfirmActivityViewModel.class);
        }

        private Companion() {
        }
    }

    @NotNull
    public final AddOnResourceWrapper provideAddOnResourceWrapper(@NotNull AddOnResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BookingConfirmResourceWrapper provideBookingConfirmResourceWrapper(@NotNull BookingConfirmResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ConflictResolutionNavigator provideConflictResolutionNavigator(@NotNull BookingFlowNavigator bookingFlowNavigator) {
        Intrinsics.checkNotNullParameter(bookingFlowNavigator, "bookingFlowNavigator");
        return bookingFlowNavigator;
    }

    @NotNull
    public final OrderCreatorOrchestrator provideOrderCreatorOrchestrator(@NotNull OrderCreatorOrchestratorBookingFlow orderCreatorOrchestratorBookingFlow) {
        Intrinsics.checkNotNullParameter(orderCreatorOrchestratorBookingFlow, "orderCreatorOrchestratorBookingFlow");
        return orderCreatorOrchestratorBookingFlow;
    }

    @NotNull
    public final PartyMixResourceWrapper providePartyMixResourceWrapper(@NotNull PartyMixResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PaymentDpayWidgetHandler providePaymentWidgetHandler() {
        return new PaymentDpayWidgetHandler();
    }

    @NotNull
    public final SeatingAreaWrapper provideSeatingAreaWrapper(@NotNull SeatingAreaWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BookingConfirmNavigator providesBookingConfirmNavigator(@NotNull BookingConfirmActivityNavigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return navigator;
    }

    @NotNull
    public final PaymentDpayUtils providesPaymentDpayUtils(@NotNull PaymentDpayUtilsImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
