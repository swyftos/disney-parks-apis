package com.disney.commerce.hkdlcommercelib.domain.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Localization;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u008c\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00101J\u0006\u00102\u001a\u000203J\u0013\u00104\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000203HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000203R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001e\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006>"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "Landroid/os/Parcelable;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "tier", "productId", "priceCode", "originalPrice", C4Constants.LogDomain.DEFAULT, "netPrice", "isDiscountType", C4Constants.LogDomain.DEFAULT, "discountPercentage", "discountAmount", "maRelated", "locations", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Localization;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;ZLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Localization;)V", "getPoiCode", "()Ljava/lang/String;", "getTier", "getProductId", "getPriceCode", "getOriginalPrice", "()D", "getNetPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "getDiscountPercentage", "getDiscountAmount", "getMaRelated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLocations", "()Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Localization;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;ZLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Localization;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "describeContents", C4Constants.LogDomain.DEFAULT, "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductDiscountPrice implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<ProductDiscountPrice> CREATOR = new Creator();
    private final Double discountAmount;
    private final Double discountPercentage;
    private final boolean isDiscountType;
    private final Localization locations;
    private final Boolean maRelated;
    private final Double netPrice;
    private final double originalPrice;
    private final String poiCode;
    private final String priceCode;
    private final String productId;
    private final String tier;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ProductDiscountPrice> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDiscountPrice createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            double d = parcel.readDouble();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            boolean z = parcel.readInt() != 0;
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ProductDiscountPrice(string, string2, string3, string4, d, dValueOf, z, dValueOf2, dValueOf3, boolValueOf, parcel.readInt() != 0 ? Localization.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDiscountPrice[] newArray(int i) {
            return new ProductDiscountPrice[i];
        }
    }

    public ProductDiscountPrice(String str, String str2, String str3, String str4, double d, Double d2, boolean z, Double d3, Double d4, Boolean bool, Localization localization) {
        Intrinsics.checkNotNullParameter(str4, "priceCode");
        this.poiCode = str;
        this.tier = str2;
        this.productId = str3;
        this.priceCode = str4;
        this.originalPrice = d;
        this.netPrice = d2;
        this.isDiscountType = z;
        this.discountPercentage = d3;
        this.discountAmount = d4;
        this.maRelated = bool;
        this.locations = localization;
    }

    public static /* synthetic */ ProductDiscountPrice copy$default(ProductDiscountPrice productDiscountPrice, String str, String str2, String str3, String str4, double d, Double d2, boolean z, Double d3, Double d4, Boolean bool, Localization localization, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productDiscountPrice.poiCode;
        }
        if ((i & 2) != 0) {
            str2 = productDiscountPrice.tier;
        }
        if ((i & 4) != 0) {
            str3 = productDiscountPrice.productId;
        }
        if ((i & 8) != 0) {
            str4 = productDiscountPrice.priceCode;
        }
        if ((i & 16) != 0) {
            d = productDiscountPrice.originalPrice;
        }
        if ((i & 32) != 0) {
            d2 = productDiscountPrice.netPrice;
        }
        if ((i & 64) != 0) {
            z = productDiscountPrice.isDiscountType;
        }
        if ((i & 128) != 0) {
            d3 = productDiscountPrice.discountPercentage;
        }
        if ((i & 256) != 0) {
            d4 = productDiscountPrice.discountAmount;
        }
        if ((i & 512) != 0) {
            bool = productDiscountPrice.maRelated;
        }
        if ((i & 1024) != 0) {
            localization = productDiscountPrice.locations;
        }
        Boolean bool2 = bool;
        Localization localization2 = localization;
        double d5 = d;
        String str5 = str3;
        String str6 = str4;
        return productDiscountPrice.copy(str, str2, str5, str6, d5, d2, z, d3, d4, bool2, localization2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Localization getLocations() {
        return this.locations;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTier() {
        return this.tier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriceCode() {
        return this.priceCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getNetPrice() {
        return this.netPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsDiscountType() {
        return this.isDiscountType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getDiscountPercentage() {
        return this.discountPercentage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    public final ProductDiscountPrice copy(String poiCode, String tier, String productId, String priceCode, double originalPrice, Double netPrice, boolean isDiscountType, Double discountPercentage, Double discountAmount, Boolean maRelated, Localization locations) {
        Intrinsics.checkNotNullParameter(priceCode, "priceCode");
        return new ProductDiscountPrice(poiCode, tier, productId, priceCode, originalPrice, netPrice, isDiscountType, discountPercentage, discountAmount, maRelated, locations);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDiscountPrice)) {
            return false;
        }
        ProductDiscountPrice productDiscountPrice = (ProductDiscountPrice) other;
        return Intrinsics.areEqual(this.poiCode, productDiscountPrice.poiCode) && Intrinsics.areEqual(this.tier, productDiscountPrice.tier) && Intrinsics.areEqual(this.productId, productDiscountPrice.productId) && Intrinsics.areEqual(this.priceCode, productDiscountPrice.priceCode) && Double.compare(this.originalPrice, productDiscountPrice.originalPrice) == 0 && Intrinsics.areEqual(this.netPrice, productDiscountPrice.netPrice) && this.isDiscountType == productDiscountPrice.isDiscountType && Intrinsics.areEqual(this.discountPercentage, productDiscountPrice.discountPercentage) && Intrinsics.areEqual(this.discountAmount, productDiscountPrice.discountAmount) && Intrinsics.areEqual(this.maRelated, productDiscountPrice.maRelated) && Intrinsics.areEqual(this.locations, productDiscountPrice.locations);
    }

    public final Double getDiscountAmount() {
        return this.discountAmount;
    }

    public final Double getDiscountPercentage() {
        return this.discountPercentage;
    }

    public final Localization getLocations() {
        return this.locations;
    }

    public final Boolean getMaRelated() {
        return this.maRelated;
    }

    public final Double getNetPrice() {
        return this.netPrice;
    }

    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final String getPriceCode() {
        return this.priceCode;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getTier() {
        return this.tier;
    }

    public int hashCode() {
        String str = this.poiCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tier;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productId;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.priceCode.hashCode()) * 31) + Double.hashCode(this.originalPrice)) * 31;
        Double d = this.netPrice;
        int iHashCode4 = (((iHashCode3 + (d == null ? 0 : d.hashCode())) * 31) + Boolean.hashCode(this.isDiscountType)) * 31;
        Double d2 = this.discountPercentage;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.discountAmount;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Boolean bool = this.maRelated;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Localization localization = this.locations;
        return iHashCode7 + (localization != null ? localization.hashCode() : 0);
    }

    public final boolean isDiscountType() {
        return this.isDiscountType;
    }

    public String toString() {
        return "ProductDiscountPrice(poiCode=" + this.poiCode + ", tier=" + this.tier + ", productId=" + this.productId + ", priceCode=" + this.priceCode + ", originalPrice=" + this.originalPrice + ", netPrice=" + this.netPrice + ", isDiscountType=" + this.isDiscountType + ", discountPercentage=" + this.discountPercentage + ", discountAmount=" + this.discountAmount + ", maRelated=" + this.maRelated + ", locations=" + this.locations + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.poiCode);
        dest.writeString(this.tier);
        dest.writeString(this.productId);
        dest.writeString(this.priceCode);
        dest.writeDouble(this.originalPrice);
        Double d = this.netPrice;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        dest.writeInt(this.isDiscountType ? 1 : 0);
        Double d2 = this.discountPercentage;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        Double d3 = this.discountAmount;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Boolean bool = this.maRelated;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Localization localization = this.locations;
        if (localization == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            localization.writeToParcel(dest, flags);
        }
    }
}
