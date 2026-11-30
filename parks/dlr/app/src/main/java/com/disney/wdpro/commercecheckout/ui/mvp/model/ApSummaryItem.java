package com.disney.wdpro.commercecheckout.ui.mvp.model;

import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ApSummaryItem;", "", "passportName", "", "priceInfo", "quantity", "", CheckoutCouchbaseConstants.PASS_LABEL, CheckoutCouchbaseConstants.PASSES_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPassportName", "()Ljava/lang/String;", "getPriceInfo", "getQuantity", "()I", "getPassLabel", "getPassesLabel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ApSummaryItem {

    @NotNull
    private final String passLabel;

    @NotNull
    private final String passesLabel;

    @NotNull
    private final String passportName;

    @NotNull
    private final String priceInfo;
    private final int quantity;

    public ApSummaryItem(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "passportName");
        Intrinsics.checkNotNullParameter(str2, "priceInfo");
        Intrinsics.checkNotNullParameter(str3, CheckoutCouchbaseConstants.PASS_LABEL);
        Intrinsics.checkNotNullParameter(str4, CheckoutCouchbaseConstants.PASSES_LABEL);
        this.passportName = str;
        this.priceInfo = str2;
        this.quantity = i;
        this.passLabel = str3;
        this.passesLabel = str4;
    }

    public static /* synthetic */ ApSummaryItem copy$default(ApSummaryItem apSummaryItem, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = apSummaryItem.passportName;
        }
        if ((i2 & 2) != 0) {
            str2 = apSummaryItem.priceInfo;
        }
        if ((i2 & 4) != 0) {
            i = apSummaryItem.quantity;
        }
        if ((i2 & 8) != 0) {
            str3 = apSummaryItem.passLabel;
        }
        if ((i2 & 16) != 0) {
            str4 = apSummaryItem.passesLabel;
        }
        String str5 = str4;
        int i3 = i;
        return apSummaryItem.copy(str, str2, i3, str3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPassportName() {
        return this.passportName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPriceInfo() {
        return this.priceInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPassLabel() {
        return this.passLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPassesLabel() {
        return this.passesLabel;
    }

    @NotNull
    public final ApSummaryItem copy(@NotNull String passportName, @NotNull String priceInfo, int quantity, @NotNull String passLabel, @NotNull String passesLabel) {
        Intrinsics.checkNotNullParameter(passportName, "passportName");
        Intrinsics.checkNotNullParameter(priceInfo, "priceInfo");
        Intrinsics.checkNotNullParameter(passLabel, CheckoutCouchbaseConstants.PASS_LABEL);
        Intrinsics.checkNotNullParameter(passesLabel, CheckoutCouchbaseConstants.PASSES_LABEL);
        return new ApSummaryItem(passportName, priceInfo, quantity, passLabel, passesLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApSummaryItem)) {
            return false;
        }
        ApSummaryItem apSummaryItem = (ApSummaryItem) other;
        return Intrinsics.areEqual(this.passportName, apSummaryItem.passportName) && Intrinsics.areEqual(this.priceInfo, apSummaryItem.priceInfo) && this.quantity == apSummaryItem.quantity && Intrinsics.areEqual(this.passLabel, apSummaryItem.passLabel) && Intrinsics.areEqual(this.passesLabel, apSummaryItem.passesLabel);
    }

    @NotNull
    public final String getPassLabel() {
        return this.passLabel;
    }

    @NotNull
    public final String getPassesLabel() {
        return this.passesLabel;
    }

    @NotNull
    public final String getPassportName() {
        return this.passportName;
    }

    @NotNull
    public final String getPriceInfo() {
        return this.priceInfo;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        return (((((((this.passportName.hashCode() * 31) + this.priceInfo.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.passLabel.hashCode()) * 31) + this.passesLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApSummaryItem(passportName=" + this.passportName + ", priceInfo=" + this.priceInfo + ", quantity=" + this.quantity + ", passLabel=" + this.passLabel + ", passesLabel=" + this.passesLabel + ")";
    }
}
