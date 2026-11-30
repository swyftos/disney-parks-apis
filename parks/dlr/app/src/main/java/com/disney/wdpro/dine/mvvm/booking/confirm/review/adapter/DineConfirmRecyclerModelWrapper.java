package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.PaymentDetailModelWrapper;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u00107\u001a\u0004\b8\u00109R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmRecyclerModelWrapper;", "", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "reservationDateRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "facilityDetailsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "reservationInfoRecyclerModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "addOnModels", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "reservationContactRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "paymentInfoRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "specialRequestRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "guestPoliciesRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "conflictItemRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "paymentDetailModelWrapper", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "getReservationDateRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "getFacilityDetailsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "getReservationInfoRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "Ljava/util/List;", "getAddOnModels", "()Ljava/util/List;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "getReservationContactRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "setReservationContactRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "getPaymentInfoRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "setPaymentInfoRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "getSpecialRequestRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;", "setSpecialRequestRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/SpecialRequestRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "getGuestPoliciesRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "getConflictItemRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "getPaymentDetailModelWrapper", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;", "setPaymentDetailModelWrapper", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/PaymentDetailModelWrapper;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineConfirmRecyclerModelWrapper {

    @Nullable
    private final List<g> addOnModels;

    @Nullable
    private final ConflictItemRecyclerModel conflictItemRecyclerModel;

    @NotNull
    private final FacilityDetailsRecyclerModel facilityDetailsRecyclerModel;

    @NotNull
    private final GuestPoliciesRecyclerModel guestPoliciesRecyclerModel;

    @Nullable
    private PaymentDetailModelWrapper paymentDetailModelWrapper;

    @NotNull
    private PaymentInfoRecyclerModel paymentInfoRecyclerModel;

    @NotNull
    private ReservationContactRecyclerModel reservationContactRecyclerModel;

    @NotNull
    private final ReservationDateRecyclerModel reservationDateRecyclerModel;

    @NotNull
    private final ReservationInfoRecyclerModel reservationInfoRecyclerModel;

    @Nullable
    private SpecialRequestRecyclerModel specialRequestRecyclerModel;

    /* JADX WARN: Multi-variable type inference failed */
    public DineConfirmRecyclerModelWrapper(@NotNull ReservationDateRecyclerModel reservationDateRecyclerModel, @NotNull FacilityDetailsRecyclerModel facilityDetailsRecyclerModel, @NotNull ReservationInfoRecyclerModel reservationInfoRecyclerModel, @Nullable List<? extends g> list, @NotNull ReservationContactRecyclerModel reservationContactRecyclerModel, @NotNull PaymentInfoRecyclerModel paymentInfoRecyclerModel, @Nullable SpecialRequestRecyclerModel specialRequestRecyclerModel, @NotNull GuestPoliciesRecyclerModel guestPoliciesRecyclerModel, @Nullable ConflictItemRecyclerModel conflictItemRecyclerModel, @Nullable PaymentDetailModelWrapper paymentDetailModelWrapper) {
        Intrinsics.checkNotNullParameter(reservationDateRecyclerModel, "reservationDateRecyclerModel");
        Intrinsics.checkNotNullParameter(facilityDetailsRecyclerModel, "facilityDetailsRecyclerModel");
        Intrinsics.checkNotNullParameter(reservationInfoRecyclerModel, "reservationInfoRecyclerModel");
        Intrinsics.checkNotNullParameter(reservationContactRecyclerModel, "reservationContactRecyclerModel");
        Intrinsics.checkNotNullParameter(paymentInfoRecyclerModel, "paymentInfoRecyclerModel");
        Intrinsics.checkNotNullParameter(guestPoliciesRecyclerModel, "guestPoliciesRecyclerModel");
        this.reservationDateRecyclerModel = reservationDateRecyclerModel;
        this.facilityDetailsRecyclerModel = facilityDetailsRecyclerModel;
        this.reservationInfoRecyclerModel = reservationInfoRecyclerModel;
        this.addOnModels = list;
        this.reservationContactRecyclerModel = reservationContactRecyclerModel;
        this.paymentInfoRecyclerModel = paymentInfoRecyclerModel;
        this.specialRequestRecyclerModel = specialRequestRecyclerModel;
        this.guestPoliciesRecyclerModel = guestPoliciesRecyclerModel;
        this.conflictItemRecyclerModel = conflictItemRecyclerModel;
        this.paymentDetailModelWrapper = paymentDetailModelWrapper;
    }

    @Nullable
    public final List<g> getAddOnModels() {
        return this.addOnModels;
    }

    @Nullable
    public final ConflictItemRecyclerModel getConflictItemRecyclerModel() {
        return this.conflictItemRecyclerModel;
    }

    @NotNull
    public final FacilityDetailsRecyclerModel getFacilityDetailsRecyclerModel() {
        return this.facilityDetailsRecyclerModel;
    }

    @NotNull
    public final GuestPoliciesRecyclerModel getGuestPoliciesRecyclerModel() {
        return this.guestPoliciesRecyclerModel;
    }

    @Nullable
    public final PaymentDetailModelWrapper getPaymentDetailModelWrapper() {
        return this.paymentDetailModelWrapper;
    }

    @NotNull
    public final PaymentInfoRecyclerModel getPaymentInfoRecyclerModel() {
        return this.paymentInfoRecyclerModel;
    }

    @NotNull
    public final ReservationContactRecyclerModel getReservationContactRecyclerModel() {
        return this.reservationContactRecyclerModel;
    }

    @NotNull
    public final ReservationDateRecyclerModel getReservationDateRecyclerModel() {
        return this.reservationDateRecyclerModel;
    }

    @NotNull
    public final ReservationInfoRecyclerModel getReservationInfoRecyclerModel() {
        return this.reservationInfoRecyclerModel;
    }

    @Nullable
    public final SpecialRequestRecyclerModel getSpecialRequestRecyclerModel() {
        return this.specialRequestRecyclerModel;
    }

    public final void setPaymentDetailModelWrapper(@Nullable PaymentDetailModelWrapper paymentDetailModelWrapper) {
        this.paymentDetailModelWrapper = paymentDetailModelWrapper;
    }

    public final void setPaymentInfoRecyclerModel(@NotNull PaymentInfoRecyclerModel paymentInfoRecyclerModel) {
        Intrinsics.checkNotNullParameter(paymentInfoRecyclerModel, "<set-?>");
        this.paymentInfoRecyclerModel = paymentInfoRecyclerModel;
    }

    public final void setReservationContactRecyclerModel(@NotNull ReservationContactRecyclerModel reservationContactRecyclerModel) {
        Intrinsics.checkNotNullParameter(reservationContactRecyclerModel, "<set-?>");
        this.reservationContactRecyclerModel = reservationContactRecyclerModel;
    }

    public final void setSpecialRequestRecyclerModel(@Nullable SpecialRequestRecyclerModel specialRequestRecyclerModel) {
        this.specialRequestRecyclerModel = specialRequestRecyclerModel;
    }

    public /* synthetic */ DineConfirmRecyclerModelWrapper(ReservationDateRecyclerModel reservationDateRecyclerModel, FacilityDetailsRecyclerModel facilityDetailsRecyclerModel, ReservationInfoRecyclerModel reservationInfoRecyclerModel, List list, ReservationContactRecyclerModel reservationContactRecyclerModel, PaymentInfoRecyclerModel paymentInfoRecyclerModel, SpecialRequestRecyclerModel specialRequestRecyclerModel, GuestPoliciesRecyclerModel guestPoliciesRecyclerModel, ConflictItemRecyclerModel conflictItemRecyclerModel, PaymentDetailModelWrapper paymentDetailModelWrapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reservationDateRecyclerModel, facilityDetailsRecyclerModel, reservationInfoRecyclerModel, list, reservationContactRecyclerModel, paymentInfoRecyclerModel, (i & 64) != 0 ? null : specialRequestRecyclerModel, guestPoliciesRecyclerModel, conflictItemRecyclerModel, (i & 512) != 0 ? null : paymentDetailModelWrapper);
    }
}
