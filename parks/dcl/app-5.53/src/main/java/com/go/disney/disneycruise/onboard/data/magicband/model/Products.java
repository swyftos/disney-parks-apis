package com.go.disney.disneycruise.onboard.data.magicband.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Products.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0006\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u00067"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/model/Products;", "", "productType", "", "productName", "productState", "isPrimaryBand", "", "inViewBandImage", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/InViewBandImage;", "backgroundBandImage", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/BackgroundBandImage;", "xBandId", "visualId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/onboard/data/magicband/model/InViewBandImage;Lcom/go/disney/disneycruise/onboard/data/magicband/model/BackgroundBandImage;Ljava/lang/String;Ljava/lang/String;)V", "getProductType", "()Ljava/lang/String;", "setProductType", "(Ljava/lang/String;)V", "getProductName", "setProductName", "getProductState", "setProductState", "()Ljava/lang/Boolean;", "setPrimaryBand", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getInViewBandImage", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/InViewBandImage;", "setInViewBandImage", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/InViewBandImage;)V", "getBackgroundBandImage", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/BackgroundBandImage;", "setBackgroundBandImage", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/BackgroundBandImage;)V", "getXBandId", "setXBandId", "getVisualId", "setVisualId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/onboard/data/magicband/model/InViewBandImage;Lcom/go/disney/disneycruise/onboard/data/magicband/model/BackgroundBandImage;Ljava/lang/String;Ljava/lang/String;)Lcom/go/disney/disneycruise/onboard/data/magicband/model/Products;", "equals", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Products {
    private BackgroundBandImage backgroundBandImage;
    private InViewBandImage inViewBandImage;
    private Boolean isPrimaryBand;
    private String productName;
    private String productState;
    private String productType;
    private String visualId;
    private String xBandId;

    public Products() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ Products copy$default(Products products, String str, String str2, String str3, Boolean bool, InViewBandImage inViewBandImage, BackgroundBandImage backgroundBandImage, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = products.productType;
        }
        if ((i & 2) != 0) {
            str2 = products.productName;
        }
        if ((i & 4) != 0) {
            str3 = products.productState;
        }
        if ((i & 8) != 0) {
            bool = products.isPrimaryBand;
        }
        if ((i & 16) != 0) {
            inViewBandImage = products.inViewBandImage;
        }
        if ((i & 32) != 0) {
            backgroundBandImage = products.backgroundBandImage;
        }
        if ((i & 64) != 0) {
            str4 = products.xBandId;
        }
        if ((i & 128) != 0) {
            str5 = products.visualId;
        }
        String str6 = str4;
        String str7 = str5;
        InViewBandImage inViewBandImage2 = inViewBandImage;
        BackgroundBandImage backgroundBandImage2 = backgroundBandImage;
        return products.copy(str, str2, str3, bool, inViewBandImage2, backgroundBandImage2, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductState() {
        return this.productState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsPrimaryBand() {
        return this.isPrimaryBand;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InViewBandImage getInViewBandImage() {
        return this.inViewBandImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BackgroundBandImage getBackgroundBandImage() {
        return this.backgroundBandImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getXBandId() {
        return this.xBandId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVisualId() {
        return this.visualId;
    }

    public final Products copy(String productType, String productName, String productState, Boolean isPrimaryBand, InViewBandImage inViewBandImage, BackgroundBandImage backgroundBandImage, String xBandId, String visualId) {
        return new Products(productType, productName, productState, isPrimaryBand, inViewBandImage, backgroundBandImage, xBandId, visualId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Products)) {
            return false;
        }
        Products products = (Products) other;
        return Intrinsics.areEqual(this.productType, products.productType) && Intrinsics.areEqual(this.productName, products.productName) && Intrinsics.areEqual(this.productState, products.productState) && Intrinsics.areEqual(this.isPrimaryBand, products.isPrimaryBand) && Intrinsics.areEqual(this.inViewBandImage, products.inViewBandImage) && Intrinsics.areEqual(this.backgroundBandImage, products.backgroundBandImage) && Intrinsics.areEqual(this.xBandId, products.xBandId) && Intrinsics.areEqual(this.visualId, products.visualId);
    }

    public int hashCode() {
        String str = this.productType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productState;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isPrimaryBand;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        InViewBandImage inViewBandImage = this.inViewBandImage;
        int iHashCode5 = (iHashCode4 + (inViewBandImage == null ? 0 : inViewBandImage.hashCode())) * 31;
        BackgroundBandImage backgroundBandImage = this.backgroundBandImage;
        int iHashCode6 = (iHashCode5 + (backgroundBandImage == null ? 0 : backgroundBandImage.hashCode())) * 31;
        String str4 = this.xBandId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.visualId;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "Products(productType=" + this.productType + ", productName=" + this.productName + ", productState=" + this.productState + ", isPrimaryBand=" + this.isPrimaryBand + ", inViewBandImage=" + this.inViewBandImage + ", backgroundBandImage=" + this.backgroundBandImage + ", xBandId=" + this.xBandId + ", visualId=" + this.visualId + ")";
    }

    public Products(String str, String str2, String str3, Boolean bool, InViewBandImage inViewBandImage, BackgroundBandImage backgroundBandImage, String str4, String str5) {
        this.productType = str;
        this.productName = str2;
        this.productState = str3;
        this.isPrimaryBand = bool;
        this.inViewBandImage = inViewBandImage;
        this.backgroundBandImage = backgroundBandImage;
        this.xBandId = str4;
        this.visualId = str5;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final void setProductType(String str) {
        this.productType = str;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final String getProductState() {
        return this.productState;
    }

    public final void setProductState(String str) {
        this.productState = str;
    }

    public final Boolean isPrimaryBand() {
        return this.isPrimaryBand;
    }

    public final void setPrimaryBand(Boolean bool) {
        this.isPrimaryBand = bool;
    }

    public /* synthetic */ Products(String str, String str2, String str3, Boolean bool, InViewBandImage inViewBandImage, BackgroundBandImage backgroundBandImage, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? new InViewBandImage(null, null, null, null, null, null, 63, null) : inViewBandImage, (i & 32) != 0 ? new BackgroundBandImage(null, null, null, null, null, null, 63, null) : backgroundBandImage, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5);
    }

    public final InViewBandImage getInViewBandImage() {
        return this.inViewBandImage;
    }

    public final void setInViewBandImage(InViewBandImage inViewBandImage) {
        this.inViewBandImage = inViewBandImage;
    }

    public final BackgroundBandImage getBackgroundBandImage() {
        return this.backgroundBandImage;
    }

    public final void setBackgroundBandImage(BackgroundBandImage backgroundBandImage) {
        this.backgroundBandImage = backgroundBandImage;
    }

    public final String getXBandId() {
        return this.xBandId;
    }

    public final void setXBandId(String str) {
        this.xBandId = str;
    }

    public final String getVisualId() {
        return this.visualId;
    }

    public final void setVisualId(String str) {
        this.visualId = str;
    }
}
