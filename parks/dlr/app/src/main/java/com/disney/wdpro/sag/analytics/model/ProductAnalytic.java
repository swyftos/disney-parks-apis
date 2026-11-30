package com.disney.wdpro.sag.analytics.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001:\u0001)BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001J\u0013\u0010%\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\tHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic;", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "", "cost", "", "friendlyName", "", "quantity", "", "image", "event", "discounts", "", "Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic$DiscountAnalytic;", "<init>", "(Ljava/lang/String;FZILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSku", "()Ljava/lang/String;", "getCost", "()F", "getFriendlyName", "()Z", "getQuantity", "()I", "getImage", "getEvent", "getDiscounts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "DiscountAnalytic", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ProductAnalytic {
    public static final int $stable = 8;
    private final float cost;

    @Nullable
    private final List<DiscountAnalytic> discounts;

    @Nullable
    private final String event;
    private final boolean friendlyName;

    @Nullable
    private final String image;
    private final int quantity;

    @NotNull
    private final String sku;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/analytics/model/ProductAnalytic$DiscountAnalytic;", "", ServicesConstants.NAME, "", "shortDescription", "discountValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;F)V", "getName", "()Ljava/lang/String;", "getShortDescription", "getDiscountValue", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class DiscountAnalytic {
        public static final int $stable = 0;
        private final float discountValue;

        @NotNull
        private final String name;

        @Nullable
        private final String shortDescription;

        public DiscountAnalytic(@NotNull String str, @Nullable String str2, float f) {
            Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
            this.name = str;
            this.shortDescription = str2;
            this.discountValue = f;
        }

        public static /* synthetic */ DiscountAnalytic copy$default(DiscountAnalytic discountAnalytic, String str, String str2, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = discountAnalytic.name;
            }
            if ((i & 2) != 0) {
                str2 = discountAnalytic.shortDescription;
            }
            if ((i & 4) != 0) {
                f = discountAnalytic.discountValue;
            }
            return discountAnalytic.copy(str, str2, f);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShortDescription() {
            return this.shortDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getDiscountValue() {
            return this.discountValue;
        }

        @NotNull
        public final DiscountAnalytic copy(@NotNull String name, @Nullable String shortDescription, float discountValue) {
            Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
            return new DiscountAnalytic(name, shortDescription, discountValue);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscountAnalytic)) {
                return false;
            }
            DiscountAnalytic discountAnalytic = (DiscountAnalytic) other;
            return Intrinsics.areEqual(this.name, discountAnalytic.name) && Intrinsics.areEqual(this.shortDescription, discountAnalytic.shortDescription) && Float.compare(this.discountValue, discountAnalytic.discountValue) == 0;
        }

        public final float getDiscountValue() {
            return this.discountValue;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getShortDescription() {
            return this.shortDescription;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.shortDescription;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.discountValue);
        }

        @NotNull
        public String toString() {
            return "DiscountAnalytic(name=" + this.name + ", shortDescription=" + this.shortDescription + ", discountValue=" + this.discountValue + ")";
        }
    }

    public ProductAnalytic(@NotNull String str, float f, boolean z, int i, @Nullable String str2, @Nullable String str3, @Nullable List<DiscountAnalytic> list) {
        Intrinsics.checkNotNullParameter(str, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        this.sku = str;
        this.cost = f;
        this.friendlyName = z;
        this.quantity = i;
        this.image = str2;
        this.event = str3;
        this.discounts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductAnalytic copy$default(ProductAnalytic productAnalytic, String str, float f, boolean z, int i, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = productAnalytic.sku;
        }
        if ((i2 & 2) != 0) {
            f = productAnalytic.cost;
        }
        if ((i2 & 4) != 0) {
            z = productAnalytic.friendlyName;
        }
        if ((i2 & 8) != 0) {
            i = productAnalytic.quantity;
        }
        if ((i2 & 16) != 0) {
            str2 = productAnalytic.image;
        }
        if ((i2 & 32) != 0) {
            str3 = productAnalytic.event;
        }
        if ((i2 & 64) != 0) {
            list = productAnalytic.discounts;
        }
        String str4 = str3;
        List list2 = list;
        String str5 = str2;
        boolean z2 = z;
        return productAnalytic.copy(str, f, z2, i, str5, str4, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getCost() {
        return this.cost;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    @Nullable
    public final List<DiscountAnalytic> component7() {
        return this.discounts;
    }

    @NotNull
    public final ProductAnalytic copy(@NotNull String sku, float cost, boolean friendlyName, int quantity, @Nullable String image, @Nullable String event, @Nullable List<DiscountAnalytic> discounts) {
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        return new ProductAnalytic(sku, cost, friendlyName, quantity, image, event, discounts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductAnalytic)) {
            return false;
        }
        ProductAnalytic productAnalytic = (ProductAnalytic) other;
        return Intrinsics.areEqual(this.sku, productAnalytic.sku) && Float.compare(this.cost, productAnalytic.cost) == 0 && this.friendlyName == productAnalytic.friendlyName && this.quantity == productAnalytic.quantity && Intrinsics.areEqual(this.image, productAnalytic.image) && Intrinsics.areEqual(this.event, productAnalytic.event) && Intrinsics.areEqual(this.discounts, productAnalytic.discounts);
    }

    public final float getCost() {
        return this.cost;
    }

    @Nullable
    public final List<DiscountAnalytic> getDiscounts() {
        return this.discounts;
    }

    @Nullable
    public final String getEvent() {
        return this.event;
    }

    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        int iHashCode = ((((((this.sku.hashCode() * 31) + Float.hashCode(this.cost)) * 31) + Boolean.hashCode(this.friendlyName)) * 31) + Integer.hashCode(this.quantity)) * 31;
        String str = this.image;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.event;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<DiscountAnalytic> list = this.discounts;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductAnalytic(sku=" + this.sku + ", cost=" + this.cost + ", friendlyName=" + this.friendlyName + ", quantity=" + this.quantity + ", image=" + this.image + ", event=" + this.event + ", discounts=" + this.discounts + ")";
    }

    public /* synthetic */ ProductAnalytic(String str, float f, boolean z, int i, String str2, String str3, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, z, i, str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : list);
    }
}
