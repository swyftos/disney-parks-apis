package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0004\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;", "", ScanAndGoApiPathConstants.PATH_CART, "Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "isDisneyVisaCardDiscountApplied", "", "isDisneyVisaCardAffiliation", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCart", "()Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/sag/data/service/model/AddToCartResponse;", "equals", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class AddToCartResponse {
    public static final int $stable = 8;

    @NotNull
    private final SignedCartResponse cart;

    @Nullable
    private final Boolean isDisneyVisaCardAffiliation;

    @Nullable
    private final Boolean isDisneyVisaCardDiscountApplied;

    public AddToCartResponse(@NotNull SignedCartResponse signedCartResponse, @Nullable Boolean bool, @Nullable Boolean bool2) {
        Intrinsics.checkNotNullParameter(signedCartResponse, ScanAndGoApiPathConstants.PATH_CART);
        this.cart = signedCartResponse;
        this.isDisneyVisaCardDiscountApplied = bool;
        this.isDisneyVisaCardAffiliation = bool2;
    }

    public static /* synthetic */ AddToCartResponse copy$default(AddToCartResponse addToCartResponse, SignedCartResponse signedCartResponse, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            signedCartResponse = addToCartResponse.cart;
        }
        if ((i & 2) != 0) {
            bool = addToCartResponse.isDisneyVisaCardDiscountApplied;
        }
        if ((i & 4) != 0) {
            bool2 = addToCartResponse.isDisneyVisaCardAffiliation;
        }
        return addToCartResponse.copy(signedCartResponse, bool, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SignedCartResponse getCart() {
        return this.cart;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsDisneyVisaCardAffiliation() {
        return this.isDisneyVisaCardAffiliation;
    }

    @NotNull
    public final AddToCartResponse copy(@NotNull SignedCartResponse cart, @Nullable Boolean isDisneyVisaCardDiscountApplied, @Nullable Boolean isDisneyVisaCardAffiliation) {
        Intrinsics.checkNotNullParameter(cart, ScanAndGoApiPathConstants.PATH_CART);
        return new AddToCartResponse(cart, isDisneyVisaCardDiscountApplied, isDisneyVisaCardAffiliation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddToCartResponse)) {
            return false;
        }
        AddToCartResponse addToCartResponse = (AddToCartResponse) other;
        return Intrinsics.areEqual(this.cart, addToCartResponse.cart) && Intrinsics.areEqual(this.isDisneyVisaCardDiscountApplied, addToCartResponse.isDisneyVisaCardDiscountApplied) && Intrinsics.areEqual(this.isDisneyVisaCardAffiliation, addToCartResponse.isDisneyVisaCardAffiliation);
    }

    @NotNull
    public final SignedCartResponse getCart() {
        return this.cart;
    }

    public int hashCode() {
        int iHashCode = this.cart.hashCode() * 31;
        Boolean bool = this.isDisneyVisaCardDiscountApplied;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isDisneyVisaCardAffiliation;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isDisneyVisaCardAffiliation() {
        return this.isDisneyVisaCardAffiliation;
    }

    @Nullable
    public final Boolean isDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    @NotNull
    public String toString() {
        return "AddToCartResponse(cart=" + this.cart + ", isDisneyVisaCardDiscountApplied=" + this.isDisneyVisaCardDiscountApplied + ", isDisneyVisaCardAffiliation=" + this.isDisneyVisaCardAffiliation + ")";
    }

    public /* synthetic */ AddToCartResponse(SignedCartResponse signedCartResponse, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(signedCartResponse, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2);
    }
}
