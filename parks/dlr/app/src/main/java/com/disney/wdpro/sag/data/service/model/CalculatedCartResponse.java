package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/CalculatedCartResponse;", "", "appSession", "Lcom/disney/wdpro/sag/data/service/model/AppSessionResponse;", ScanAndGoApiPathConstants.PATH_CART, "Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "appetizeSignedCart", "", "isDisneyVisaCardDiscountApplied", "", "isDisneyVisaCardDefaultPayment", "isDisneyVisaCardAffiliation", "isDisneyVisaEligible", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/AppSessionResponse;Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;Ljava/lang/String;ZZZZ)V", "getAppSession", "()Lcom/disney/wdpro/sag/data/service/model/AppSessionResponse;", "getCart", "()Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "getAppetizeSignedCart", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CalculatedCartResponse {
    public static final int $stable = 8;

    @NotNull
    private final AppSessionResponse appSession;

    @NotNull
    private final String appetizeSignedCart;

    @NotNull
    private final SignedCartResponse cart;
    private final boolean isDisneyVisaCardAffiliation;
    private final boolean isDisneyVisaCardDefaultPayment;
    private final boolean isDisneyVisaCardDiscountApplied;
    private final boolean isDisneyVisaEligible;

    public CalculatedCartResponse(@NotNull AppSessionResponse appSessionResponse, @NotNull SignedCartResponse signedCartResponse, @NotNull String str, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(appSessionResponse, "appSession");
        Intrinsics.checkNotNullParameter(signedCartResponse, ScanAndGoApiPathConstants.PATH_CART);
        Intrinsics.checkNotNullParameter(str, "appetizeSignedCart");
        this.appSession = appSessionResponse;
        this.cart = signedCartResponse;
        this.appetizeSignedCart = str;
        this.isDisneyVisaCardDiscountApplied = z;
        this.isDisneyVisaCardDefaultPayment = z2;
        this.isDisneyVisaCardAffiliation = z3;
        this.isDisneyVisaEligible = z4;
    }

    public static /* synthetic */ CalculatedCartResponse copy$default(CalculatedCartResponse calculatedCartResponse, AppSessionResponse appSessionResponse, SignedCartResponse signedCartResponse, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            appSessionResponse = calculatedCartResponse.appSession;
        }
        if ((i & 2) != 0) {
            signedCartResponse = calculatedCartResponse.cart;
        }
        if ((i & 4) != 0) {
            str = calculatedCartResponse.appetizeSignedCart;
        }
        if ((i & 8) != 0) {
            z = calculatedCartResponse.isDisneyVisaCardDiscountApplied;
        }
        if ((i & 16) != 0) {
            z2 = calculatedCartResponse.isDisneyVisaCardDefaultPayment;
        }
        if ((i & 32) != 0) {
            z3 = calculatedCartResponse.isDisneyVisaCardAffiliation;
        }
        if ((i & 64) != 0) {
            z4 = calculatedCartResponse.isDisneyVisaEligible;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z2;
        String str2 = str;
        return calculatedCartResponse.copy(appSessionResponse, signedCartResponse, str2, z, z7, z5, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AppSessionResponse getAppSession() {
        return this.appSession;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SignedCartResponse getCart() {
        return this.cart;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppetizeSignedCart() {
        return this.appetizeSignedCart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDisneyVisaCardDefaultPayment() {
        return this.isDisneyVisaCardDefaultPayment;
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
    public final CalculatedCartResponse copy(@NotNull AppSessionResponse appSession, @NotNull SignedCartResponse cart, @NotNull String appetizeSignedCart, boolean isDisneyVisaCardDiscountApplied, boolean isDisneyVisaCardDefaultPayment, boolean isDisneyVisaCardAffiliation, boolean isDisneyVisaEligible) {
        Intrinsics.checkNotNullParameter(appSession, "appSession");
        Intrinsics.checkNotNullParameter(cart, ScanAndGoApiPathConstants.PATH_CART);
        Intrinsics.checkNotNullParameter(appetizeSignedCart, "appetizeSignedCart");
        return new CalculatedCartResponse(appSession, cart, appetizeSignedCart, isDisneyVisaCardDiscountApplied, isDisneyVisaCardDefaultPayment, isDisneyVisaCardAffiliation, isDisneyVisaEligible);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculatedCartResponse)) {
            return false;
        }
        CalculatedCartResponse calculatedCartResponse = (CalculatedCartResponse) other;
        return Intrinsics.areEqual(this.appSession, calculatedCartResponse.appSession) && Intrinsics.areEqual(this.cart, calculatedCartResponse.cart) && Intrinsics.areEqual(this.appetizeSignedCart, calculatedCartResponse.appetizeSignedCart) && this.isDisneyVisaCardDiscountApplied == calculatedCartResponse.isDisneyVisaCardDiscountApplied && this.isDisneyVisaCardDefaultPayment == calculatedCartResponse.isDisneyVisaCardDefaultPayment && this.isDisneyVisaCardAffiliation == calculatedCartResponse.isDisneyVisaCardAffiliation && this.isDisneyVisaEligible == calculatedCartResponse.isDisneyVisaEligible;
    }

    @NotNull
    public final AppSessionResponse getAppSession() {
        return this.appSession;
    }

    @NotNull
    public final String getAppetizeSignedCart() {
        return this.appetizeSignedCart;
    }

    @NotNull
    public final SignedCartResponse getCart() {
        return this.cart;
    }

    public int hashCode() {
        return (((((((((((this.appSession.hashCode() * 31) + this.cart.hashCode()) * 31) + this.appetizeSignedCart.hashCode()) * 31) + Boolean.hashCode(this.isDisneyVisaCardDiscountApplied)) * 31) + Boolean.hashCode(this.isDisneyVisaCardDefaultPayment)) * 31) + Boolean.hashCode(this.isDisneyVisaCardAffiliation)) * 31) + Boolean.hashCode(this.isDisneyVisaEligible);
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
        return "CalculatedCartResponse(appSession=" + this.appSession + ", cart=" + this.cart + ", appetizeSignedCart=" + this.appetizeSignedCart + ", isDisneyVisaCardDiscountApplied=" + this.isDisneyVisaCardDiscountApplied + ", isDisneyVisaCardDefaultPayment=" + this.isDisneyVisaCardDefaultPayment + ", isDisneyVisaCardAffiliation=" + this.isDisneyVisaCardAffiliation + ", isDisneyVisaEligible=" + this.isDisneyVisaEligible + ")";
    }
}
