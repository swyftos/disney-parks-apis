package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/CalculatedCart;", "", "appSession", "Lcom/disney/wdpro/sag/checkout/model/AppSession;", "signedCart", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "appetizeSignedCart", "", "isDisneyVisaCardDefaultPayment", "", "isDisneyVisaCardDiscountApplied", "isDisneyVisaCardAffiliation", "isDisneyVisaEligible", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/AppSession;Lcom/disney/wdpro/sag/checkout/model/SignedCart;Ljava/lang/String;ZZZZ)V", "getAppSession", "()Lcom/disney/wdpro/sag/checkout/model/AppSession;", "getSignedCart", "()Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "getAppetizeSignedCart", "()Ljava/lang/String;", "()Z", "appSessionId", "getAppSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CalculatedCart {
    public static final int $stable = 8;

    @NotNull
    private final AppSession appSession;

    @NotNull
    private final String appetizeSignedCart;
    private final boolean isDisneyVisaCardAffiliation;
    private final boolean isDisneyVisaCardDefaultPayment;
    private final boolean isDisneyVisaCardDiscountApplied;
    private final boolean isDisneyVisaEligible;

    @NotNull
    private final SignedCart signedCart;

    public CalculatedCart(@NotNull AppSession appSession, @NotNull SignedCart signedCart, @NotNull String str, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(appSession, "appSession");
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        Intrinsics.checkNotNullParameter(str, "appetizeSignedCart");
        this.appSession = appSession;
        this.signedCart = signedCart;
        this.appetizeSignedCart = str;
        this.isDisneyVisaCardDefaultPayment = z;
        this.isDisneyVisaCardDiscountApplied = z2;
        this.isDisneyVisaCardAffiliation = z3;
        this.isDisneyVisaEligible = z4;
    }

    public static /* synthetic */ CalculatedCart copy$default(CalculatedCart calculatedCart, AppSession appSession, SignedCart signedCart, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            appSession = calculatedCart.appSession;
        }
        if ((i & 2) != 0) {
            signedCart = calculatedCart.signedCart;
        }
        if ((i & 4) != 0) {
            str = calculatedCart.appetizeSignedCart;
        }
        if ((i & 8) != 0) {
            z = calculatedCart.isDisneyVisaCardDefaultPayment;
        }
        if ((i & 16) != 0) {
            z2 = calculatedCart.isDisneyVisaCardDiscountApplied;
        }
        if ((i & 32) != 0) {
            z3 = calculatedCart.isDisneyVisaCardAffiliation;
        }
        if ((i & 64) != 0) {
            z4 = calculatedCart.isDisneyVisaEligible;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z2;
        String str2 = str;
        return calculatedCart.copy(appSession, signedCart, str2, z, z7, z5, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AppSession getAppSession() {
        return this.appSession;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SignedCart getSignedCart() {
        return this.signedCart;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppetizeSignedCart() {
        return this.appetizeSignedCart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDisneyVisaCardDefaultPayment() {
        return this.isDisneyVisaCardDefaultPayment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDisneyVisaCardAffiliation() {
        return this.isDisneyVisaCardAffiliation;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsDisneyVisaEligible() {
        return this.isDisneyVisaEligible;
    }

    @NotNull
    public final CalculatedCart copy(@NotNull AppSession appSession, @NotNull SignedCart signedCart, @NotNull String appetizeSignedCart, boolean isDisneyVisaCardDefaultPayment, boolean isDisneyVisaCardDiscountApplied, boolean isDisneyVisaCardAffiliation, boolean isDisneyVisaEligible) {
        Intrinsics.checkNotNullParameter(appSession, "appSession");
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        Intrinsics.checkNotNullParameter(appetizeSignedCart, "appetizeSignedCart");
        return new CalculatedCart(appSession, signedCart, appetizeSignedCart, isDisneyVisaCardDefaultPayment, isDisneyVisaCardDiscountApplied, isDisneyVisaCardAffiliation, isDisneyVisaEligible);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculatedCart)) {
            return false;
        }
        CalculatedCart calculatedCart = (CalculatedCart) other;
        return Intrinsics.areEqual(this.appSession, calculatedCart.appSession) && Intrinsics.areEqual(this.signedCart, calculatedCart.signedCart) && Intrinsics.areEqual(this.appetizeSignedCart, calculatedCart.appetizeSignedCart) && this.isDisneyVisaCardDefaultPayment == calculatedCart.isDisneyVisaCardDefaultPayment && this.isDisneyVisaCardDiscountApplied == calculatedCart.isDisneyVisaCardDiscountApplied && this.isDisneyVisaCardAffiliation == calculatedCart.isDisneyVisaCardAffiliation && this.isDisneyVisaEligible == calculatedCart.isDisneyVisaEligible;
    }

    @NotNull
    public final AppSession getAppSession() {
        return this.appSession;
    }

    @NotNull
    public final String getAppSessionId() {
        return this.appSession.getSessionToken();
    }

    @NotNull
    public final String getAppetizeSignedCart() {
        return this.appetizeSignedCart;
    }

    @NotNull
    public final SignedCart getSignedCart() {
        return this.signedCart;
    }

    public int hashCode() {
        return (((((((((((this.appSession.hashCode() * 31) + this.signedCart.hashCode()) * 31) + this.appetizeSignedCart.hashCode()) * 31) + Boolean.hashCode(this.isDisneyVisaCardDefaultPayment)) * 31) + Boolean.hashCode(this.isDisneyVisaCardDiscountApplied)) * 31) + Boolean.hashCode(this.isDisneyVisaCardAffiliation)) * 31) + Boolean.hashCode(this.isDisneyVisaEligible);
    }

    public final boolean isDisneyVisaCardAffiliation() {
        return this.isDisneyVisaCardAffiliation;
    }

    public final boolean isDisneyVisaCardDefaultPayment() {
        return this.isDisneyVisaCardDefaultPayment;
    }

    public final boolean isDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    public final boolean isDisneyVisaEligible() {
        return this.isDisneyVisaEligible;
    }

    @NotNull
    public String toString() {
        return "CalculatedCart(appSession=" + this.appSession + ", signedCart=" + this.signedCart + ", appetizeSignedCart=" + this.appetizeSignedCart + ", isDisneyVisaCardDefaultPayment=" + this.isDisneyVisaCardDefaultPayment + ", isDisneyVisaCardDiscountApplied=" + this.isDisneyVisaCardDiscountApplied + ", isDisneyVisaCardAffiliation=" + this.isDisneyVisaCardAffiliation + ", isDisneyVisaEligible=" + this.isDisneyVisaEligible + ")";
    }
}
