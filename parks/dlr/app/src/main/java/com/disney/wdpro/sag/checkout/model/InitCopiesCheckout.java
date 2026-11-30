package com.disney.wdpro.sag.checkout.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/InitCopiesCheckout;", "Landroid/os/Parcelable;", "purchaseButton", "", "paymentHeaderTitle", "officialCardTitle", "titleScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPurchaseButton", "()Ljava/lang/String;", "getPaymentHeaderTitle", "getOfficialCardTitle", "getTitleScreen", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class InitCopiesCheckout implements Parcelable {

    @NotNull
    private final String officialCardTitle;

    @NotNull
    private final String paymentHeaderTitle;

    @NotNull
    private final String purchaseButton;

    @NotNull
    private final String titleScreen;

    @NotNull
    public static final Parcelable.Creator<InitCopiesCheckout> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InitCopiesCheckout> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InitCopiesCheckout createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InitCopiesCheckout(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InitCopiesCheckout[] newArray(int i) {
            return new InitCopiesCheckout[i];
        }
    }

    public InitCopiesCheckout(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "purchaseButton");
        Intrinsics.checkNotNullParameter(str2, "paymentHeaderTitle");
        Intrinsics.checkNotNullParameter(str3, "officialCardTitle");
        Intrinsics.checkNotNullParameter(str4, "titleScreen");
        this.purchaseButton = str;
        this.paymentHeaderTitle = str2;
        this.officialCardTitle = str3;
        this.titleScreen = str4;
    }

    public static /* synthetic */ InitCopiesCheckout copy$default(InitCopiesCheckout initCopiesCheckout, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = initCopiesCheckout.purchaseButton;
        }
        if ((i & 2) != 0) {
            str2 = initCopiesCheckout.paymentHeaderTitle;
        }
        if ((i & 4) != 0) {
            str3 = initCopiesCheckout.officialCardTitle;
        }
        if ((i & 8) != 0) {
            str4 = initCopiesCheckout.titleScreen;
        }
        return initCopiesCheckout.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPurchaseButton() {
        return this.purchaseButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentHeaderTitle() {
        return this.paymentHeaderTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfficialCardTitle() {
        return this.officialCardTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitleScreen() {
        return this.titleScreen;
    }

    @NotNull
    public final InitCopiesCheckout copy(@NotNull String purchaseButton, @NotNull String paymentHeaderTitle, @NotNull String officialCardTitle, @NotNull String titleScreen) {
        Intrinsics.checkNotNullParameter(purchaseButton, "purchaseButton");
        Intrinsics.checkNotNullParameter(paymentHeaderTitle, "paymentHeaderTitle");
        Intrinsics.checkNotNullParameter(officialCardTitle, "officialCardTitle");
        Intrinsics.checkNotNullParameter(titleScreen, "titleScreen");
        return new InitCopiesCheckout(purchaseButton, paymentHeaderTitle, officialCardTitle, titleScreen);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitCopiesCheckout)) {
            return false;
        }
        InitCopiesCheckout initCopiesCheckout = (InitCopiesCheckout) other;
        return Intrinsics.areEqual(this.purchaseButton, initCopiesCheckout.purchaseButton) && Intrinsics.areEqual(this.paymentHeaderTitle, initCopiesCheckout.paymentHeaderTitle) && Intrinsics.areEqual(this.officialCardTitle, initCopiesCheckout.officialCardTitle) && Intrinsics.areEqual(this.titleScreen, initCopiesCheckout.titleScreen);
    }

    @NotNull
    public final String getOfficialCardTitle() {
        return this.officialCardTitle;
    }

    @NotNull
    public final String getPaymentHeaderTitle() {
        return this.paymentHeaderTitle;
    }

    @NotNull
    public final String getPurchaseButton() {
        return this.purchaseButton;
    }

    @NotNull
    public final String getTitleScreen() {
        return this.titleScreen;
    }

    public int hashCode() {
        return (((((this.purchaseButton.hashCode() * 31) + this.paymentHeaderTitle.hashCode()) * 31) + this.officialCardTitle.hashCode()) * 31) + this.titleScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitCopiesCheckout(purchaseButton=" + this.purchaseButton + ", paymentHeaderTitle=" + this.paymentHeaderTitle + ", officialCardTitle=" + this.officialCardTitle + ", titleScreen=" + this.titleScreen + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.purchaseButton);
        dest.writeString(this.paymentHeaderTitle);
        dest.writeString(this.officialCardTitle);
        dest.writeString(this.titleScreen);
    }
}
