package com.disney.hkdlfulfillment.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0015J\u001a\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b\u000b\u00106R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u00101\u001a\u0004\b8\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b:\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/ProductDiscountPrice;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "tier", "productId", "priceCode", C4Constants.LogDomain.DEFAULT, "originalPrice", "netPrice", C4Constants.LogDomain.DEFAULT, "isDiscountType", "discountPercentage", "discountAmount", "maRelated", "Lcom/disney/hkdlfulfillment/data/model/Localization;", "locations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;ZLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lcom/disney/hkdlfulfillment/data/model/Localization;)V", C4Constants.LogDomain.DEFAULT, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", C4Constants.LogDomain.DEFAULT, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPoiCode", "b", "getTier", "c", "getProductId", "d", "getPriceCode", "e", "D", "getOriginalPrice", "()D", "f", "Ljava/lang/Double;", "getNetPrice", "()Ljava/lang/Double;", "g", "Z", "()Z", "h", "getDiscountPercentage", "i", "getDiscountAmount", "j", "Ljava/lang/Boolean;", "getMaRelated", "()Ljava/lang/Boolean;", "k", "Lcom/disney/hkdlfulfillment/data/model/Localization;", "getLocations", "()Lcom/disney/hkdlfulfillment/data/model/Localization;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductDiscountPrice implements Parcelable {
    public static final Parcelable.Creator<ProductDiscountPrice> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String poiCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String tier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String productId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String priceCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final double originalPrice;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final Double netPrice;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final boolean isDiscountType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final Double discountPercentage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final Double discountAmount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final Boolean maRelated;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final Localization locations;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<ProductDiscountPrice> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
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

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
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
