package com.disney.wdpro.sag.checkout.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0004\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/CartSession;", "Landroid/os/Parcelable;", ScanAndGoApiPathConstants.PATH_CART, "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "isDisneyVisaCardDiscountApplied", "", "isDisneyVisaCardAffiliation", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/SignedCart;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCart", "()Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/sag/checkout/model/SignedCart;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/sag/checkout/model/CartSession;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CartSession implements Parcelable {

    @NotNull
    private final SignedCart cart;

    @Nullable
    private final Boolean isDisneyVisaCardAffiliation;

    @Nullable
    private final Boolean isDisneyVisaCardDiscountApplied;

    @NotNull
    public static final Parcelable.Creator<CartSession> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CartSession> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartSession createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            SignedCart signedCartCreateFromParcel = SignedCart.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new CartSession(signedCartCreateFromParcel, boolValueOf, boolValueOf2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CartSession[] newArray(int i) {
            return new CartSession[i];
        }
    }

    public CartSession(@NotNull SignedCart signedCart, @Nullable Boolean bool, @Nullable Boolean bool2) {
        Intrinsics.checkNotNullParameter(signedCart, ScanAndGoApiPathConstants.PATH_CART);
        this.cart = signedCart;
        this.isDisneyVisaCardDiscountApplied = bool;
        this.isDisneyVisaCardAffiliation = bool2;
    }

    public static /* synthetic */ CartSession copy$default(CartSession cartSession, SignedCart signedCart, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            signedCart = cartSession.cart;
        }
        if ((i & 2) != 0) {
            bool = cartSession.isDisneyVisaCardDiscountApplied;
        }
        if ((i & 4) != 0) {
            bool2 = cartSession.isDisneyVisaCardAffiliation;
        }
        return cartSession.copy(signedCart, bool, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SignedCart getCart() {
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
    public final CartSession copy(@NotNull SignedCart cart, @Nullable Boolean isDisneyVisaCardDiscountApplied, @Nullable Boolean isDisneyVisaCardAffiliation) {
        Intrinsics.checkNotNullParameter(cart, ScanAndGoApiPathConstants.PATH_CART);
        return new CartSession(cart, isDisneyVisaCardDiscountApplied, isDisneyVisaCardAffiliation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartSession)) {
            return false;
        }
        CartSession cartSession = (CartSession) other;
        return Intrinsics.areEqual(this.cart, cartSession.cart) && Intrinsics.areEqual(this.isDisneyVisaCardDiscountApplied, cartSession.isDisneyVisaCardDiscountApplied) && Intrinsics.areEqual(this.isDisneyVisaCardAffiliation, cartSession.isDisneyVisaCardAffiliation);
    }

    @NotNull
    public final SignedCart getCart() {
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
        return "CartSession(cart=" + this.cart + ", isDisneyVisaCardDiscountApplied=" + this.isDisneyVisaCardDiscountApplied + ", isDisneyVisaCardAffiliation=" + this.isDisneyVisaCardAffiliation + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.cart.writeToParcel(dest, flags);
        Boolean bool = this.isDisneyVisaCardDiscountApplied;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isDisneyVisaCardAffiliation;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ CartSession(SignedCart signedCart, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(signedCart, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2);
    }
}
