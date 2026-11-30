package com.disney.wdpro.ma.orion.pam.payments.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentCardInformation;", "Landroid/os/Parcelable;", "cardAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "cardInformation", "", "cardIssuer", "appliedAmount", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCardInformation", "()Ljava/lang/String;", "getCardIssuer", "getAppliedAmount", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentCardInformation implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PaymentCardInformation> CREATOR = new Creator();

    @Nullable
    private final String appliedAmount;

    @NotNull
    private final MAAssetType cardAsset;

    @NotNull
    private final String cardInformation;

    @Nullable
    private final String cardIssuer;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PaymentCardInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentCardInformation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentCardInformation(parcel.readParcelable(PaymentCardInformation.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentCardInformation[] newArray(int i) {
            return new PaymentCardInformation[i];
        }
    }

    public PaymentCardInformation(@NotNull MAAssetType mAAssetType, @NotNull String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(mAAssetType, "cardAsset");
        Intrinsics.checkNotNullParameter(str, "cardInformation");
        this.cardAsset = mAAssetType;
        this.cardInformation = str;
        this.cardIssuer = str2;
        this.appliedAmount = str3;
    }

    public static /* synthetic */ PaymentCardInformation copy$default(PaymentCardInformation paymentCardInformation, MAAssetType mAAssetType, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = paymentCardInformation.cardAsset;
        }
        if ((i & 2) != 0) {
            str = paymentCardInformation.cardInformation;
        }
        if ((i & 4) != 0) {
            str2 = paymentCardInformation.cardIssuer;
        }
        if ((i & 8) != 0) {
            str3 = paymentCardInformation.appliedAmount;
        }
        return paymentCardInformation.copy(mAAssetType, str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getCardAsset() {
        return this.cardAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCardIssuer() {
        return this.cardIssuer;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppliedAmount() {
        return this.appliedAmount;
    }

    @NotNull
    public final PaymentCardInformation copy(@NotNull MAAssetType cardAsset, @NotNull String cardInformation, @Nullable String cardIssuer, @Nullable String appliedAmount) {
        Intrinsics.checkNotNullParameter(cardAsset, "cardAsset");
        Intrinsics.checkNotNullParameter(cardInformation, "cardInformation");
        return new PaymentCardInformation(cardAsset, cardInformation, cardIssuer, appliedAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCardInformation)) {
            return false;
        }
        PaymentCardInformation paymentCardInformation = (PaymentCardInformation) other;
        return Intrinsics.areEqual(this.cardAsset, paymentCardInformation.cardAsset) && Intrinsics.areEqual(this.cardInformation, paymentCardInformation.cardInformation) && Intrinsics.areEqual(this.cardIssuer, paymentCardInformation.cardIssuer) && Intrinsics.areEqual(this.appliedAmount, paymentCardInformation.appliedAmount);
    }

    @Nullable
    public final String getAppliedAmount() {
        return this.appliedAmount;
    }

    @NotNull
    public final MAAssetType getCardAsset() {
        return this.cardAsset;
    }

    @NotNull
    public final String getCardInformation() {
        return this.cardInformation;
    }

    @Nullable
    public final String getCardIssuer() {
        return this.cardIssuer;
    }

    public int hashCode() {
        int iHashCode = ((this.cardAsset.hashCode() * 31) + this.cardInformation.hashCode()) * 31;
        String str = this.cardIssuer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.appliedAmount;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentCardInformation(cardAsset=" + this.cardAsset + ", cardInformation=" + this.cardInformation + ", cardIssuer=" + this.cardIssuer + ", appliedAmount=" + this.appliedAmount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.cardAsset, flags);
        dest.writeString(this.cardInformation);
        dest.writeString(this.cardIssuer);
        dest.writeString(this.appliedAmount);
    }
}
