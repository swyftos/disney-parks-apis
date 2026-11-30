package com.disney.wdpro.dine.mvvm.reservation.detail;

import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailModelWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState;", "", "<init>", "()V", "UpdateCheckInStatus", "CheckInUnavailable", "HideCheckInStatus", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState$CheckInUnavailable;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState$HideCheckInStatus;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState$UpdateCheckInStatus;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DineCheckInState {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState$CheckInUnavailable;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckInUnavailable extends DineCheckInState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInUnavailable(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState$HideCheckInStatus;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideCheckInStatus extends DineCheckInState {

        @NotNull
        public static final HideCheckInStatus INSTANCE = new HideCheckInStatus();

        private HideCheckInStatus() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState$UpdateCheckInStatus;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState;", "reservationDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "getReservationDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateCheckInStatus extends DineCheckInState {

        @NotNull
        private final ReservationDetailModelWrapper reservationDetailModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateCheckInStatus(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
            this.reservationDetailModelWrapper = reservationDetailModelWrapper;
        }

        @NotNull
        public final ReservationDetailModelWrapper getReservationDetailModelWrapper() {
            return this.reservationDetailModelWrapper;
        }
    }

    public /* synthetic */ DineCheckInState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DineCheckInState() {
    }
}
