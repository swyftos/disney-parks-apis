package com.disney.commerce.hkdlcommercelib.models.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0006\u0010\"\u001a\u00020\u0003J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\tHÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006."}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductItemSelection;", "Landroid/os/Parcelable;", "entityId", C4Constants.LogDomain.DEFAULT, "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "quantity", "selectedShowTime", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Ljava/util/Date;", "selectedEventId", "listingsId", "<init>", "(ILcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;ILjava/util/Map;Ljava/util/Map;Ljava/lang/String;)V", "getEntityId", "()I", "getProduct", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "getQuantity", "setQuantity", "(I)V", "getSelectedShowTime", "()Ljava/util/Map;", "getSelectedEventId", "getListingsId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductItemSelection implements Parcelable {
    private final int entityId;
    private final String listingsId;
    private final HKDLProductCatalog product;
    private int quantity;
    private final Map<String, Integer> selectedEventId;
    private final Map<String, Date> selectedShowTime;
    public static final Parcelable.Creator<ProductItemSelection> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ProductItemSelection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductItemSelection createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            HKDLProductCatalog hKDLProductCatalogCreateFromParcel = HKDLProductCatalog.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
            int i4 = 0;
            for (int i5 = 0; i5 != i3; i5++) {
                linkedHashMap.put(parcel.readString(), parcel.readSerializable());
            }
            int i6 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i6);
            while (true) {
                String string = parcel.readString();
                if (i4 == i6) {
                    return new ProductItemSelection(i, hKDLProductCatalogCreateFromParcel, i2, linkedHashMap, linkedHashMap2, string);
                }
                linkedHashMap2.put(string, Integer.valueOf(parcel.readInt()));
                i4++;
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductItemSelection[] newArray(int i) {
            return new ProductItemSelection[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductItemSelection(int i, HKDLProductCatalog hKDLProductCatalog, int i2, Map<String, ? extends Date> map, Map<String, Integer> map2, String str) {
        Intrinsics.checkNotNullParameter(hKDLProductCatalog, "product");
        Intrinsics.checkNotNullParameter(map, "selectedShowTime");
        Intrinsics.checkNotNullParameter(map2, "selectedEventId");
        Intrinsics.checkNotNullParameter(str, "listingsId");
        this.entityId = i;
        this.product = hKDLProductCatalog;
        this.quantity = i2;
        this.selectedShowTime = map;
        this.selectedEventId = map2;
        this.listingsId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductItemSelection copy$default(ProductItemSelection productItemSelection, int i, HKDLProductCatalog hKDLProductCatalog, int i2, Map map, Map map2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = productItemSelection.entityId;
        }
        if ((i3 & 2) != 0) {
            hKDLProductCatalog = productItemSelection.product;
        }
        if ((i3 & 4) != 0) {
            i2 = productItemSelection.quantity;
        }
        if ((i3 & 8) != 0) {
            map = productItemSelection.selectedShowTime;
        }
        if ((i3 & 16) != 0) {
            map2 = productItemSelection.selectedEventId;
        }
        if ((i3 & 32) != 0) {
            str = productItemSelection.listingsId;
        }
        Map map3 = map2;
        String str2 = str;
        return productItemSelection.copy(i, hKDLProductCatalog, i2, map, map3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HKDLProductCatalog getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    public final Map<String, Date> component4() {
        return this.selectedShowTime;
    }

    public final Map<String, Integer> component5() {
        return this.selectedEventId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getListingsId() {
        return this.listingsId;
    }

    public final ProductItemSelection copy(int entityId, HKDLProductCatalog product, int quantity, Map<String, ? extends Date> selectedShowTime, Map<String, Integer> selectedEventId, String listingsId) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(selectedShowTime, "selectedShowTime");
        Intrinsics.checkNotNullParameter(selectedEventId, "selectedEventId");
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return new ProductItemSelection(entityId, product, quantity, selectedShowTime, selectedEventId, listingsId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductItemSelection)) {
            return false;
        }
        ProductItemSelection productItemSelection = (ProductItemSelection) other;
        return this.entityId == productItemSelection.entityId && Intrinsics.areEqual(this.product, productItemSelection.product) && this.quantity == productItemSelection.quantity && Intrinsics.areEqual(this.selectedShowTime, productItemSelection.selectedShowTime) && Intrinsics.areEqual(this.selectedEventId, productItemSelection.selectedEventId) && Intrinsics.areEqual(this.listingsId, productItemSelection.listingsId);
    }

    public final int getEntityId() {
        return this.entityId;
    }

    public final String getListingsId() {
        return this.listingsId;
    }

    public final HKDLProductCatalog getProduct() {
        return this.product;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final Map<String, Integer> getSelectedEventId() {
        return this.selectedEventId;
    }

    public final Map<String, Date> getSelectedShowTime() {
        return this.selectedShowTime;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.entityId) * 31) + this.product.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.selectedShowTime.hashCode()) * 31) + this.selectedEventId.hashCode()) * 31) + this.listingsId.hashCode();
    }

    public final void setQuantity(int i) {
        this.quantity = i;
    }

    public String toString() {
        return "ProductItemSelection(entityId=" + this.entityId + ", product=" + this.product + ", quantity=" + this.quantity + ", selectedShowTime=" + this.selectedShowTime + ", selectedEventId=" + this.selectedEventId + ", listingsId=" + this.listingsId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.entityId);
        this.product.writeToParcel(dest, flags);
        dest.writeInt(this.quantity);
        Map<String, Date> map = this.selectedShowTime;
        dest.writeInt(map.size());
        for (Map.Entry<String, Date> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeSerializable(entry.getValue());
        }
        Map<String, Integer> map2 = this.selectedEventId;
        dest.writeInt(map2.size());
        for (Map.Entry<String, Integer> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeInt(entry2.getValue().intValue());
        }
        dest.writeString(this.listingsId);
    }

    public /* synthetic */ ProductItemSelection(int i, HKDLProductCatalog hKDLProductCatalog, int i2, Map map, Map map2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, hKDLProductCatalog, (i3 & 4) != 0 ? 1 : i2, (i3 & 8) != 0 ? MapsKt.emptyMap() : map, (i3 & 16) != 0 ? MapsKt.emptyMap() : map2, str);
    }
}
