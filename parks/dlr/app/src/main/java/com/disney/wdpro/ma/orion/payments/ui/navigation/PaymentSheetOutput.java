package com.disney.wdpro.ma.orion.payments.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\"HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentSheetOutput;", "Landroid/os/Parcelable;", "confirmationCode", MAAnalyticsSList.EMPTY, "authorizationCode", "orderInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "bookingInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/Booking;", "cardInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentCardInformation;", "guestInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/GuestContactInformation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;Lcom/disney/wdpro/ma/orion/payments/ui/navigation/Booking;Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentCardInformation;Lcom/disney/wdpro/ma/orion/payments/ui/navigation/GuestContactInformation;)V", "getConfirmationCode", "()Ljava/lang/String;", "getAuthorizationCode", "getOrderInformation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "getBookingInformation", "()Lcom/disney/wdpro/ma/orion/payments/ui/navigation/Booking;", "getCardInformation", "()Lcom/disney/wdpro/ma/orion/payments/ui/navigation/PaymentCardInformation;", "getGuestInformation", "()Lcom/disney/wdpro/ma/orion/payments/ui/navigation/GuestContactInformation;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", MAAnalyticsSList.EMPTY, "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", "toString", "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentSheetOutput implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PaymentSheetOutput> CREATOR = new Creator();

    @NotNull
    private final String authorizationCode;

    @NotNull
    private final Booking bookingInformation;

    @NotNull
    private final PaymentCardInformation cardInformation;

    @NotNull
    private final String confirmationCode;

    @NotNull
    private final GuestContactInformation guestInformation;

    @NotNull
    private final OrionOrderInformation orderInformation;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PaymentSheetOutput> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSheetOutput createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentSheetOutput(parcel.readString(), parcel.readString(), parcel.readParcelable(PaymentSheetOutput.class.getClassLoader()), (Booking) parcel.readParcelable(PaymentSheetOutput.class.getClassLoader()), PaymentCardInformation.CREATOR.createFromParcel(parcel), GuestContactInformation.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSheetOutput[] newArray(int i) {
            return new PaymentSheetOutput[i];
        }
    }

    public PaymentSheetOutput(@NotNull String str, @NotNull String str2, @NotNull OrionOrderInformation orionOrderInformation, @NotNull Booking booking, @NotNull PaymentCardInformation paymentCardInformation, @NotNull GuestContactInformation guestContactInformation) {
        Intrinsics.checkNotNullParameter(str, "confirmationCode");
        Intrinsics.checkNotNullParameter(str2, "authorizationCode");
        Intrinsics.checkNotNullParameter(orionOrderInformation, "orderInformation");
        Intrinsics.checkNotNullParameter(booking, "bookingInformation");
        Intrinsics.checkNotNullParameter(paymentCardInformation, "cardInformation");
        Intrinsics.checkNotNullParameter(guestContactInformation, "guestInformation");
        this.confirmationCode = str;
        this.authorizationCode = str2;
        this.orderInformation = orionOrderInformation;
        this.bookingInformation = booking;
        this.cardInformation = paymentCardInformation;
        this.guestInformation = guestContactInformation;
    }

    public static /* synthetic */ PaymentSheetOutput copy$default(PaymentSheetOutput paymentSheetOutput, String str, String str2, OrionOrderInformation orionOrderInformation, Booking booking, PaymentCardInformation paymentCardInformation, GuestContactInformation guestContactInformation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentSheetOutput.confirmationCode;
        }
        if ((i & 2) != 0) {
            str2 = paymentSheetOutput.authorizationCode;
        }
        if ((i & 4) != 0) {
            orionOrderInformation = paymentSheetOutput.orderInformation;
        }
        if ((i & 8) != 0) {
            booking = paymentSheetOutput.bookingInformation;
        }
        if ((i & 16) != 0) {
            paymentCardInformation = paymentSheetOutput.cardInformation;
        }
        if ((i & 32) != 0) {
            guestContactInformation = paymentSheetOutput.guestInformation;
        }
        PaymentCardInformation paymentCardInformation2 = paymentCardInformation;
        GuestContactInformation guestContactInformation2 = guestContactInformation;
        return paymentSheetOutput.copy(str, str2, orionOrderInformation, booking, paymentCardInformation2, guestContactInformation2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfirmationCode() {
        return this.confirmationCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionOrderInformation getOrderInformation() {
        return this.orderInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Booking getBookingInformation() {
        return this.bookingInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaymentCardInformation getCardInformation() {
        return this.cardInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GuestContactInformation getGuestInformation() {
        return this.guestInformation;
    }

    @NotNull
    public final PaymentSheetOutput copy(@NotNull String confirmationCode, @NotNull String authorizationCode, @NotNull OrionOrderInformation orderInformation, @NotNull Booking bookingInformation, @NotNull PaymentCardInformation cardInformation, @NotNull GuestContactInformation guestInformation) {
        Intrinsics.checkNotNullParameter(confirmationCode, "confirmationCode");
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        Intrinsics.checkNotNullParameter(orderInformation, "orderInformation");
        Intrinsics.checkNotNullParameter(bookingInformation, "bookingInformation");
        Intrinsics.checkNotNullParameter(cardInformation, "cardInformation");
        Intrinsics.checkNotNullParameter(guestInformation, "guestInformation");
        return new PaymentSheetOutput(confirmationCode, authorizationCode, orderInformation, bookingInformation, cardInformation, guestInformation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSheetOutput)) {
            return false;
        }
        PaymentSheetOutput paymentSheetOutput = (PaymentSheetOutput) other;
        return Intrinsics.areEqual(this.confirmationCode, paymentSheetOutput.confirmationCode) && Intrinsics.areEqual(this.authorizationCode, paymentSheetOutput.authorizationCode) && Intrinsics.areEqual(this.orderInformation, paymentSheetOutput.orderInformation) && Intrinsics.areEqual(this.bookingInformation, paymentSheetOutput.bookingInformation) && Intrinsics.areEqual(this.cardInformation, paymentSheetOutput.cardInformation) && Intrinsics.areEqual(this.guestInformation, paymentSheetOutput.guestInformation);
    }

    @NotNull
    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    @NotNull
    public final Booking getBookingInformation() {
        return this.bookingInformation;
    }

    @NotNull
    public final PaymentCardInformation getCardInformation() {
        return this.cardInformation;
    }

    @NotNull
    public final String getConfirmationCode() {
        return this.confirmationCode;
    }

    @NotNull
    public final GuestContactInformation getGuestInformation() {
        return this.guestInformation;
    }

    @NotNull
    public final OrionOrderInformation getOrderInformation() {
        return this.orderInformation;
    }

    public int hashCode() {
        return (((((((((this.confirmationCode.hashCode() * 31) + this.authorizationCode.hashCode()) * 31) + this.orderInformation.hashCode()) * 31) + this.bookingInformation.hashCode()) * 31) + this.cardInformation.hashCode()) * 31) + this.guestInformation.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentSheetOutput(confirmationCode=" + this.confirmationCode + ", authorizationCode=" + this.authorizationCode + ", orderInformation=" + this.orderInformation + ", bookingInformation=" + this.bookingInformation + ", cardInformation=" + this.cardInformation + ", guestInformation=" + this.guestInformation + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.confirmationCode);
        dest.writeString(this.authorizationCode);
        dest.writeParcelable(this.orderInformation, flags);
        dest.writeParcelable(this.bookingInformation, flags);
        this.cardInformation.writeToParcel(dest, flags);
        this.guestInformation.writeToParcel(dest, flags);
    }
}
