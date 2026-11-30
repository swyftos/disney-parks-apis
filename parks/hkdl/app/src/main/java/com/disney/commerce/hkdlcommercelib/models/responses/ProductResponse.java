package com.disney.commerce.hkdlcommercelib.models.responses;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÝ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001f\u0010 J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u000eHÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010J\u001a\u00020\u0012HÆ\u0003J\t\u0010K\u001a\u00020\u0014HÆ\u0003J\t\u0010L\u001a\u00020\u0014HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00170\tHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010R\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\tHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008b\u0002\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010U\u001a\u00020\u0014J\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010YHÖ\u0003J\t\u0010Z\u001a\u00020\u0014HÖ\u0001J\t\u0010[\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\"\"\u0004\b9\u0010:R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010(R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\"¨\u0006a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductResponse;", "Landroid/os/Parcelable;", "signature", C4Constants.LogDomain.DEFAULT, "productId", "productCode", "productType", "productSubType", "productTag", C4Constants.LogDomain.DEFAULT, "productName", "productNameEn", "productDescription", "productDetail", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductDetail;", "imageURL", "additionalImageURLs", "unitPrice", C4Constants.LogDomain.DEFAULT, "displayOrder", C4Constants.LogDomain.DEFAULT, "maxQtyAllowedPerOrder", "items", "Lcom/disney/commerce/hkdlcommercelib/models/responses/Item;", "tncURL", "cancelPolicyURL", "thumbnailURL", "unit", "poiLocationsForSales", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POILocationsForSales;", "analyticsKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductDetail;Ljava/lang/String;Ljava/util/List;DIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getSignature", "()Ljava/lang/String;", "getProductId", "getProductCode", "getProductType", "getProductSubType", "getProductTag", "()Ljava/util/List;", "getProductName", "getProductNameEn", "getProductDescription", "getProductDetail", "()Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductDetail;", "getImageURL", "getAdditionalImageURLs", "getUnitPrice", "()D", "getDisplayOrder", "()I", "getMaxQtyAllowedPerOrder", "getItems", "getTncURL", "getCancelPolicyURL", "getThumbnailURL", "setThumbnailURL", "(Ljava/lang/String;)V", "getUnit", "getPoiLocationsForSales", "getAnalyticsKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "describeContents", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductResponse implements Parcelable {
    private final List<String> additionalImageURLs;
    private final String analyticsKey;
    private final String cancelPolicyURL;
    private final int displayOrder;
    private final String imageURL;
    private final List<Item> items;
    private final int maxQtyAllowedPerOrder;
    private final List<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> poiLocationsForSales;
    private final String productCode;
    private final String productDescription;
    private final ProductDetail productDetail;
    private final String productId;
    private final String productName;
    private final String productNameEn;
    private final String productSubType;
    private final List<String> productTag;
    private final String productType;
    private final String signature;
    private String thumbnailURL;
    private final String tncURL;
    private final String unit;
    private final double unitPrice;
    public static final Parcelable.Creator<ProductResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ProductResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductResponse createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            ProductDetail productDetailCreateFromParcel = ProductDetail.CREATOR.createFromParcel(parcel);
            String string9 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            double d = parcel.readDouble();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            int i4 = 0;
            while (i4 != i3) {
                arrayList2.add(Item.CREATOR.createFromParcel(parcel));
                i4++;
                i3 = i3;
            }
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i5);
                int i6 = 0;
                while (i6 != i5) {
                    arrayList3.add(com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales.CREATOR.createFromParcel(parcel));
                    i6++;
                    i5 = i5;
                }
                arrayList = arrayList3;
            }
            return new ProductResponse(string, string2, string3, string4, string5, arrayListCreateStringArrayList, string6, string7, string8, productDetailCreateFromParcel, string9, arrayListCreateStringArrayList2, d, i, i2, arrayList2, string10, string11, string12, string13, arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductResponse[] newArray(int i) {
            return new ProductResponse[i];
        }
    }

    public ProductResponse(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, String str7, String str8, ProductDetail productDetail, String str9, List<String> list2, double d, int i, int i2, List<Item> list3, String str10, String str11, String str12, String str13, List<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> list4, String str14) {
        Intrinsics.checkNotNullParameter(str, "signature");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(str3, "productCode");
        Intrinsics.checkNotNullParameter(str4, "productType");
        Intrinsics.checkNotNullParameter(str5, "productSubType");
        Intrinsics.checkNotNullParameter(str6, "productName");
        Intrinsics.checkNotNullParameter(str7, "productNameEn");
        Intrinsics.checkNotNullParameter(str8, "productDescription");
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(str9, "imageURL");
        Intrinsics.checkNotNullParameter(list3, "items");
        Intrinsics.checkNotNullParameter(str12, "thumbnailURL");
        this.signature = str;
        this.productId = str2;
        this.productCode = str3;
        this.productType = str4;
        this.productSubType = str5;
        this.productTag = list;
        this.productName = str6;
        this.productNameEn = str7;
        this.productDescription = str8;
        this.productDetail = productDetail;
        this.imageURL = str9;
        this.additionalImageURLs = list2;
        this.unitPrice = d;
        this.displayOrder = i;
        this.maxQtyAllowedPerOrder = i2;
        this.items = list3;
        this.tncURL = str10;
        this.cancelPolicyURL = str11;
        this.thumbnailURL = str12;
        this.unit = str13;
        this.poiLocationsForSales = list4;
        this.analyticsKey = str14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductResponse copy$default(ProductResponse productResponse, String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, String str8, ProductDetail productDetail, String str9, List list2, double d, int i, int i2, List list3, String str10, String str11, String str12, String str13, List list4, String str14, int i3, Object obj) {
        String str15;
        List list5;
        String str16 = (i3 & 1) != 0 ? productResponse.signature : str;
        String str17 = (i3 & 2) != 0 ? productResponse.productId : str2;
        String str18 = (i3 & 4) != 0 ? productResponse.productCode : str3;
        String str19 = (i3 & 8) != 0 ? productResponse.productType : str4;
        String str20 = (i3 & 16) != 0 ? productResponse.productSubType : str5;
        List list6 = (i3 & 32) != 0 ? productResponse.productTag : list;
        String str21 = (i3 & 64) != 0 ? productResponse.productName : str6;
        String str22 = (i3 & 128) != 0 ? productResponse.productNameEn : str7;
        String str23 = (i3 & 256) != 0 ? productResponse.productDescription : str8;
        ProductDetail productDetail2 = (i3 & 512) != 0 ? productResponse.productDetail : productDetail;
        String str24 = (i3 & 1024) != 0 ? productResponse.imageURL : str9;
        List list7 = (i3 & 2048) != 0 ? productResponse.additionalImageURLs : list2;
        double d2 = (i3 & C4Constants.DocumentFlags.EXISTS) != 0 ? productResponse.unitPrice : d;
        String str25 = str16;
        int i4 = (i3 & 8192) != 0 ? productResponse.displayOrder : i;
        int i5 = (i3 & 16384) != 0 ? productResponse.maxQtyAllowedPerOrder : i2;
        List list8 = (i3 & 32768) != 0 ? productResponse.items : list3;
        String str26 = (i3 & 65536) != 0 ? productResponse.tncURL : str10;
        String str27 = (i3 & 131072) != 0 ? productResponse.cancelPolicyURL : str11;
        String str28 = (i3 & 262144) != 0 ? productResponse.thumbnailURL : str12;
        String str29 = (i3 & 524288) != 0 ? productResponse.unit : str13;
        List list9 = (i3 & 1048576) != 0 ? productResponse.poiLocationsForSales : list4;
        if ((i3 & 2097152) != 0) {
            list5 = list9;
            str15 = productResponse.analyticsKey;
        } else {
            str15 = str14;
            list5 = list9;
        }
        return productResponse.copy(str25, str17, str18, str19, str20, list6, str21, str22, str23, productDetail2, str24, list7, d2, i4, i5, list8, str26, str27, str28, str29, list5, str15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ProductDetail getProductDetail() {
        return this.productDetail;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    public final List<String> component12() {
        return this.additionalImageURLs;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getUnitPrice() {
        return this.unitPrice;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getMaxQtyAllowedPerOrder() {
        return this.maxQtyAllowedPerOrder;
    }

    public final List<Item> component16() {
        return this.items;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTncURL() {
        return this.tncURL;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCancelPolicyURL() {
        return this.cancelPolicyURL;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getThumbnailURL() {
        return this.thumbnailURL;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    public final List<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> component21() {
        return this.poiLocationsForSales;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAnalyticsKey() {
        return this.analyticsKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductSubType() {
        return this.productSubType;
    }

    public final List<String> component6() {
        return this.productTag;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductNameEn() {
        return this.productNameEn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    public final ProductResponse copy(String signature, String productId, String productCode, String productType, String productSubType, List<String> productTag, String productName, String productNameEn, String productDescription, ProductDetail productDetail, String imageURL, List<String> additionalImageURLs, double unitPrice, int displayOrder, int maxQtyAllowedPerOrder, List<Item> items, String tncURL, String cancelPolicyURL, String thumbnailURL, String unit, List<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> poiLocationsForSales, String analyticsKey) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productSubType, "productSubType");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(productNameEn, "productNameEn");
        Intrinsics.checkNotNullParameter(productDescription, "productDescription");
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(thumbnailURL, "thumbnailURL");
        return new ProductResponse(signature, productId, productCode, productType, productSubType, productTag, productName, productNameEn, productDescription, productDetail, imageURL, additionalImageURLs, unitPrice, displayOrder, maxQtyAllowedPerOrder, items, tncURL, cancelPolicyURL, thumbnailURL, unit, poiLocationsForSales, analyticsKey);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductResponse)) {
            return false;
        }
        ProductResponse productResponse = (ProductResponse) other;
        return Intrinsics.areEqual(this.signature, productResponse.signature) && Intrinsics.areEqual(this.productId, productResponse.productId) && Intrinsics.areEqual(this.productCode, productResponse.productCode) && Intrinsics.areEqual(this.productType, productResponse.productType) && Intrinsics.areEqual(this.productSubType, productResponse.productSubType) && Intrinsics.areEqual(this.productTag, productResponse.productTag) && Intrinsics.areEqual(this.productName, productResponse.productName) && Intrinsics.areEqual(this.productNameEn, productResponse.productNameEn) && Intrinsics.areEqual(this.productDescription, productResponse.productDescription) && Intrinsics.areEqual(this.productDetail, productResponse.productDetail) && Intrinsics.areEqual(this.imageURL, productResponse.imageURL) && Intrinsics.areEqual(this.additionalImageURLs, productResponse.additionalImageURLs) && Double.compare(this.unitPrice, productResponse.unitPrice) == 0 && this.displayOrder == productResponse.displayOrder && this.maxQtyAllowedPerOrder == productResponse.maxQtyAllowedPerOrder && Intrinsics.areEqual(this.items, productResponse.items) && Intrinsics.areEqual(this.tncURL, productResponse.tncURL) && Intrinsics.areEqual(this.cancelPolicyURL, productResponse.cancelPolicyURL) && Intrinsics.areEqual(this.thumbnailURL, productResponse.thumbnailURL) && Intrinsics.areEqual(this.unit, productResponse.unit) && Intrinsics.areEqual(this.poiLocationsForSales, productResponse.poiLocationsForSales) && Intrinsics.areEqual(this.analyticsKey, productResponse.analyticsKey);
    }

    public final List<String> getAdditionalImageURLs() {
        return this.additionalImageURLs;
    }

    public final String getAnalyticsKey() {
        return this.analyticsKey;
    }

    public final String getCancelPolicyURL() {
        return this.cancelPolicyURL;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final int getMaxQtyAllowedPerOrder() {
        return this.maxQtyAllowedPerOrder;
    }

    public final List<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> getPoiLocationsForSales() {
        return this.poiLocationsForSales;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductDescription() {
        return this.productDescription;
    }

    public final ProductDetail getProductDetail() {
        return this.productDetail;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductNameEn() {
        return this.productNameEn;
    }

    public final String getProductSubType() {
        return this.productSubType;
    }

    public final List<String> getProductTag() {
        return this.productTag;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getThumbnailURL() {
        return this.thumbnailURL;
    }

    public final String getTncURL() {
        return this.tncURL;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final double getUnitPrice() {
        return this.unitPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.signature.hashCode() * 31) + this.productId.hashCode()) * 31) + this.productCode.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.productSubType.hashCode()) * 31;
        List<String> list = this.productTag;
        int iHashCode2 = (((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.productName.hashCode()) * 31) + this.productNameEn.hashCode()) * 31) + this.productDescription.hashCode()) * 31) + this.productDetail.hashCode()) * 31) + this.imageURL.hashCode()) * 31;
        List<String> list2 = this.additionalImageURLs;
        int iHashCode3 = (((((((((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + Double.hashCode(this.unitPrice)) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Integer.hashCode(this.maxQtyAllowedPerOrder)) * 31) + this.items.hashCode()) * 31;
        String str = this.tncURL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cancelPolicyURL;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.thumbnailURL.hashCode()) * 31;
        String str3 = this.unit;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> list3 = this.poiLocationsForSales;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.analyticsKey;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setThumbnailURL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.thumbnailURL = str;
    }

    public String toString() {
        return "ProductResponse(signature=" + this.signature + ", productId=" + this.productId + ", productCode=" + this.productCode + ", productType=" + this.productType + ", productSubType=" + this.productSubType + ", productTag=" + this.productTag + ", productName=" + this.productName + ", productNameEn=" + this.productNameEn + ", productDescription=" + this.productDescription + ", productDetail=" + this.productDetail + ", imageURL=" + this.imageURL + ", additionalImageURLs=" + this.additionalImageURLs + ", unitPrice=" + this.unitPrice + ", displayOrder=" + this.displayOrder + ", maxQtyAllowedPerOrder=" + this.maxQtyAllowedPerOrder + ", items=" + this.items + ", tncURL=" + this.tncURL + ", cancelPolicyURL=" + this.cancelPolicyURL + ", thumbnailURL=" + this.thumbnailURL + ", unit=" + this.unit + ", poiLocationsForSales=" + this.poiLocationsForSales + ", analyticsKey=" + this.analyticsKey + ")";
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
        dest.writeString(this.productNameEn);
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
        dest.writeString(this.tncURL);
        dest.writeString(this.cancelPolicyURL);
        dest.writeString(this.thumbnailURL);
        dest.writeString(this.unit);
        List<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> list2 = this.poiLocationsForSales;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<com.disney.commerce.hkdlcommercelib.models.ui.POILocationsForSales> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.analyticsKey);
    }
}
