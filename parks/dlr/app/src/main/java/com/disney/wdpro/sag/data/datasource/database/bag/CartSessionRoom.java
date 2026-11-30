package com.disney.wdpro.sag.data.datasource.database.bag;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010!\u001a\u00020\rHÆ\u0003JZ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\t\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u000b\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionRoom;", "", "id", "", "storeId", "", "swidUser", "signedCart", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "isDisneyVisaCardDiscountApplied", "", "isDisneyVisaCardAffiliation", "savedDate", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/checkout/model/SignedCart;Ljava/lang/Boolean;Ljava/lang/Boolean;J)V", "getId", "()I", "getStoreId", "()Ljava/lang/String;", "getSwidUser", "getSignedCart", "()Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSavedDate", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/checkout/model/SignedCart;Ljava/lang/Boolean;Ljava/lang/Boolean;J)Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionRoom;", "equals", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class CartSessionRoom {
    public static final int $stable = 8;
    private final int id;

    @Nullable
    private final Boolean isDisneyVisaCardAffiliation;

    @Nullable
    private final Boolean isDisneyVisaCardDiscountApplied;
    private final long savedDate;

    @NotNull
    private final SignedCart signedCart;

    @Nullable
    private final String storeId;

    @NotNull
    private final String swidUser;

    public CartSessionRoom(int i, @Nullable String str, @NotNull String str2, @NotNull SignedCart signedCart, @Nullable Boolean bool, @Nullable Boolean bool2, long j) {
        Intrinsics.checkNotNullParameter(str2, "swidUser");
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        this.id = i;
        this.storeId = str;
        this.swidUser = str2;
        this.signedCart = signedCart;
        this.isDisneyVisaCardDiscountApplied = bool;
        this.isDisneyVisaCardAffiliation = bool2;
        this.savedDate = j;
    }

    public static /* synthetic */ CartSessionRoom copy$default(CartSessionRoom cartSessionRoom, int i, String str, String str2, SignedCart signedCart, Boolean bool, Boolean bool2, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cartSessionRoom.id;
        }
        if ((i2 & 2) != 0) {
            str = cartSessionRoom.storeId;
        }
        if ((i2 & 4) != 0) {
            str2 = cartSessionRoom.swidUser;
        }
        if ((i2 & 8) != 0) {
            signedCart = cartSessionRoom.signedCart;
        }
        if ((i2 & 16) != 0) {
            bool = cartSessionRoom.isDisneyVisaCardDiscountApplied;
        }
        if ((i2 & 32) != 0) {
            bool2 = cartSessionRoom.isDisneyVisaCardAffiliation;
        }
        if ((i2 & 64) != 0) {
            j = cartSessionRoom.savedDate;
        }
        long j2 = j;
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return cartSessionRoom.copy(i, str, str2, signedCart, bool3, bool4, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSwidUser() {
        return this.swidUser;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SignedCart getSignedCart() {
        return this.signedCart;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsDisneyVisaCardDiscountApplied() {
        return this.isDisneyVisaCardDiscountApplied;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsDisneyVisaCardAffiliation() {
        return this.isDisneyVisaCardAffiliation;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getSavedDate() {
        return this.savedDate;
    }

    @NotNull
    public final CartSessionRoom copy(int id, @Nullable String storeId, @NotNull String swidUser, @NotNull SignedCart signedCart, @Nullable Boolean isDisneyVisaCardDiscountApplied, @Nullable Boolean isDisneyVisaCardAffiliation, long savedDate) {
        Intrinsics.checkNotNullParameter(swidUser, "swidUser");
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        return new CartSessionRoom(id, storeId, swidUser, signedCart, isDisneyVisaCardDiscountApplied, isDisneyVisaCardAffiliation, savedDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartSessionRoom)) {
            return false;
        }
        CartSessionRoom cartSessionRoom = (CartSessionRoom) other;
        return this.id == cartSessionRoom.id && Intrinsics.areEqual(this.storeId, cartSessionRoom.storeId) && Intrinsics.areEqual(this.swidUser, cartSessionRoom.swidUser) && Intrinsics.areEqual(this.signedCart, cartSessionRoom.signedCart) && Intrinsics.areEqual(this.isDisneyVisaCardDiscountApplied, cartSessionRoom.isDisneyVisaCardDiscountApplied) && Intrinsics.areEqual(this.isDisneyVisaCardAffiliation, cartSessionRoom.isDisneyVisaCardAffiliation) && this.savedDate == cartSessionRoom.savedDate;
    }

    public final int getId() {
        return this.id;
    }

    public final long getSavedDate() {
        return this.savedDate;
    }

    @NotNull
    public final SignedCart getSignedCart() {
        return this.signedCart;
    }

    @Nullable
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final String getSwidUser() {
        return this.swidUser;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.storeId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.swidUser.hashCode()) * 31) + this.signedCart.hashCode()) * 31;
        Boolean bool = this.isDisneyVisaCardDiscountApplied;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isDisneyVisaCardAffiliation;
        return ((iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Long.hashCode(this.savedDate);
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
        return "CartSessionRoom(id=" + this.id + ", storeId=" + this.storeId + ", swidUser=" + this.swidUser + ", signedCart=" + this.signedCart + ", isDisneyVisaCardDiscountApplied=" + this.isDisneyVisaCardDiscountApplied + ", isDisneyVisaCardAffiliation=" + this.isDisneyVisaCardAffiliation + ", savedDate=" + this.savedDate + ")";
    }

    public /* synthetic */ CartSessionRoom(int i, String str, String str2, SignedCart signedCart, Boolean bool, Boolean bool2, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str, str2, signedCart, (i2 & 16) != 0 ? null : bool, (i2 & 32) != 0 ? null : bool2, j);
    }
}
