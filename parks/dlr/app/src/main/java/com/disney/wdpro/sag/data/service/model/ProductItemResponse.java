package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse;", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse$ItemResponse;", "<init>", "(Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse$ItemResponse;)V", "getItem", "()Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse$ItemResponse;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ItemResponse", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ProductItemResponse {
    public static final int $stable = 8;

    @NotNull
    private final ItemResponse item;

    public ProductItemResponse(@NotNull ItemResponse itemResponse) {
        Intrinsics.checkNotNullParameter(itemResponse, ScanAndGoApiPathConstants.PATH_ITEM);
        this.item = itemResponse;
    }

    public static /* synthetic */ ProductItemResponse copy$default(ProductItemResponse productItemResponse, ItemResponse itemResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            itemResponse = productItemResponse.item;
        }
        return productItemResponse.copy(itemResponse);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItemResponse getItem() {
        return this.item;
    }

    @NotNull
    public final ProductItemResponse copy(@NotNull ItemResponse item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        return new ProductItemResponse(item);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProductItemResponse) && Intrinsics.areEqual(this.item, ((ProductItemResponse) other).item);
    }

    @NotNull
    public final ItemResponse getItem() {
        return this.item;
    }

    public int hashCode() {
        return this.item.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductItemResponse(item=" + this.item + ")";
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003Jt\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\nHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse$ItemResponse;", "", "id", "", ServicesConstants.NAME, "cost", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "maxQuantity", "", "alcohol", "", "friendlyName", "prop65Warnings", "", "Lcom/disney/wdpro/sag/data/service/model/Prop65Warning;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getCost", "()F", "getSku", "getImage", "getMaxQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAlcohol", "()Z", "getFriendlyName", "getProp65Warnings", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZLjava/util/List;)Lcom/disney/wdpro/sag/data/service/model/ProductItemResponse$ItemResponse;", "equals", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ItemResponse {
        public static final int $stable = 8;
        private final boolean alcohol;
        private final float cost;
        private final boolean friendlyName;

        @NotNull
        private final String id;

        @Nullable
        private final String image;

        @Nullable
        private final Integer maxQuantity;

        @NotNull
        private final String name;

        @Nullable
        private final List<Prop65Warning> prop65Warnings;

        @NotNull
        private final String sku;

        public ItemResponse(@NotNull String str, @NotNull String str2, float f, @NotNull String str3, @Nullable String str4, @Nullable Integer num, boolean z, boolean z2, @Nullable List<Prop65Warning> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, ServicesConstants.NAME);
            Intrinsics.checkNotNullParameter(str3, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
            this.id = str;
            this.name = str2;
            this.cost = f;
            this.sku = str3;
            this.image = str4;
            this.maxQuantity = num;
            this.alcohol = z;
            this.friendlyName = z2;
            this.prop65Warnings = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItemResponse copy$default(ItemResponse itemResponse, String str, String str2, float f, String str3, String str4, Integer num, boolean z, boolean z2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = itemResponse.id;
            }
            if ((i & 2) != 0) {
                str2 = itemResponse.name;
            }
            if ((i & 4) != 0) {
                f = itemResponse.cost;
            }
            if ((i & 8) != 0) {
                str3 = itemResponse.sku;
            }
            if ((i & 16) != 0) {
                str4 = itemResponse.image;
            }
            if ((i & 32) != 0) {
                num = itemResponse.maxQuantity;
            }
            if ((i & 64) != 0) {
                z = itemResponse.alcohol;
            }
            if ((i & 128) != 0) {
                z2 = itemResponse.friendlyName;
            }
            if ((i & 256) != 0) {
                list = itemResponse.prop65Warnings;
            }
            boolean z3 = z2;
            List list2 = list;
            Integer num2 = num;
            boolean z4 = z;
            String str5 = str4;
            float f2 = f;
            return itemResponse.copy(str, str2, f2, str3, str5, num2, z4, z3, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getCost() {
            return this.cost;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSku() {
            return this.sku;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getMaxQuantity() {
            return this.maxQuantity;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getAlcohol() {
            return this.alcohol;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getFriendlyName() {
            return this.friendlyName;
        }

        @Nullable
        public final List<Prop65Warning> component9() {
            return this.prop65Warnings;
        }

        @NotNull
        public final ItemResponse copy(@NotNull String id, @NotNull String name, float cost, @NotNull String sku, @Nullable String image, @Nullable Integer maxQuantity, boolean alcohol, boolean friendlyName, @Nullable List<Prop65Warning> prop65Warnings) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
            Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
            return new ItemResponse(id, name, cost, sku, image, maxQuantity, alcohol, friendlyName, prop65Warnings);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemResponse)) {
                return false;
            }
            ItemResponse itemResponse = (ItemResponse) other;
            return Intrinsics.areEqual(this.id, itemResponse.id) && Intrinsics.areEqual(this.name, itemResponse.name) && Float.compare(this.cost, itemResponse.cost) == 0 && Intrinsics.areEqual(this.sku, itemResponse.sku) && Intrinsics.areEqual(this.image, itemResponse.image) && Intrinsics.areEqual(this.maxQuantity, itemResponse.maxQuantity) && this.alcohol == itemResponse.alcohol && this.friendlyName == itemResponse.friendlyName && Intrinsics.areEqual(this.prop65Warnings, itemResponse.prop65Warnings);
        }

        public final boolean getAlcohol() {
            return this.alcohol;
        }

        public final float getCost() {
            return this.cost;
        }

        public final boolean getFriendlyName() {
            return this.friendlyName;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getImage() {
            return this.image;
        }

        @Nullable
        public final Integer getMaxQuantity() {
            return this.maxQuantity;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final List<Prop65Warning> getProp65Warnings() {
            return this.prop65Warnings;
        }

        @NotNull
        public final String getSku() {
            return this.sku;
        }

        public int hashCode() {
            int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.cost)) * 31) + this.sku.hashCode()) * 31;
            String str = this.image;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.maxQuantity;
            int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.alcohol)) * 31) + Boolean.hashCode(this.friendlyName)) * 31;
            List<Prop65Warning> list = this.prop65Warnings;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ItemResponse(id=" + this.id + ", name=" + this.name + ", cost=" + this.cost + ", sku=" + this.sku + ", image=" + this.image + ", maxQuantity=" + this.maxQuantity + ", alcohol=" + this.alcohol + ", friendlyName=" + this.friendlyName + ", prop65Warnings=" + this.prop65Warnings + ")";
        }

        public /* synthetic */ ItemResponse(String str, String str2, float f, String str3, String str4, Integer num, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, f, str3, str4, (i & 32) != 0 ? null : num, z, z2, list);
        }
    }
}
