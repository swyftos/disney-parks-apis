package com.disney.wdpro.sag.bag.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0080\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\nHÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00064"}, d2 = {"Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;", "", ServicesConstants.NAME, "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "cost", "", "total", "quantity", "", "maxQuantity", "maxQuantityReachedMessage", "discounts", "", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "contentDescriptionForProductSku", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getSku", "getImage", "getCost", "()F", "getTotal", "getQuantity", "()I", "getMaxQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxQuantityReachedMessage", "getDiscounts", "()Ljava/util/List;", "getContentDescriptionForProductSku", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;", "equals", "", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MobileCheckoutBagItemModel {
    public static final int $stable = 8;

    @NotNull
    private final String contentDescriptionForProductSku;
    private final float cost;

    @Nullable
    private final List<CartItemWithDiscounts.DiscountResponse> discounts;

    @Nullable
    private final String image;

    @Nullable
    private final Integer maxQuantity;

    @Nullable
    private final String maxQuantityReachedMessage;

    @NotNull
    private final String name;
    private final int quantity;

    @NotNull
    private final String sku;
    private final float total;

    public MobileCheckoutBagItemModel(@NotNull String str, @NotNull String str2, @Nullable String str3, float f, float f2, int i, @Nullable Integer num, @Nullable String str4, @Nullable List<CartItemWithDiscounts.DiscountResponse> list, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str2, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(str5, "contentDescriptionForProductSku");
        this.name = str;
        this.sku = str2;
        this.image = str3;
        this.cost = f;
        this.total = f2;
        this.quantity = i;
        this.maxQuantity = num;
        this.maxQuantityReachedMessage = str4;
        this.discounts = list;
        this.contentDescriptionForProductSku = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileCheckoutBagItemModel copy$default(MobileCheckoutBagItemModel mobileCheckoutBagItemModel, String str, String str2, String str3, float f, float f2, int i, Integer num, String str4, List list, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mobileCheckoutBagItemModel.name;
        }
        if ((i2 & 2) != 0) {
            str2 = mobileCheckoutBagItemModel.sku;
        }
        if ((i2 & 4) != 0) {
            str3 = mobileCheckoutBagItemModel.image;
        }
        if ((i2 & 8) != 0) {
            f = mobileCheckoutBagItemModel.cost;
        }
        if ((i2 & 16) != 0) {
            f2 = mobileCheckoutBagItemModel.total;
        }
        if ((i2 & 32) != 0) {
            i = mobileCheckoutBagItemModel.quantity;
        }
        if ((i2 & 64) != 0) {
            num = mobileCheckoutBagItemModel.maxQuantity;
        }
        if ((i2 & 128) != 0) {
            str4 = mobileCheckoutBagItemModel.maxQuantityReachedMessage;
        }
        if ((i2 & 256) != 0) {
            list = mobileCheckoutBagItemModel.discounts;
        }
        if ((i2 & 512) != 0) {
            str5 = mobileCheckoutBagItemModel.contentDescriptionForProductSku;
        }
        List list2 = list;
        String str6 = str5;
        Integer num2 = num;
        String str7 = str4;
        float f3 = f2;
        int i3 = i;
        return mobileCheckoutBagItemModel.copy(str, str2, str3, f, f3, i3, num2, str7, list2, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getContentDescriptionForProductSku() {
        return this.contentDescriptionForProductSku;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getCost() {
        return this.cost;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMaxQuantityReachedMessage() {
        return this.maxQuantityReachedMessage;
    }

    @Nullable
    public final List<CartItemWithDiscounts.DiscountResponse> component9() {
        return this.discounts;
    }

    @NotNull
    public final MobileCheckoutBagItemModel copy(@NotNull String name, @NotNull String sku, @Nullable String image, float cost, float total, int quantity, @Nullable Integer maxQuantity, @Nullable String maxQuantityReachedMessage, @Nullable List<CartItemWithDiscounts.DiscountResponse> discounts, @NotNull String contentDescriptionForProductSku) {
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(contentDescriptionForProductSku, "contentDescriptionForProductSku");
        return new MobileCheckoutBagItemModel(name, sku, image, cost, total, quantity, maxQuantity, maxQuantityReachedMessage, discounts, contentDescriptionForProductSku);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileCheckoutBagItemModel)) {
            return false;
        }
        MobileCheckoutBagItemModel mobileCheckoutBagItemModel = (MobileCheckoutBagItemModel) other;
        return Intrinsics.areEqual(this.name, mobileCheckoutBagItemModel.name) && Intrinsics.areEqual(this.sku, mobileCheckoutBagItemModel.sku) && Intrinsics.areEqual(this.image, mobileCheckoutBagItemModel.image) && Float.compare(this.cost, mobileCheckoutBagItemModel.cost) == 0 && Float.compare(this.total, mobileCheckoutBagItemModel.total) == 0 && this.quantity == mobileCheckoutBagItemModel.quantity && Intrinsics.areEqual(this.maxQuantity, mobileCheckoutBagItemModel.maxQuantity) && Intrinsics.areEqual(this.maxQuantityReachedMessage, mobileCheckoutBagItemModel.maxQuantityReachedMessage) && Intrinsics.areEqual(this.discounts, mobileCheckoutBagItemModel.discounts) && Intrinsics.areEqual(this.contentDescriptionForProductSku, mobileCheckoutBagItemModel.contentDescriptionForProductSku);
    }

    @NotNull
    public final String getContentDescriptionForProductSku() {
        return this.contentDescriptionForProductSku;
    }

    public final float getCost() {
        return this.cost;
    }

    @Nullable
    public final List<CartItemWithDiscounts.DiscountResponse> getDiscounts() {
        return this.discounts;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @Nullable
    public final String getMaxQuantityReachedMessage() {
        return this.maxQuantityReachedMessage;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.sku.hashCode()) * 31;
        String str = this.image;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.cost)) * 31) + Float.hashCode(this.total)) * 31) + Integer.hashCode(this.quantity)) * 31;
        Integer num = this.maxQuantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.maxQuantityReachedMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CartItemWithDiscounts.DiscountResponse> list = this.discounts;
        return ((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.contentDescriptionForProductSku.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileCheckoutBagItemModel(name=" + this.name + ", sku=" + this.sku + ", image=" + this.image + ", cost=" + this.cost + ", total=" + this.total + ", quantity=" + this.quantity + ", maxQuantity=" + this.maxQuantity + ", maxQuantityReachedMessage=" + this.maxQuantityReachedMessage + ", discounts=" + this.discounts + ", contentDescriptionForProductSku=" + this.contentDescriptionForProductSku + ")";
    }

    public /* synthetic */ MobileCheckoutBagItemModel(String str, String str2, String str3, float f, float f2, int i, Integer num, String str4, List list, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, f, f2, i, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : str4, list, str5);
    }
}
