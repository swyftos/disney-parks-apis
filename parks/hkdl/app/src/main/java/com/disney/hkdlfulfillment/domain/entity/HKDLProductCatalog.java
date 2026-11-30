package com.disney.hkdlfulfillment.domain.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.ProductDiscountPrice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b=\b\u0087\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0012¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b,\u0010#J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u0010+\"\u0004\b5\u00106R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u0010+R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b:\u0010+R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u00103\u001a\u0004\b<\u0010+R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u0010+R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\bD\u0010+R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u00103\u001a\u0004\bF\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\bL\u0010+R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bN\u0010BR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010#R\u0017\u0010\u0014\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bV\u0010T\u001a\u0004\bW\u0010#R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\b8\u0006¢\u0006\f\n\u0004\bX\u0010@\u001a\u0004\b2\u0010BR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bY\u00103\u001a\u0004\bZ\u0010+R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u00103\u001a\u0004\b\\\u0010+R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u00103\u001a\u0004\b^\u0010+\"\u0004\b_\u00106R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b`\u00103\u001a\u0004\ba\u0010+R\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bb\u0010@\u001a\u0004\bc\u0010BR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bd\u00103\u001a\u0004\be\u0010+R$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006l"}, d2 = {"Lcom/disney/hkdlfulfillment/domain/entity/HKDLProductCatalog;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "signature", "productId", "productCode", "productType", "productSubType", C4Constants.LogDomain.DEFAULT, "productTag", "productName", "productDescription", "Lcom/disney/hkdlfulfillment/domain/entity/ProductDetail;", "productDetail", "imageURL", "additionalImageURLs", C4Constants.LogDomain.DEFAULT, "unitPrice", C4Constants.LogDomain.DEFAULT, "displayOrder", "maxQtyAllowedPerOrder", "Lcom/disney/hkdlfulfillment/domain/entity/Item;", "items", "tncUrl", "cancelPolicyUrl", "thumbnailURL", "unit", "Lcom/disney/hkdlfulfillment/domain/entity/POILocationsForSales;", "poiLocationsForSales", "analyticsKey", "Lcom/disney/hkdlfulfillment/data/model/ProductDiscountPrice;", "discountPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/domain/entity/ProductDetail;Ljava/lang/String;Ljava/util/List;DIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/ProductDiscountPrice;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSignature", "setSignature", "(Ljava/lang/String;)V", "b", "getProductId", "c", "getProductCode", "d", "getProductType", "e", "getProductSubType", "f", "Ljava/util/List;", "getProductTag", "()Ljava/util/List;", "g", "getProductName", "h", "getProductDescription", "i", "Lcom/disney/hkdlfulfillment/domain/entity/ProductDetail;", "getProductDetail", "()Lcom/disney/hkdlfulfillment/domain/entity/ProductDetail;", "j", "getImageURL", "k", "getAdditionalImageURLs", "l", "D", "getUnitPrice", "()D", "m", "I", "getDisplayOrder", "n", "getMaxQtyAllowedPerOrder", "o", "p", "getTncUrl", "q", "getCancelPolicyUrl", "r", "getThumbnailURL", "setThumbnailURL", "s", "getUnit", "t", "getPoiLocationsForSales", "u", "getAnalyticsKey", "v", "Lcom/disney/hkdlfulfillment/data/model/ProductDiscountPrice;", "getDiscountPrice", "()Lcom/disney/hkdlfulfillment/data/model/ProductDiscountPrice;", "setDiscountPrice", "(Lcom/disney/hkdlfulfillment/data/model/ProductDiscountPrice;)V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HKDLProductCatalog implements Parcelable {
    public static final Parcelable.Creator<HKDLProductCatalog> CREATOR = new a();
    public static final int w = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private String signature;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String productId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String productCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String productType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String productSubType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final List<String> productTag;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String productName;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String productDescription;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final ProductDetail productDetail;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String imageURL;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final List<String> additionalImageURLs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final double unitPrice;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final int displayOrder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final int maxQtyAllowedPerOrder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final List<Item> items;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final String tncUrl;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final String cancelPolicyUrl;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private String thumbnailURL;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private final String unit;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private final List<POILocationsForSales> poiLocationsForSales;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private final String analyticsKey;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private ProductDiscountPrice discountPrice;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<HKDLProductCatalog> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HKDLProductCatalog createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            ProductDetail productDetailCreateFromParcel = ProductDetail.CREATOR.createFromParcel(parcel);
            String string8 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            double d = parcel.readDouble();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i3);
            int i4 = 0;
            while (i4 != i3) {
                arrayList3.add(Item.CREATOR.createFromParcel(parcel));
                i4++;
                i3 = i3;
            }
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList2 = arrayList3;
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                int i6 = 0;
                while (i6 != i5) {
                    arrayList.add(POILocationsForSales.CREATOR.createFromParcel(parcel));
                    i6++;
                    i5 = i5;
                }
                arrayList2 = arrayList3;
            }
            return new HKDLProductCatalog(string, string2, string3, string4, string5, arrayListCreateStringArrayList, string6, string7, productDetailCreateFromParcel, string8, arrayListCreateStringArrayList2, d, i, i2, arrayList2, string9, string10, string11, string12, arrayList, parcel.readString(), parcel.readInt() == 0 ? null : ProductDiscountPrice.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HKDLProductCatalog[] newArray(int i) {
            return new HKDLProductCatalog[i];
        }
    }

    public HKDLProductCatalog(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, String str7, ProductDetail productDetail, String str8, List<String> list2, double d, int i, int i2, List<Item> list3, String str9, String str10, String str11, String str12, List<POILocationsForSales> list4, String str13, ProductDiscountPrice productDiscountPrice) {
        Intrinsics.checkNotNullParameter(str, "signature");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(str3, "productCode");
        Intrinsics.checkNotNullParameter(str4, "productType");
        Intrinsics.checkNotNullParameter(str5, "productSubType");
        Intrinsics.checkNotNullParameter(str6, "productName");
        Intrinsics.checkNotNullParameter(str7, "productDescription");
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(str8, "imageURL");
        Intrinsics.checkNotNullParameter(list3, "items");
        Intrinsics.checkNotNullParameter(str11, "thumbnailURL");
        this.signature = str;
        this.productId = str2;
        this.productCode = str3;
        this.productType = str4;
        this.productSubType = str5;
        this.productTag = list;
        this.productName = str6;
        this.productDescription = str7;
        this.productDetail = productDetail;
        this.imageURL = str8;
        this.additionalImageURLs = list2;
        this.unitPrice = d;
        this.displayOrder = i;
        this.maxQtyAllowedPerOrder = i2;
        this.items = list3;
        this.tncUrl = str9;
        this.cancelPolicyUrl = str10;
        this.thumbnailURL = str11;
        this.unit = str12;
        this.poiLocationsForSales = list4;
        this.analyticsKey = str13;
        this.discountPrice = productDiscountPrice;
    }

    public final List<Item> a() {
        return this.items;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HKDLProductCatalog)) {
            return false;
        }
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) other;
        return Intrinsics.areEqual(this.signature, hKDLProductCatalog.signature) && Intrinsics.areEqual(this.productId, hKDLProductCatalog.productId) && Intrinsics.areEqual(this.productCode, hKDLProductCatalog.productCode) && Intrinsics.areEqual(this.productType, hKDLProductCatalog.productType) && Intrinsics.areEqual(this.productSubType, hKDLProductCatalog.productSubType) && Intrinsics.areEqual(this.productTag, hKDLProductCatalog.productTag) && Intrinsics.areEqual(this.productName, hKDLProductCatalog.productName) && Intrinsics.areEqual(this.productDescription, hKDLProductCatalog.productDescription) && Intrinsics.areEqual(this.productDetail, hKDLProductCatalog.productDetail) && Intrinsics.areEqual(this.imageURL, hKDLProductCatalog.imageURL) && Intrinsics.areEqual(this.additionalImageURLs, hKDLProductCatalog.additionalImageURLs) && Double.compare(this.unitPrice, hKDLProductCatalog.unitPrice) == 0 && this.displayOrder == hKDLProductCatalog.displayOrder && this.maxQtyAllowedPerOrder == hKDLProductCatalog.maxQtyAllowedPerOrder && Intrinsics.areEqual(this.items, hKDLProductCatalog.items) && Intrinsics.areEqual(this.tncUrl, hKDLProductCatalog.tncUrl) && Intrinsics.areEqual(this.cancelPolicyUrl, hKDLProductCatalog.cancelPolicyUrl) && Intrinsics.areEqual(this.thumbnailURL, hKDLProductCatalog.thumbnailURL) && Intrinsics.areEqual(this.unit, hKDLProductCatalog.unit) && Intrinsics.areEqual(this.poiLocationsForSales, hKDLProductCatalog.poiLocationsForSales) && Intrinsics.areEqual(this.analyticsKey, hKDLProductCatalog.analyticsKey) && Intrinsics.areEqual(this.discountPrice, hKDLProductCatalog.discountPrice);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.signature.hashCode() * 31) + this.productId.hashCode()) * 31) + this.productCode.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.productSubType.hashCode()) * 31;
        List<String> list = this.productTag;
        int iHashCode2 = (((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.productName.hashCode()) * 31) + this.productDescription.hashCode()) * 31) + this.productDetail.hashCode()) * 31) + this.imageURL.hashCode()) * 31;
        List<String> list2 = this.additionalImageURLs;
        int iHashCode3 = (((((((((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + Double.hashCode(this.unitPrice)) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Integer.hashCode(this.maxQtyAllowedPerOrder)) * 31) + this.items.hashCode()) * 31;
        String str = this.tncUrl;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cancelPolicyUrl;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.thumbnailURL.hashCode()) * 31;
        String str3 = this.unit;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<POILocationsForSales> list3 = this.poiLocationsForSales;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.analyticsKey;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ProductDiscountPrice productDiscountPrice = this.discountPrice;
        return iHashCode8 + (productDiscountPrice != null ? productDiscountPrice.hashCode() : 0);
    }

    public String toString() {
        return "HKDLProductCatalog(signature=" + this.signature + ", productId=" + this.productId + ", productCode=" + this.productCode + ", productType=" + this.productType + ", productSubType=" + this.productSubType + ", productTag=" + this.productTag + ", productName=" + this.productName + ", productDescription=" + this.productDescription + ", productDetail=" + this.productDetail + ", imageURL=" + this.imageURL + ", additionalImageURLs=" + this.additionalImageURLs + ", unitPrice=" + this.unitPrice + ", displayOrder=" + this.displayOrder + ", maxQtyAllowedPerOrder=" + this.maxQtyAllowedPerOrder + ", items=" + this.items + ", tncUrl=" + this.tncUrl + ", cancelPolicyUrl=" + this.cancelPolicyUrl + ", thumbnailURL=" + this.thumbnailURL + ", unit=" + this.unit + ", poiLocationsForSales=" + this.poiLocationsForSales + ", analyticsKey=" + this.analyticsKey + ", discountPrice=" + this.discountPrice + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.signature);
        dest.writeString(this.productId);
        dest.writeString(this.productCode);
        dest.writeString(this.productType);
        dest.writeString(this.productSubType);
        dest.writeStringList(this.productTag);
        dest.writeString(this.productName);
        dest.writeString(this.productDescription);
        this.productDetail.writeToParcel(dest, flags);
        dest.writeString(this.imageURL);
        dest.writeStringList(this.additionalImageURLs);
        dest.writeDouble(this.unitPrice);
        dest.writeInt(this.displayOrder);
        dest.writeInt(this.maxQtyAllowedPerOrder);
        List<Item> list = this.items;
        dest.writeInt(list.size());
        Iterator<Item> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.tncUrl);
        dest.writeString(this.cancelPolicyUrl);
        dest.writeString(this.thumbnailURL);
        dest.writeString(this.unit);
        List<POILocationsForSales> list2 = this.poiLocationsForSales;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<POILocationsForSales> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.analyticsKey);
        ProductDiscountPrice productDiscountPrice = this.discountPrice;
        if (productDiscountPrice == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            productDiscountPrice.writeToParcel(dest, flags);
        }
    }
}
