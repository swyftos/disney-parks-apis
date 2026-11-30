package com.disney.wdpro.dine.mvvm.modify.confirm.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ConflictItemRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationInfoRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.binder.ReservationContactElementViewBinder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b'\u0010%R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmRecyclerModelWrapper;", "", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "reservationDateRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "facilityDetailsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "reservationInfoRecyclerModel", "", "Lcom/disney/wdpro/commons/adapter/g;", "addOnModels", "Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder$Model;", "primaryContactRecyclerModel", "emailRecyclerModel", "phoneNumberRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "paymentInfoRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "conflictItemRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "guestPoliciesRecyclerModel", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder$Model;Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder$Model;Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder$Model;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "getReservationDateRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationDateRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "getFacilityDetailsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/FacilityDetailsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "getReservationInfoRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "Ljava/util/List;", "getAddOnModels", "()Ljava/util/List;", "Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder$Model;", "getPrimaryContactRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/binder/ReservationContactElementViewBinder$Model;", "getEmailRecyclerModel", "getPhoneNumberRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "getPaymentInfoRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;", "setPaymentInfoRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/PaymentInfoRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "getConflictItemRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "getGuestPoliciesRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/GuestPoliciesRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyConfirmRecyclerModelWrapper {

    @Nullable
    private final List<g> addOnModels;

    @Nullable
    private final ConflictItemRecyclerModel conflictItemRecyclerModel;

    @NotNull
    private final ReservationContactElementViewBinder.Model emailRecyclerModel;

    @NotNull
    private final FacilityDetailsRecyclerModel facilityDetailsRecyclerModel;

    @NotNull
    private final GuestPoliciesRecyclerModel guestPoliciesRecyclerModel;

    @NotNull
    private PaymentInfoRecyclerModel paymentInfoRecyclerModel;

    @NotNull
    private final ReservationContactElementViewBinder.Model phoneNumberRecyclerModel;

    @NotNull
    private final ReservationContactElementViewBinder.Model primaryContactRecyclerModel;

    @NotNull
    private final ReservationDateRecyclerModel reservationDateRecyclerModel;

    @NotNull
    private final ReservationInfoRecyclerModel reservationInfoRecyclerModel;

    /* JADX WARN: Multi-variable type inference failed */
    public ModifyConfirmRecyclerModelWrapper(@NotNull ReservationDateRecyclerModel reservationDateRecyclerModel, @NotNull FacilityDetailsRecyclerModel facilityDetailsRecyclerModel, @NotNull ReservationInfoRecyclerModel reservationInfoRecyclerModel, @Nullable List<? extends g> list, @NotNull ReservationContactElementViewBinder.Model model, @NotNull ReservationContactElementViewBinder.Model model2, @NotNull ReservationContactElementViewBinder.Model model3, @NotNull PaymentInfoRecyclerModel paymentInfoRecyclerModel, @Nullable ConflictItemRecyclerModel conflictItemRecyclerModel, @NotNull GuestPoliciesRecyclerModel guestPoliciesRecyclerModel) {
        Intrinsics.checkNotNullParameter(reservationDateRecyclerModel, "reservationDateRecyclerModel");
        Intrinsics.checkNotNullParameter(facilityDetailsRecyclerModel, "facilityDetailsRecyclerModel");
        Intrinsics.checkNotNullParameter(reservationInfoRecyclerModel, "reservationInfoRecyclerModel");
        Intrinsics.checkNotNullParameter(model, "primaryContactRecyclerModel");
        Intrinsics.checkNotNullParameter(model2, "emailRecyclerModel");
        Intrinsics.checkNotNullParameter(model3, "phoneNumberRecyclerModel");
        Intrinsics.checkNotNullParameter(paymentInfoRecyclerModel, "paymentInfoRecyclerModel");
        Intrinsics.checkNotNullParameter(guestPoliciesRecyclerModel, "guestPoliciesRecyclerModel");
        this.reservationDateRecyclerModel = reservationDateRecyclerModel;
        this.facilityDetailsRecyclerModel = facilityDetailsRecyclerModel;
        this.reservationInfoRecyclerModel = reservationInfoRecyclerModel;
        this.addOnModels = list;
        this.primaryContactRecyclerModel = model;
        this.emailRecyclerModel = model2;
        this.phoneNumberRecyclerModel = model3;
        this.paymentInfoRecyclerModel = paymentInfoRecyclerModel;
        this.conflictItemRecyclerModel = conflictItemRecyclerModel;
        this.guestPoliciesRecyclerModel = guestPoliciesRecyclerModel;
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
    public final ReservationContactElementViewBinder.Model getEmailRecyclerModel() {
        return this.emailRecyclerModel;
    }

    @NotNull
    public final FacilityDetailsRecyclerModel getFacilityDetailsRecyclerModel() {
        return this.facilityDetailsRecyclerModel;
    }

    @NotNull
    public final GuestPoliciesRecyclerModel getGuestPoliciesRecyclerModel() {
        return this.guestPoliciesRecyclerModel;
    }

    @NotNull
    public final PaymentInfoRecyclerModel getPaymentInfoRecyclerModel() {
        return this.paymentInfoRecyclerModel;
    }

    @NotNull
    public final ReservationContactElementViewBinder.Model getPhoneNumberRecyclerModel() {
        return this.phoneNumberRecyclerModel;
    }

    @NotNull
    public final ReservationContactElementViewBinder.Model getPrimaryContactRecyclerModel() {
        return this.primaryContactRecyclerModel;
    }

    @NotNull
    public final ReservationDateRecyclerModel getReservationDateRecyclerModel() {
        return this.reservationDateRecyclerModel;
    }

    @NotNull
    public final ReservationInfoRecyclerModel getReservationInfoRecyclerModel() {
        return this.reservationInfoRecyclerModel;
    }

    public final void setPaymentInfoRecyclerModel(@NotNull PaymentInfoRecyclerModel paymentInfoRecyclerModel) {
        Intrinsics.checkNotNullParameter(paymentInfoRecyclerModel, "<set-?>");
        this.paymentInfoRecyclerModel = paymentInfoRecyclerModel;
    }
}
