package com.disney.wdpro.sag.checkout.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010'J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010HÆ\u0003J¤\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00107J\u0006\u00108\u001a\u000209J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u000209HÖ\u0001J\t\u0010?\u001a\u00020\fHÖ\u0001J\u0016\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u000209R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001c¨\u0006E"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "Landroid/os/Parcelable;", "subtotal", "", "cartItems", "", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "total", "taxes", "totalDiscount", "originalPrice", "orderId", "", "signature", "expiration", "discountSummary", "", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "feeTotal", "fees", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "<init>", "(FLjava/util/List;FFFFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/util/List;)V", "getSubtotal", "()F", "setSubtotal", "(F)V", "getCartItems", "()Ljava/util/List;", "getTotal", "getTaxes", "getTotalDiscount", "getOriginalPrice", "getOrderId", "()Ljava/lang/String;", "getSignature", "getExpiration", "getDiscountSummary", "getFeeTotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getFees", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(FLjava/util/List;FFFFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/util/List;)Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SignedCart implements Parcelable {

    @NotNull
    private final List<CartItemWithDiscounts> cartItems;

    @Nullable
    private final List<Discount> discountSummary;

    @Nullable
    private final String expiration;

    @Nullable
    private final Float feeTotal;

    @Nullable
    private final List<Fee> fees;

    @Nullable
    private final String orderId;
    private final float originalPrice;

    @Nullable
    private final String signature;
    private float subtotal;
    private final float taxes;
    private final float total;
    private final float totalDiscount;

    @NotNull
    public static final Parcelable.Creator<SignedCart> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SignedCart> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SignedCart createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            float f = parcel.readFloat();
            int i = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList3.add(CartItemWithDiscounts.CREATOR.createFromParcel(parcel));
            }
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            float f4 = parcel.readFloat();
            float f5 = parcel.readFloat();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(Discount.CREATOR.createFromParcel(parcel));
                }
            }
            Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i5 = parcel.readInt();
                arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList2.add(Fee.CREATOR.createFromParcel(parcel));
                }
            }
            return new SignedCart(f, arrayList3, f2, f3, f4, f5, string, string2, string3, arrayList, fValueOf, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SignedCart[] newArray(int i) {
            return new SignedCart[i];
        }
    }

    public SignedCart(float f, @NotNull List<CartItemWithDiscounts> list, float f2, float f3, float f4, float f5, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<Discount> list2, @Nullable Float f6, @Nullable List<Fee> list3) {
        Intrinsics.checkNotNullParameter(list, "cartItems");
        this.subtotal = f;
        this.cartItems = list;
        this.total = f2;
        this.taxes = f3;
        this.totalDiscount = f4;
        this.originalPrice = f5;
        this.orderId = str;
        this.signature = str2;
        this.expiration = str3;
        this.discountSummary = list2;
        this.feeTotal = f6;
        this.fees = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignedCart copy$default(SignedCart signedCart, float f, List list, float f2, float f3, float f4, float f5, String str, String str2, String str3, List list2, Float f6, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = signedCart.subtotal;
        }
        if ((i & 2) != 0) {
            list = signedCart.cartItems;
        }
        if ((i & 4) != 0) {
            f2 = signedCart.total;
        }
        if ((i & 8) != 0) {
            f3 = signedCart.taxes;
        }
        if ((i & 16) != 0) {
            f4 = signedCart.totalDiscount;
        }
        if ((i & 32) != 0) {
            f5 = signedCart.originalPrice;
        }
        if ((i & 64) != 0) {
            str = signedCart.orderId;
        }
        if ((i & 128) != 0) {
            str2 = signedCart.signature;
        }
        if ((i & 256) != 0) {
            str3 = signedCart.expiration;
        }
        if ((i & 512) != 0) {
            list2 = signedCart.discountSummary;
        }
        if ((i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            f6 = signedCart.feeTotal;
        }
        if ((i & 2048) != 0) {
            list3 = signedCart.fees;
        }
        Float f7 = f6;
        List list4 = list3;
        String str4 = str3;
        List list5 = list2;
        String str5 = str;
        String str6 = str2;
        float f8 = f4;
        float f9 = f5;
        return signedCart.copy(f, list, f2, f3, f8, f9, str5, str6, str4, list5, f7, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    @Nullable
    public final List<Discount> component10() {
        return this.discountSummary;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Float getFeeTotal() {
        return this.feeTotal;
    }

    @Nullable
    public final List<Fee> component12() {
        return this.fees;
    }

    @NotNull
    public final List<CartItemWithDiscounts> component2() {
        return this.cartItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTaxes() {
        return this.taxes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getTotalDiscount() {
        return this.totalDiscount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getOriginalPrice() {
        return this.originalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExpiration() {
        return this.expiration;
    }

    @NotNull
    public final SignedCart copy(float subtotal, @NotNull List<CartItemWithDiscounts> cartItems, float total, float taxes, float totalDiscount, float originalPrice, @Nullable String orderId, @Nullable String signature, @Nullable String expiration, @Nullable List<Discount> discountSummary, @Nullable Float feeTotal, @Nullable List<Fee> fees) {
        Intrinsics.checkNotNullParameter(cartItems, "cartItems");
        return new SignedCart(subtotal, cartItems, total, taxes, totalDiscount, originalPrice, orderId, signature, expiration, discountSummary, feeTotal, fees);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignedCart)) {
            return false;
        }
        SignedCart signedCart = (SignedCart) other;
        return Float.compare(this.subtotal, signedCart.subtotal) == 0 && Intrinsics.areEqual(this.cartItems, signedCart.cartItems) && Float.compare(this.total, signedCart.total) == 0 && Float.compare(this.taxes, signedCart.taxes) == 0 && Float.compare(this.totalDiscount, signedCart.totalDiscount) == 0 && Float.compare(this.originalPrice, signedCart.originalPrice) == 0 && Intrinsics.areEqual(this.orderId, signedCart.orderId) && Intrinsics.areEqual(this.signature, signedCart.signature) && Intrinsics.areEqual(this.expiration, signedCart.expiration) && Intrinsics.areEqual(this.discountSummary, signedCart.discountSummary) && Intrinsics.areEqual(this.feeTotal, signedCart.feeTotal) && Intrinsics.areEqual(this.fees, signedCart.fees);
    }

    @NotNull
    public final List<CartItemWithDiscounts> getCartItems() {
        return this.cartItems;
    }

    @Nullable
    public final List<Discount> getDiscountSummary() {
        return this.discountSummary;
    }

    @Nullable
    public final String getExpiration() {
        return this.expiration;
    }

    @Nullable
    public final Float getFeeTotal() {
        return this.feeTotal;
    }

    @Nullable
    public final List<Fee> getFees() {
        return this.fees;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    public final float getOriginalPrice() {
        return this.originalPrice;
    }

    @Nullable
    public final String getSignature() {
        return this.signature;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public final float getTaxes() {
        return this.taxes;
    }

    public final float getTotal() {
        return this.total;
    }

    public final float getTotalDiscount() {
        return this.totalDiscount;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Float.hashCode(this.subtotal) * 31) + this.cartItems.hashCode()) * 31) + Float.hashCode(this.total)) * 31) + Float.hashCode(this.taxes)) * 31) + Float.hashCode(this.totalDiscount)) * 31) + Float.hashCode(this.originalPrice)) * 31;
        String str = this.orderId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.signature;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.expiration;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Discount> list = this.discountSummary;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Float f = this.feeTotal;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        List<Fee> list2 = this.fees;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setSubtotal(float f) {
        this.subtotal = f;
    }

    @NotNull
    public String toString() {
        return "SignedCart(subtotal=" + this.subtotal + ", cartItems=" + this.cartItems + ", total=" + this.total + ", taxes=" + this.taxes + ", totalDiscount=" + this.totalDiscount + ", originalPrice=" + this.originalPrice + ", orderId=" + this.orderId + ", signature=" + this.signature + ", expiration=" + this.expiration + ", discountSummary=" + this.discountSummary + ", feeTotal=" + this.feeTotal + ", fees=" + this.fees + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.subtotal);
        List<CartItemWithDiscounts> list = this.cartItems;
        dest.writeInt(list.size());
        Iterator<CartItemWithDiscounts> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeFloat(this.total);
        dest.writeFloat(this.taxes);
        dest.writeFloat(this.totalDiscount);
        dest.writeFloat(this.originalPrice);
        dest.writeString(this.orderId);
        dest.writeString(this.signature);
        dest.writeString(this.expiration);
        List<Discount> list2 = this.discountSummary;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Discount> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Float f = this.feeTotal;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        List<Fee> list3 = this.fees;
        if (list3 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list3.size());
        Iterator<Fee> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
    }
}
