package com.disney.commerce.hkdlcommercelib.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001%Bm\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019\u0082\u0001\u0001&¨\u0006'"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/BasketItemModel;", C4Constants.LogDomain.DEFAULT, "quantity", C4Constants.LogDomain.DEFAULT, "totalAmount", C4Constants.LogDomain.DEFAULT, "productName", C4Constants.LogDomain.DEFAULT, "singlePOI", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "poiList", C4Constants.LogDomain.DEFAULT, "imageURL", "selectedShowtimes", C4Constants.LogDomain.DEFAULT, "Ljava/util/Date;", "thumbnailURL", "tagline", "<init>", "(IDLjava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getQuantity", "()I", "getTotalAmount", "()D", "getProductName", "()Ljava/lang/String;", "getSinglePOI", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "getPoiList", "()Ljava/util/List;", "getImageURL", "getSelectedShowtimes", "()Ljava/util/Map;", "getThumbnailURL", "setThumbnailURL", "(Ljava/lang/String;)V", "getTagline", "Product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/BasketItemModel$Product;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class BasketItemModel {
    public static final int $stable = 8;
    private final String imageURL;
    private final List<POIInfo> poiList;
    private final String productName;
    private final int quantity;
    private final Map<String, Date> selectedShowtimes;
    private final POIInfo singlePOI;
    private final String tagline;
    private String thumbnailURL;
    private final double totalAmount;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/BasketItemModel$Product;", "Lcom/disney/commerce/hkdlcommercelib/models/ui/BasketItemModel;", "model", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductItemSelection;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductItemSelection;)V", "getModel", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductItemSelection;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Product extends BasketItemModel {
        public static final int $stable = 8;
        private final ProductItemSelection model;

        /* JADX WARN: Illegal instructions before constructor call */
        public Product(ProductItemSelection productItemSelection) {
            ItemDetail itemDetail;
            ItemDetail itemDetail2;
            List<POIInfo> poiList;
            Intrinsics.checkNotNullParameter(productItemSelection, "model");
            int quantity = productItemSelection.getQuantity();
            double unitPrice = productItemSelection.getProduct().getUnitPrice() * ((double) productItemSelection.getQuantity());
            String productName = productItemSelection.getProduct().getProductName();
            POIInfo singlePOIOrNull = productItemSelection.getProduct().getSinglePOIOrNull();
            String imageURL = productItemSelection.getProduct().getImageURL();
            Item item = productItemSelection.getProduct().getItem();
            List<POIInfo> listEmptyList = (item == null || (itemDetail2 = item.getItemDetail()) == null || (poiList = itemDetail2.getPoiList()) == null) ? CollectionsKt.emptyList() : poiList;
            Map<String, Date> selectedShowTime = productItemSelection.getSelectedShowTime();
            String thumbnailURL = productItemSelection.getProduct().getThumbnailURL();
            Item item2 = productItemSelection.getProduct().getItem();
            super(quantity, unitPrice, productName, singlePOIOrNull, listEmptyList, imageURL, selectedShowTime, thumbnailURL, (item2 == null || (itemDetail = item2.getItemDetail()) == null) ? null : itemDetail.getTagline(), null);
            this.model = productItemSelection;
        }

        public static /* synthetic */ Product copy$default(Product product, ProductItemSelection productItemSelection, int i, Object obj) {
            if ((i & 1) != 0) {
                productItemSelection = product.model;
            }
            return product.copy(productItemSelection);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProductItemSelection getModel() {
            return this.model;
        }

        public final Product copy(ProductItemSelection model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new Product(model);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Product) && Intrinsics.areEqual(this.model, ((Product) other).model);
        }

        public final ProductItemSelection getModel() {
            return this.model;
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return "Product(model=" + this.model + ")";
        }
    }

    public /* synthetic */ BasketItemModel(int i, double d, String str, POIInfo pOIInfo, List list, String str2, Map map, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, d, str, pOIInfo, list, str2, map, str3, str4);
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final List<POIInfo> getPoiList() {
        return this.poiList;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final Map<String, Date> getSelectedShowtimes() {
        return this.selectedShowtimes;
    }

    public final POIInfo getSinglePOI() {
        return this.singlePOI;
    }

    public final String getTagline() {
        return this.tagline;
    }

    public final String getThumbnailURL() {
        return this.thumbnailURL;
    }

    public final double getTotalAmount() {
        return this.totalAmount;
    }

    public final void setThumbnailURL(String str) {
        this.thumbnailURL = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BasketItemModel(int i, double d, String str, POIInfo pOIInfo, List<POIInfo> list, String str2, Map<String, ? extends Date> map, String str3, String str4) {
        this.quantity = i;
        this.totalAmount = d;
        this.productName = str;
        this.singlePOI = pOIInfo;
        this.poiList = list;
        this.imageURL = str2;
        this.selectedShowtimes = map;
        this.thumbnailURL = str3;
        this.tagline = str4;
    }

    public /* synthetic */ BasketItemModel(int i, double d, String str, POIInfo pOIInfo, List list, String str2, Map map, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, d, str, pOIInfo, list, str2, map, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : str4, null);
    }
}
