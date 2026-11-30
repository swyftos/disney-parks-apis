package com.disney.wdpro.sag.product_price.components;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0088\u0001\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b1\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b2\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b3\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b4\u0010\u0013R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b5\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010\u001f¨\u00068"}, d2 = {"Lcom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogModel;", "", "", "productName", "productImage", "", "productPrice", "productSku", "mmcDescription", "mmcCta", "mmcCtaIcon", "mmcIcon", "mmcDisclaimer", "mmcCloseIcon", "Lpp/h;", "ctaButtonType", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpp/h;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()F", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Lpp/h;", "copy", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpp/h;)Lcom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogModel;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductName", "getProductImage", "F", "getProductPrice", "getProductSku", "getMmcDescription", "getMmcCta", "getMmcCtaIcon", "getMmcIcon", "getMmcDisclaimer", "getMmcCloseIcon", "Lpp/h;", "getCtaButtonType", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ProductPriceBottomDialogModel {
    public static final int $stable = 0;

    @NotNull
    private final pp.h ctaButtonType;

    @NotNull
    private final String mmcCloseIcon;

    @NotNull
    private final String mmcCta;

    @Nullable
    private final String mmcCtaIcon;

    @Nullable
    private final String mmcDescription;

    @Nullable
    private final String mmcDisclaimer;

    @Nullable
    private final String mmcIcon;

    @Nullable
    private final String productImage;

    @NotNull
    private final String productName;
    private final float productPrice;

    @NotNull
    private final String productSku;

    public ProductPriceBottomDialogModel() {
        this(null, null, 0.0f, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ ProductPriceBottomDialogModel copy$default(ProductPriceBottomDialogModel productPriceBottomDialogModel, String str, String str2, float f, String str3, String str4, String str5, String str6, String str7, String str8, String str9, pp.h hVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productPriceBottomDialogModel.productName;
        }
        if ((i & 2) != 0) {
            str2 = productPriceBottomDialogModel.productImage;
        }
        if ((i & 4) != 0) {
            f = productPriceBottomDialogModel.productPrice;
        }
        if ((i & 8) != 0) {
            str3 = productPriceBottomDialogModel.productSku;
        }
        if ((i & 16) != 0) {
            str4 = productPriceBottomDialogModel.mmcDescription;
        }
        if ((i & 32) != 0) {
            str5 = productPriceBottomDialogModel.mmcCta;
        }
        if ((i & 64) != 0) {
            str6 = productPriceBottomDialogModel.mmcCtaIcon;
        }
        if ((i & 128) != 0) {
            str7 = productPriceBottomDialogModel.mmcIcon;
        }
        if ((i & 256) != 0) {
            str8 = productPriceBottomDialogModel.mmcDisclaimer;
        }
        if ((i & 512) != 0) {
            str9 = productPriceBottomDialogModel.mmcCloseIcon;
        }
        if ((i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            hVar = productPriceBottomDialogModel.ctaButtonType;
        }
        String str10 = str9;
        pp.h hVar2 = hVar;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        String str15 = str4;
        float f2 = f;
        return productPriceBottomDialogModel.copy(str, str2, f2, str3, str15, str13, str14, str11, str12, str10, hVar2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMmcCloseIcon() {
        return this.mmcCloseIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final pp.h getCtaButtonType() {
        return this.ctaButtonType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductImage() {
        return this.productImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getProductPrice() {
        return this.productPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductSku() {
        return this.productSku;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMmcDescription() {
        return this.mmcDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMmcCta() {
        return this.mmcCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMmcCtaIcon() {
        return this.mmcCtaIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMmcIcon() {
        return this.mmcIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMmcDisclaimer() {
        return this.mmcDisclaimer;
    }

    @NotNull
    public final ProductPriceBottomDialogModel copy(@NotNull String productName, @Nullable String productImage, float productPrice, @NotNull String productSku, @Nullable String mmcDescription, @NotNull String mmcCta, @Nullable String mmcCtaIcon, @Nullable String mmcIcon, @Nullable String mmcDisclaimer, @NotNull String mmcCloseIcon, @NotNull pp.h ctaButtonType) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(productSku, "productSku");
        Intrinsics.checkNotNullParameter(mmcCta, "mmcCta");
        Intrinsics.checkNotNullParameter(mmcCloseIcon, "mmcCloseIcon");
        Intrinsics.checkNotNullParameter(ctaButtonType, "ctaButtonType");
        return new ProductPriceBottomDialogModel(productName, productImage, productPrice, productSku, mmcDescription, mmcCta, mmcCtaIcon, mmcIcon, mmcDisclaimer, mmcCloseIcon, ctaButtonType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductPriceBottomDialogModel)) {
            return false;
        }
        ProductPriceBottomDialogModel productPriceBottomDialogModel = (ProductPriceBottomDialogModel) other;
        return Intrinsics.areEqual(this.productName, productPriceBottomDialogModel.productName) && Intrinsics.areEqual(this.productImage, productPriceBottomDialogModel.productImage) && Float.compare(this.productPrice, productPriceBottomDialogModel.productPrice) == 0 && Intrinsics.areEqual(this.productSku, productPriceBottomDialogModel.productSku) && Intrinsics.areEqual(this.mmcDescription, productPriceBottomDialogModel.mmcDescription) && Intrinsics.areEqual(this.mmcCta, productPriceBottomDialogModel.mmcCta) && Intrinsics.areEqual(this.mmcCtaIcon, productPriceBottomDialogModel.mmcCtaIcon) && Intrinsics.areEqual(this.mmcIcon, productPriceBottomDialogModel.mmcIcon) && Intrinsics.areEqual(this.mmcDisclaimer, productPriceBottomDialogModel.mmcDisclaimer) && Intrinsics.areEqual(this.mmcCloseIcon, productPriceBottomDialogModel.mmcCloseIcon) && this.ctaButtonType == productPriceBottomDialogModel.ctaButtonType;
    }

    @NotNull
    public final pp.h getCtaButtonType() {
        return this.ctaButtonType;
    }

    @NotNull
    public final String getMmcCloseIcon() {
        return this.mmcCloseIcon;
    }

    @NotNull
    public final String getMmcCta() {
        return this.mmcCta;
    }

    @Nullable
    public final String getMmcCtaIcon() {
        return this.mmcCtaIcon;
    }

    @Nullable
    public final String getMmcDescription() {
        return this.mmcDescription;
    }

    @Nullable
    public final String getMmcDisclaimer() {
        return this.mmcDisclaimer;
    }

    @Nullable
    public final String getMmcIcon() {
        return this.mmcIcon;
    }

    @Nullable
    public final String getProductImage() {
        return this.productImage;
    }

    @NotNull
    public final String getProductName() {
        return this.productName;
    }

    public final float getProductPrice() {
        return this.productPrice;
    }

    @NotNull
    public final String getProductSku() {
        return this.productSku;
    }

    public int hashCode() {
        int iHashCode = this.productName.hashCode() * 31;
        String str = this.productImage;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.productPrice)) * 31) + this.productSku.hashCode()) * 31;
        String str2 = this.mmcDescription;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.mmcCta.hashCode()) * 31;
        String str3 = this.mmcCtaIcon;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mmcIcon;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mmcDisclaimer;
        return ((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.mmcCloseIcon.hashCode()) * 31) + this.ctaButtonType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductPriceBottomDialogModel(productName=" + this.productName + ", productImage=" + this.productImage + ", productPrice=" + this.productPrice + ", productSku=" + this.productSku + ", mmcDescription=" + this.mmcDescription + ", mmcCta=" + this.mmcCta + ", mmcCtaIcon=" + this.mmcCtaIcon + ", mmcIcon=" + this.mmcIcon + ", mmcDisclaimer=" + this.mmcDisclaimer + ", mmcCloseIcon=" + this.mmcCloseIcon + ", ctaButtonType=" + this.ctaButtonType + ")";
    }

    public ProductPriceBottomDialogModel(@NotNull String str, @Nullable String str2, float f, @NotNull String str3, @Nullable String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull String str9, @NotNull pp.h hVar) {
        Intrinsics.checkNotNullParameter(str, "productName");
        Intrinsics.checkNotNullParameter(str3, "productSku");
        Intrinsics.checkNotNullParameter(str5, "mmcCta");
        Intrinsics.checkNotNullParameter(str9, "mmcCloseIcon");
        Intrinsics.checkNotNullParameter(hVar, "ctaButtonType");
        this.productName = str;
        this.productImage = str2;
        this.productPrice = f;
        this.productSku = str3;
        this.mmcDescription = str4;
        this.mmcCta = str5;
        this.mmcCtaIcon = str6;
        this.mmcIcon = str7;
        this.mmcDisclaimer = str8;
        this.mmcCloseIcon = str9;
        this.ctaButtonType = hVar;
    }

    public /* synthetic */ ProductPriceBottomDialogModel(String str, String str2, float f, String str3, String str4, String str5, String str6, String str7, String str8, String str9, pp.h hVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? PeptasiaIconsKt.MOBILE_CHECKOUT : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? PeptasiaIconsKt.CLOSE_ICON : str9, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? pp.h.Primary : hVar);
    }
}
