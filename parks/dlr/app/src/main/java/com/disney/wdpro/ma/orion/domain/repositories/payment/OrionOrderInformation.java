package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003Jg\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fHÆ\u0001J\u0006\u0010*\u001a\u00020+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020+HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001c¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "Landroid/os/Parcelable;", "id", "", "taxesDue", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionUiNumber;", "subtotal", "total", "basketId", "basket", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "basketExpiryDateTime", "Ljava/time/LocalDateTime;", "paymentSession", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPaymentsSession;", "orderDateTime", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionUiNumber;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionUiNumber;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionUiNumber;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPaymentsSession;Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getTaxesDue", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionUiNumber;", "getSubtotal", "getTotal", "getBasketId", "getBasket", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "getBasketExpiryDateTime", "()Ljava/time/LocalDateTime;", "getPaymentSession", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPaymentsSession;", "getOrderDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionOrderInformation implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionOrderInformation> CREATOR = new Creator();

    @NotNull
    private final OrionBasket basket;

    @Nullable
    private final LocalDateTime basketExpiryDateTime;

    @Nullable
    private final String basketId;

    @NotNull
    private final String id;

    @NotNull
    private final LocalDateTime orderDateTime;

    @NotNull
    private final OrionPaymentsSession paymentSession;

    @NotNull
    private final OrionUiNumber subtotal;

    @NotNull
    private final OrionUiNumber taxesDue;

    @NotNull
    private final OrionUiNumber total;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionOrderInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionOrderInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Parcelable.Creator<OrionUiNumber> creator = OrionUiNumber.CREATOR;
            return new OrionOrderInformation(string, creator.createFromParcel(parcel), creator.createFromParcel(parcel), creator.createFromParcel(parcel), parcel.readString(), OrionBasket.CREATOR.createFromParcel(parcel), (LocalDateTime) parcel.readSerializable(), OrionPaymentsSession.CREATOR.createFromParcel(parcel), (LocalDateTime) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionOrderInformation[] newArray(int i) {
            return new OrionOrderInformation[i];
        }
    }

    public OrionOrderInformation(@NotNull String str, @NotNull OrionUiNumber orionUiNumber, @NotNull OrionUiNumber orionUiNumber2, @NotNull OrionUiNumber orionUiNumber3, @Nullable String str2, @NotNull OrionBasket orionBasket, @Nullable LocalDateTime localDateTime, @NotNull OrionPaymentsSession orionPaymentsSession, @NotNull LocalDateTime localDateTime2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(orionUiNumber, "taxesDue");
        Intrinsics.checkNotNullParameter(orionUiNumber2, "subtotal");
        Intrinsics.checkNotNullParameter(orionUiNumber3, "total");
        Intrinsics.checkNotNullParameter(orionBasket, "basket");
        Intrinsics.checkNotNullParameter(orionPaymentsSession, "paymentSession");
        Intrinsics.checkNotNullParameter(localDateTime2, "orderDateTime");
        this.id = str;
        this.taxesDue = orionUiNumber;
        this.subtotal = orionUiNumber2;
        this.total = orionUiNumber3;
        this.basketId = str2;
        this.basket = orionBasket;
        this.basketExpiryDateTime = localDateTime;
        this.paymentSession = orionPaymentsSession;
        this.orderDateTime = localDateTime2;
    }

    public static /* synthetic */ OrionOrderInformation copy$default(OrionOrderInformation orionOrderInformation, String str, OrionUiNumber orionUiNumber, OrionUiNumber orionUiNumber2, OrionUiNumber orionUiNumber3, String str2, OrionBasket orionBasket, LocalDateTime localDateTime, OrionPaymentsSession orionPaymentsSession, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionOrderInformation.id;
        }
        if ((i & 2) != 0) {
            orionUiNumber = orionOrderInformation.taxesDue;
        }
        if ((i & 4) != 0) {
            orionUiNumber2 = orionOrderInformation.subtotal;
        }
        if ((i & 8) != 0) {
            orionUiNumber3 = orionOrderInformation.total;
        }
        if ((i & 16) != 0) {
            str2 = orionOrderInformation.basketId;
        }
        if ((i & 32) != 0) {
            orionBasket = orionOrderInformation.basket;
        }
        if ((i & 64) != 0) {
            localDateTime = orionOrderInformation.basketExpiryDateTime;
        }
        if ((i & 128) != 0) {
            orionPaymentsSession = orionOrderInformation.paymentSession;
        }
        if ((i & 256) != 0) {
            localDateTime2 = orionOrderInformation.orderDateTime;
        }
        OrionPaymentsSession orionPaymentsSession2 = orionPaymentsSession;
        LocalDateTime localDateTime3 = localDateTime2;
        OrionBasket orionBasket2 = orionBasket;
        LocalDateTime localDateTime4 = localDateTime;
        String str3 = str2;
        OrionUiNumber orionUiNumber4 = orionUiNumber2;
        return orionOrderInformation.copy(str, orionUiNumber, orionUiNumber4, orionUiNumber3, str3, orionBasket2, localDateTime4, orionPaymentsSession2, localDateTime3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionUiNumber getTaxesDue() {
        return this.taxesDue;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionUiNumber getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionUiNumber getTotal() {
        return this.total;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBasketId() {
        return this.basketId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionBasket getBasket() {
        return this.basket;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDateTime getBasketExpiryDateTime() {
        return this.basketExpiryDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionPaymentsSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalDateTime getOrderDateTime() {
        return this.orderDateTime;
    }

    @NotNull
    public final OrionOrderInformation copy(@NotNull String id, @NotNull OrionUiNumber taxesDue, @NotNull OrionUiNumber subtotal, @NotNull OrionUiNumber total, @Nullable String basketId, @NotNull OrionBasket basket, @Nullable LocalDateTime basketExpiryDateTime, @NotNull OrionPaymentsSession paymentSession, @NotNull LocalDateTime orderDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(taxesDue, "taxesDue");
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(basket, "basket");
        Intrinsics.checkNotNullParameter(paymentSession, "paymentSession");
        Intrinsics.checkNotNullParameter(orderDateTime, "orderDateTime");
        return new OrionOrderInformation(id, taxesDue, subtotal, total, basketId, basket, basketExpiryDateTime, paymentSession, orderDateTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionOrderInformation)) {
            return false;
        }
        OrionOrderInformation orionOrderInformation = (OrionOrderInformation) other;
        return Intrinsics.areEqual(this.id, orionOrderInformation.id) && Intrinsics.areEqual(this.taxesDue, orionOrderInformation.taxesDue) && Intrinsics.areEqual(this.subtotal, orionOrderInformation.subtotal) && Intrinsics.areEqual(this.total, orionOrderInformation.total) && Intrinsics.areEqual(this.basketId, orionOrderInformation.basketId) && Intrinsics.areEqual(this.basket, orionOrderInformation.basket) && Intrinsics.areEqual(this.basketExpiryDateTime, orionOrderInformation.basketExpiryDateTime) && Intrinsics.areEqual(this.paymentSession, orionOrderInformation.paymentSession) && Intrinsics.areEqual(this.orderDateTime, orionOrderInformation.orderDateTime);
    }

    @NotNull
    public final OrionBasket getBasket() {
        return this.basket;
    }

    @Nullable
    public final LocalDateTime getBasketExpiryDateTime() {
        return this.basketExpiryDateTime;
    }

    @Nullable
    public final String getBasketId() {
        return this.basketId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final LocalDateTime getOrderDateTime() {
        return this.orderDateTime;
    }

    @NotNull
    public final OrionPaymentsSession getPaymentSession() {
        return this.paymentSession;
    }

    @NotNull
    public final OrionUiNumber getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final OrionUiNumber getTaxesDue() {
        return this.taxesDue;
    }

    @NotNull
    public final OrionUiNumber getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.taxesDue.hashCode()) * 31) + this.subtotal.hashCode()) * 31) + this.total.hashCode()) * 31;
        String str = this.basketId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.basket.hashCode()) * 31;
        LocalDateTime localDateTime = this.basketExpiryDateTime;
        return ((((iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + this.paymentSession.hashCode()) * 31) + this.orderDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionOrderInformation(id=" + this.id + ", taxesDue=" + this.taxesDue + ", subtotal=" + this.subtotal + ", total=" + this.total + ", basketId=" + this.basketId + ", basket=" + this.basket + ", basketExpiryDateTime=" + this.basketExpiryDateTime + ", paymentSession=" + this.paymentSession + ", orderDateTime=" + this.orderDateTime + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        this.taxesDue.writeToParcel(dest, flags);
        this.subtotal.writeToParcel(dest, flags);
        this.total.writeToParcel(dest, flags);
        dest.writeString(this.basketId);
        this.basket.writeToParcel(dest, flags);
        dest.writeSerializable(this.basketExpiryDateTime);
        this.paymentSession.writeToParcel(dest, flags);
        dest.writeSerializable(this.orderDateTime);
    }
}
