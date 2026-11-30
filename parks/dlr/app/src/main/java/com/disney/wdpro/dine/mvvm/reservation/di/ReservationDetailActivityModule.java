package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.ReservationDetailResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator;
import com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigatorImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/di/ReservationDetailActivityModule;", "", "<init>", "()V", "provideReservationDetailNavigator", "Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigator;", "reservationActivityNavigator", "Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigatorImpl;", "provideReservationDetailResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapper;", "impl", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/resources/ReservationDetailResourceWrapperImpl;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailActivityModule {
    @NotNull
    public final ReservationDetailActivityNavigator provideReservationDetailNavigator(@NotNull ReservationDetailActivityNavigatorImpl reservationActivityNavigator) {
        Intrinsics.checkNotNullParameter(reservationActivityNavigator, "reservationActivityNavigator");
        return reservationActivityNavigator;
    }

    @NotNull
    public final ReservationDetailResourceWrapper provideReservationDetailResourceWrapper(@NotNull ReservationDetailResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
