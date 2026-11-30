package com.disney.wdpro.commercecheckout.ui.model;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0011Jt\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u0011J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b-\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b.\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b/\u0010\u0013R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u0011R\u0014\u00102\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00100¨\u00063"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "productIcon", "productTitle", "productDescription", "newPriceTitle", CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE, "newPriceDescription", "oldPriceTitle", CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE, "oldPriceDescription", "", "sortingOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductIcon", "getProductTitle", "getProductDescription", "getNewPriceTitle", "getNewPrice", "getNewPriceDescription", "getOldPriceTitle", "getOldPrice", "getOldPriceDescription", "I", "getSortingOrder", "viewType", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class KPricingModalItem implements g {

    @NotNull
    private final String newPrice;

    @NotNull
    private final String newPriceDescription;

    @NotNull
    private final String newPriceTitle;

    @NotNull
    private final String oldPrice;

    @NotNull
    private final String oldPriceDescription;

    @NotNull
    private final String oldPriceTitle;

    @NotNull
    private final String productDescription;

    @NotNull
    private final String productIcon;

    @NotNull
    private final String productTitle;
    private final int sortingOrder;
    private final int viewType;

    public KPricingModalItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, int i) {
        Intrinsics.checkNotNullParameter(str, "productIcon");
        Intrinsics.checkNotNullParameter(str2, "productTitle");
        Intrinsics.checkNotNullParameter(str3, "productDescription");
        Intrinsics.checkNotNullParameter(str4, "newPriceTitle");
        Intrinsics.checkNotNullParameter(str5, CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE);
        Intrinsics.checkNotNullParameter(str6, "newPriceDescription");
        Intrinsics.checkNotNullParameter(str7, "oldPriceTitle");
        Intrinsics.checkNotNullParameter(str8, CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE);
        Intrinsics.checkNotNullParameter(str9, "oldPriceDescription");
        this.productIcon = str;
        this.productTitle = str2;
        this.productDescription = str3;
        this.newPriceTitle = str4;
        this.newPrice = str5;
        this.newPriceDescription = str6;
        this.oldPriceTitle = str7;
        this.oldPrice = str8;
        this.oldPriceDescription = str9;
        this.sortingOrder = i;
        this.viewType = 7;
    }

    public static /* synthetic */ KPricingModalItem copy$default(KPricingModalItem kPricingModalItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = kPricingModalItem.productIcon;
        }
        if ((i2 & 2) != 0) {
            str2 = kPricingModalItem.productTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = kPricingModalItem.productDescription;
        }
        if ((i2 & 8) != 0) {
            str4 = kPricingModalItem.newPriceTitle;
        }
        if ((i2 & 16) != 0) {
            str5 = kPricingModalItem.newPrice;
        }
        if ((i2 & 32) != 0) {
            str6 = kPricingModalItem.newPriceDescription;
        }
        if ((i2 & 64) != 0) {
            str7 = kPricingModalItem.oldPriceTitle;
        }
        if ((i2 & Uuid.SIZE_BITS) != 0) {
            str8 = kPricingModalItem.oldPrice;
        }
        if ((i2 & 256) != 0) {
            str9 = kPricingModalItem.oldPriceDescription;
        }
        if ((i2 & 512) != 0) {
            i = kPricingModalItem.sortingOrder;
        }
        String str10 = str9;
        int i3 = i;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        return kPricingModalItem.copy(str, str2, str3, str4, str13, str14, str11, str12, str10, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductIcon() {
        return this.productIcon;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSortingOrder() {
        return this.sortingOrder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductTitle() {
        return this.productTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNewPriceTitle() {
        return this.newPriceTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNewPrice() {
        return this.newPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNewPriceDescription() {
        return this.newPriceDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOldPriceTitle() {
        return this.oldPriceTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOldPrice() {
        return this.oldPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOldPriceDescription() {
        return this.oldPriceDescription;
    }

    @NotNull
    public final KPricingModalItem copy(@NotNull String productIcon, @NotNull String productTitle, @NotNull String productDescription, @NotNull String newPriceTitle, @NotNull String newPrice, @NotNull String newPriceDescription, @NotNull String oldPriceTitle, @NotNull String oldPrice, @NotNull String oldPriceDescription, int sortingOrder) {
        Intrinsics.checkNotNullParameter(productIcon, "productIcon");
        Intrinsics.checkNotNullParameter(productTitle, "productTitle");
        Intrinsics.checkNotNullParameter(productDescription, "productDescription");
        Intrinsics.checkNotNullParameter(newPriceTitle, "newPriceTitle");
        Intrinsics.checkNotNullParameter(newPrice, CouchbaseResourceConstants.PRICING_MODAL_NEW_PRICE);
        Intrinsics.checkNotNullParameter(newPriceDescription, "newPriceDescription");
        Intrinsics.checkNotNullParameter(oldPriceTitle, "oldPriceTitle");
        Intrinsics.checkNotNullParameter(oldPrice, CouchbaseResourceConstants.PRICING_MODAL_OLD_PRICE);
        Intrinsics.checkNotNullParameter(oldPriceDescription, "oldPriceDescription");
        return new KPricingModalItem(productIcon, productTitle, productDescription, newPriceTitle, newPrice, newPriceDescription, oldPriceTitle, oldPrice, oldPriceDescription, sortingOrder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KPricingModalItem)) {
            return false;
        }
        KPricingModalItem kPricingModalItem = (KPricingModalItem) other;
        return Intrinsics.areEqual(this.productIcon, kPricingModalItem.productIcon) && Intrinsics.areEqual(this.productTitle, kPricingModalItem.productTitle) && Intrinsics.areEqual(this.productDescription, kPricingModalItem.productDescription) && Intrinsics.areEqual(this.newPriceTitle, kPricingModalItem.newPriceTitle) && Intrinsics.areEqual(this.newPrice, kPricingModalItem.newPrice) && Intrinsics.areEqual(this.newPriceDescription, kPricingModalItem.newPriceDescription) && Intrinsics.areEqual(this.oldPriceTitle, kPricingModalItem.oldPriceTitle) && Intrinsics.areEqual(this.oldPrice, kPricingModalItem.oldPrice) && Intrinsics.areEqual(this.oldPriceDescription, kPricingModalItem.oldPriceDescription) && this.sortingOrder == kPricingModalItem.sortingOrder;
    }

    @NotNull
    public final String getNewPrice() {
        return this.newPrice;
    }

    @NotNull
    public final String getNewPriceDescription() {
        return this.newPriceDescription;
    }

    @NotNull
    public final String getNewPriceTitle() {
        return this.newPriceTitle;
    }

    @NotNull
    public final String getOldPrice() {
        return this.oldPrice;
    }

    @NotNull
    public final String getOldPriceDescription() {
        return this.oldPriceDescription;
    }

    @NotNull
    public final String getOldPriceTitle() {
        return this.oldPriceTitle;
    }

    @NotNull
    public final String getProductDescription() {
        return this.productDescription;
    }

    @NotNull
    public final String getProductIcon() {
        return this.productIcon;
    }

    @NotNull
    public final String getProductTitle() {
        return this.productTitle;
    }

    public final int getSortingOrder() {
        return this.sortingOrder;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return (((((((((((((((((this.productIcon.hashCode() * 31) + this.productTitle.hashCode()) * 31) + this.productDescription.hashCode()) * 31) + this.newPriceTitle.hashCode()) * 31) + this.newPrice.hashCode()) * 31) + this.newPriceDescription.hashCode()) * 31) + this.oldPriceTitle.hashCode()) * 31) + this.oldPrice.hashCode()) * 31) + this.oldPriceDescription.hashCode()) * 31) + Integer.hashCode(this.sortingOrder);
    }

    @NotNull
    public String toString() {
        return "KPricingModalItem(productIcon=" + this.productIcon + ", productTitle=" + this.productTitle + ", productDescription=" + this.productDescription + ", newPriceTitle=" + this.newPriceTitle + ", newPrice=" + this.newPrice + ", newPriceDescription=" + this.newPriceDescription + ", oldPriceTitle=" + this.oldPriceTitle + ", oldPrice=" + this.oldPrice + ", oldPriceDescription=" + this.oldPriceDescription + ", sortingOrder=" + this.sortingOrder + ")";
    }
}
