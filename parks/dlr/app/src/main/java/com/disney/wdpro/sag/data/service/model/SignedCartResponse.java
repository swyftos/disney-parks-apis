package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.Fee;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0005HÆ\u0003J\u009e\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019¨\u0006;"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "", "subtotal", "", "items", "", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "total", "taxes", "totalDiscount", "originalPrice", "orderId", "", "signature", "expiration", "discountSummary", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "feeTotal", "fees", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "<init>", "(FLjava/util/List;FFFFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/util/List;)V", "getSubtotal", "()F", "getItems", "()Ljava/util/List;", "getTotal", "getTaxes", "getTotalDiscount", "getOriginalPrice", "getOrderId", "()Ljava/lang/String;", "getSignature", "getExpiration", "getDiscountSummary", "getFeeTotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getFees", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(FLjava/util/List;FFFFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/util/List;)Lcom/disney/wdpro/sag/data/service/model/SignedCartResponse;", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SignedCartResponse {
    public static final int $stable = 8;

    @NotNull
    private final List<CartItemWithDiscounts.DiscountResponse> discountSummary;

    @NotNull
    private final String expiration;

    @Nullable
    private final Float feeTotal;

    @Nullable
    private final List<Fee> fees;

    @NotNull
    private final List<CartItemWithDiscounts> items;

    @Nullable
    private final String orderId;
    private final float originalPrice;

    @NotNull
    private final String signature;
    private final float subtotal;
    private final float taxes;
    private final float total;
    private final float totalDiscount;

    public SignedCartResponse(float f, @NotNull List<CartItemWithDiscounts> list, float f2, float f3, float f4, float f5, @Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull List<CartItemWithDiscounts.DiscountResponse> list2, @Nullable Float f6, @Nullable List<Fee> list3) {
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(str2, "signature");
        Intrinsics.checkNotNullParameter(str3, "expiration");
        Intrinsics.checkNotNullParameter(list2, "discountSummary");
        this.subtotal = f;
        this.items = list;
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
    public static /* synthetic */ SignedCartResponse copy$default(SignedCartResponse signedCartResponse, float f, List list, float f2, float f3, float f4, float f5, String str, String str2, String str3, List list2, Float f6, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = signedCartResponse.subtotal;
        }
        if ((i & 2) != 0) {
            list = signedCartResponse.items;
        }
        if ((i & 4) != 0) {
            f2 = signedCartResponse.total;
        }
        if ((i & 8) != 0) {
            f3 = signedCartResponse.taxes;
        }
        if ((i & 16) != 0) {
            f4 = signedCartResponse.totalDiscount;
        }
        if ((i & 32) != 0) {
            f5 = signedCartResponse.originalPrice;
        }
        if ((i & 64) != 0) {
            str = signedCartResponse.orderId;
        }
        if ((i & 128) != 0) {
            str2 = signedCartResponse.signature;
        }
        if ((i & 256) != 0) {
            str3 = signedCartResponse.expiration;
        }
        if ((i & 512) != 0) {
            list2 = signedCartResponse.discountSummary;
        }
        if ((i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            f6 = signedCartResponse.feeTotal;
        }
        if ((i & 2048) != 0) {
            list3 = signedCartResponse.fees;
        }
        Float f7 = f6;
        List list4 = list3;
        String str4 = str3;
        List list5 = list2;
        String str5 = str;
        String str6 = str2;
        float f8 = f4;
        float f9 = f5;
        return signedCartResponse.copy(f, list, f2, f3, f8, f9, str5, str6, str4, list5, f7, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final List<CartItemWithDiscounts.DiscountResponse> component10() {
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
        return this.items;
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

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExpiration() {
        return this.expiration;
    }

    @NotNull
    public final SignedCartResponse copy(float subtotal, @NotNull List<CartItemWithDiscounts> items, float total, float taxes, float totalDiscount, float originalPrice, @Nullable String orderId, @NotNull String signature, @NotNull String expiration, @NotNull List<CartItemWithDiscounts.DiscountResponse> discountSummary, @Nullable Float feeTotal, @Nullable List<Fee> fees) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(expiration, "expiration");
        Intrinsics.checkNotNullParameter(discountSummary, "discountSummary");
        return new SignedCartResponse(subtotal, items, total, taxes, totalDiscount, originalPrice, orderId, signature, expiration, discountSummary, feeTotal, fees);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignedCartResponse)) {
            return false;
        }
        SignedCartResponse signedCartResponse = (SignedCartResponse) other;
        return Float.compare(this.subtotal, signedCartResponse.subtotal) == 0 && Intrinsics.areEqual(this.items, signedCartResponse.items) && Float.compare(this.total, signedCartResponse.total) == 0 && Float.compare(this.taxes, signedCartResponse.taxes) == 0 && Float.compare(this.totalDiscount, signedCartResponse.totalDiscount) == 0 && Float.compare(this.originalPrice, signedCartResponse.originalPrice) == 0 && Intrinsics.areEqual(this.orderId, signedCartResponse.orderId) && Intrinsics.areEqual(this.signature, signedCartResponse.signature) && Intrinsics.areEqual(this.expiration, signedCartResponse.expiration) && Intrinsics.areEqual(this.discountSummary, signedCartResponse.discountSummary) && Intrinsics.areEqual(this.feeTotal, signedCartResponse.feeTotal) && Intrinsics.areEqual(this.fees, signedCartResponse.fees);
    }

    @NotNull
    public final List<CartItemWithDiscounts.DiscountResponse> getDiscountSummary() {
        return this.discountSummary;
    }

    @NotNull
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

    @NotNull
    public final List<CartItemWithDiscounts> getItems() {
        return this.items;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    public final float getOriginalPrice() {
        return this.originalPrice;
    }

    @NotNull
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
        int iHashCode = ((((((((((Float.hashCode(this.subtotal) * 31) + this.items.hashCode()) * 31) + Float.hashCode(this.total)) * 31) + Float.hashCode(this.taxes)) * 31) + Float.hashCode(this.totalDiscount)) * 31) + Float.hashCode(this.originalPrice)) * 31;
        String str = this.orderId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.signature.hashCode()) * 31) + this.expiration.hashCode()) * 31) + this.discountSummary.hashCode()) * 31;
        Float f = this.feeTotal;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        List<Fee> list = this.fees;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SignedCartResponse(subtotal=" + this.subtotal + ", items=" + this.items + ", total=" + this.total + ", taxes=" + this.taxes + ", totalDiscount=" + this.totalDiscount + ", originalPrice=" + this.originalPrice + ", orderId=" + this.orderId + ", signature=" + this.signature + ", expiration=" + this.expiration + ", discountSummary=" + this.discountSummary + ", feeTotal=" + this.feeTotal + ", fees=" + this.fees + ")";
    }

    public /* synthetic */ SignedCartResponse(float f, List list, float f2, float f3, float f4, float f5, String str, String str2, String str3, List list2, Float f6, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, list, f2, (i & 8) != 0 ? 0.0f : f3, f4, f5, str, str2, str3, list2, f6, list3);
    }
}
