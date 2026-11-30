package com.disney.wdpro.sag.confirmation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003Jc\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;", "Landroid/os/Parcelable;", "lblPaymentTitle", "", "lblOriginalPrice", "lblTotalDiscount", "lblSubTotal", "lblTax", "lblTotalPaymentDue", "lblPrices", "lblItemCount", "labelFeesSectionTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLblPaymentTitle", "()Ljava/lang/String;", "getLblOriginalPrice", "getLblTotalDiscount", "getLblSubTotal", "getLblTax", "getLblTotalPaymentDue", "getLblPrices", "getLblItemCount", "getLabelFeesSectionTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PaymentSummaryModel implements Parcelable {

    @NotNull
    private final String labelFeesSectionTitle;

    @NotNull
    private final String lblItemCount;

    @NotNull
    private final String lblOriginalPrice;

    @NotNull
    private final String lblPaymentTitle;

    @NotNull
    private final String lblPrices;

    @NotNull
    private final String lblSubTotal;

    @NotNull
    private final String lblTax;

    @NotNull
    private final String lblTotalDiscount;

    @NotNull
    private final String lblTotalPaymentDue;

    @NotNull
    public static final Parcelable.Creator<PaymentSummaryModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PaymentSummaryModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummaryModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PaymentSummaryModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSummaryModel[] newArray(int i) {
            return new PaymentSummaryModel[i];
        }
    }

    public PaymentSummaryModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(str, "lblPaymentTitle");
        Intrinsics.checkNotNullParameter(str2, "lblOriginalPrice");
        Intrinsics.checkNotNullParameter(str3, "lblTotalDiscount");
        Intrinsics.checkNotNullParameter(str4, "lblSubTotal");
        Intrinsics.checkNotNullParameter(str5, "lblTax");
        Intrinsics.checkNotNullParameter(str6, "lblTotalPaymentDue");
        Intrinsics.checkNotNullParameter(str7, "lblPrices");
        Intrinsics.checkNotNullParameter(str8, "lblItemCount");
        Intrinsics.checkNotNullParameter(str9, "labelFeesSectionTitle");
        this.lblPaymentTitle = str;
        this.lblOriginalPrice = str2;
        this.lblTotalDiscount = str3;
        this.lblSubTotal = str4;
        this.lblTax = str5;
        this.lblTotalPaymentDue = str6;
        this.lblPrices = str7;
        this.lblItemCount = str8;
        this.labelFeesSectionTitle = str9;
    }

    public static /* synthetic */ PaymentSummaryModel copy$default(PaymentSummaryModel paymentSummaryModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentSummaryModel.lblPaymentTitle;
        }
        if ((i & 2) != 0) {
            str2 = paymentSummaryModel.lblOriginalPrice;
        }
        if ((i & 4) != 0) {
            str3 = paymentSummaryModel.lblTotalDiscount;
        }
        if ((i & 8) != 0) {
            str4 = paymentSummaryModel.lblSubTotal;
        }
        if ((i & 16) != 0) {
            str5 = paymentSummaryModel.lblTax;
        }
        if ((i & 32) != 0) {
            str6 = paymentSummaryModel.lblTotalPaymentDue;
        }
        if ((i & 64) != 0) {
            str7 = paymentSummaryModel.lblPrices;
        }
        if ((i & 128) != 0) {
            str8 = paymentSummaryModel.lblItemCount;
        }
        if ((i & 256) != 0) {
            str9 = paymentSummaryModel.labelFeesSectionTitle;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return paymentSummaryModel.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLblPaymentTitle() {
        return this.lblPaymentTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLblOriginalPrice() {
        return this.lblOriginalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLblTotalDiscount() {
        return this.lblTotalDiscount;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLblSubTotal() {
        return this.lblSubTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLblTax() {
        return this.lblTax;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLblTotalPaymentDue() {
        return this.lblTotalPaymentDue;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLblPrices() {
        return this.lblPrices;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLblItemCount() {
        return this.lblItemCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabelFeesSectionTitle() {
        return this.labelFeesSectionTitle;
    }

    @NotNull
    public final PaymentSummaryModel copy(@NotNull String lblPaymentTitle, @NotNull String lblOriginalPrice, @NotNull String lblTotalDiscount, @NotNull String lblSubTotal, @NotNull String lblTax, @NotNull String lblTotalPaymentDue, @NotNull String lblPrices, @NotNull String lblItemCount, @NotNull String labelFeesSectionTitle) {
        Intrinsics.checkNotNullParameter(lblPaymentTitle, "lblPaymentTitle");
        Intrinsics.checkNotNullParameter(lblOriginalPrice, "lblOriginalPrice");
        Intrinsics.checkNotNullParameter(lblTotalDiscount, "lblTotalDiscount");
        Intrinsics.checkNotNullParameter(lblSubTotal, "lblSubTotal");
        Intrinsics.checkNotNullParameter(lblTax, "lblTax");
        Intrinsics.checkNotNullParameter(lblTotalPaymentDue, "lblTotalPaymentDue");
        Intrinsics.checkNotNullParameter(lblPrices, "lblPrices");
        Intrinsics.checkNotNullParameter(lblItemCount, "lblItemCount");
        Intrinsics.checkNotNullParameter(labelFeesSectionTitle, "labelFeesSectionTitle");
        return new PaymentSummaryModel(lblPaymentTitle, lblOriginalPrice, lblTotalDiscount, lblSubTotal, lblTax, lblTotalPaymentDue, lblPrices, lblItemCount, labelFeesSectionTitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSummaryModel)) {
            return false;
        }
        PaymentSummaryModel paymentSummaryModel = (PaymentSummaryModel) other;
        return Intrinsics.areEqual(this.lblPaymentTitle, paymentSummaryModel.lblPaymentTitle) && Intrinsics.areEqual(this.lblOriginalPrice, paymentSummaryModel.lblOriginalPrice) && Intrinsics.areEqual(this.lblTotalDiscount, paymentSummaryModel.lblTotalDiscount) && Intrinsics.areEqual(this.lblSubTotal, paymentSummaryModel.lblSubTotal) && Intrinsics.areEqual(this.lblTax, paymentSummaryModel.lblTax) && Intrinsics.areEqual(this.lblTotalPaymentDue, paymentSummaryModel.lblTotalPaymentDue) && Intrinsics.areEqual(this.lblPrices, paymentSummaryModel.lblPrices) && Intrinsics.areEqual(this.lblItemCount, paymentSummaryModel.lblItemCount) && Intrinsics.areEqual(this.labelFeesSectionTitle, paymentSummaryModel.labelFeesSectionTitle);
    }

    @NotNull
    public final String getLabelFeesSectionTitle() {
        return this.labelFeesSectionTitle;
    }

    @NotNull
    public final String getLblItemCount() {
        return this.lblItemCount;
    }

    @NotNull
    public final String getLblOriginalPrice() {
        return this.lblOriginalPrice;
    }

    @NotNull
    public final String getLblPaymentTitle() {
        return this.lblPaymentTitle;
    }

    @NotNull
    public final String getLblPrices() {
        return this.lblPrices;
    }

    @NotNull
    public final String getLblSubTotal() {
        return this.lblSubTotal;
    }

    @NotNull
    public final String getLblTax() {
        return this.lblTax;
    }

    @NotNull
    public final String getLblTotalDiscount() {
        return this.lblTotalDiscount;
    }

    @NotNull
    public final String getLblTotalPaymentDue() {
        return this.lblTotalPaymentDue;
    }

    public int hashCode() {
        return (((((((((((((((this.lblPaymentTitle.hashCode() * 31) + this.lblOriginalPrice.hashCode()) * 31) + this.lblTotalDiscount.hashCode()) * 31) + this.lblSubTotal.hashCode()) * 31) + this.lblTax.hashCode()) * 31) + this.lblTotalPaymentDue.hashCode()) * 31) + this.lblPrices.hashCode()) * 31) + this.lblItemCount.hashCode()) * 31) + this.labelFeesSectionTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentSummaryModel(lblPaymentTitle=" + this.lblPaymentTitle + ", lblOriginalPrice=" + this.lblOriginalPrice + ", lblTotalDiscount=" + this.lblTotalDiscount + ", lblSubTotal=" + this.lblSubTotal + ", lblTax=" + this.lblTax + ", lblTotalPaymentDue=" + this.lblTotalPaymentDue + ", lblPrices=" + this.lblPrices + ", lblItemCount=" + this.lblItemCount + ", labelFeesSectionTitle=" + this.labelFeesSectionTitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.lblPaymentTitle);
        dest.writeString(this.lblOriginalPrice);
        dest.writeString(this.lblTotalDiscount);
        dest.writeString(this.lblSubTotal);
        dest.writeString(this.lblTax);
        dest.writeString(this.lblTotalPaymentDue);
        dest.writeString(this.lblPrices);
        dest.writeString(this.lblItemCount);
        dest.writeString(this.labelFeesSectionTitle);
    }
}
