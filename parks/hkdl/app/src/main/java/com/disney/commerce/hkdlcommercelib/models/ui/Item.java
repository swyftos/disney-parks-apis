package com.disney.commerce.hkdlcommercelib.models.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010&\u001a\u00020\u000eJ\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010#R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006,"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/Item;", "Landroid/os/Parcelable;", "signature", C4Constants.LogDomain.DEFAULT, "itemId", "productType", "productSubType", "itemDetail", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ItemDetail;", "itemName", "itemDescription", "unitPriceAdjustment", C4Constants.LogDomain.DEFAULT, "displayOrder", C4Constants.LogDomain.DEFAULT, "isOptional", C4Constants.LogDomain.DEFAULT, "itemOptionGroups", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroup;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/ItemDetail;Ljava/lang/String;Ljava/lang/String;DIZLjava/util/List;)V", "getSignature", "()Ljava/lang/String;", "getItemId", "getProductType", "getProductSubType", "getItemDetail", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/ItemDetail;", "getItemName", "getItemDescription", "getUnitPriceAdjustment", "()D", "getDisplayOrder", "()I", "()Z", "getItemOptionGroups", "()Ljava/util/List;", "describeContents", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Item implements Parcelable {
    private final int displayOrder;
    private final boolean isOptional;
    private final String itemDescription;
    private final ItemDetail itemDetail;
    private final String itemId;
    private final String itemName;
    private final List<ItemOptionGroup> itemOptionGroups;
    private final String productSubType;
    private final String productType;
    private final String signature;
    private final double unitPriceAdjustment;
    public static final Parcelable.Creator<Item> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<Item> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Item createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            ItemDetail itemDetailCreateFromParcel = ItemDetail.CREATOR.createFromParcel(parcel);
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            double d = parcel.readDouble();
            int i = parcel.readInt();
            boolean z = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(ItemOptionGroup.CREATOR.createFromParcel(parcel));
                }
            }
            return new Item(string, string2, string3, string4, itemDetailCreateFromParcel, string5, string6, d, i, z, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Item[] newArray(int i) {
            return new Item[i];
        }
    }

    public Item(String str, String str2, String str3, String str4, ItemDetail itemDetail, String str5, String str6, double d, int i, boolean z, List<ItemOptionGroup> list) {
        Intrinsics.checkNotNullParameter(str, "signature");
        Intrinsics.checkNotNullParameter(str3, "productType");
        Intrinsics.checkNotNullParameter(str4, "productSubType");
        Intrinsics.checkNotNullParameter(itemDetail, "itemDetail");
        Intrinsics.checkNotNullParameter(str5, "itemName");
        Intrinsics.checkNotNullParameter(str6, "itemDescription");
        this.signature = str;
        this.itemId = str2;
        this.productType = str3;
        this.productSubType = str4;
        this.itemDetail = itemDetail;
        this.itemName = str5;
        this.itemDescription = str6;
        this.unitPriceAdjustment = d;
        this.displayOrder = i;
        this.isOptional = z;
        this.itemOptionGroups = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getItemDescription() {
        return this.itemDescription;
    }

    public final ItemDetail getItemDetail() {
        return this.itemDetail;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final List<ItemOptionGroup> getItemOptionGroups() {
        return this.itemOptionGroups;
    }

    public final String getProductSubType() {
        return this.productSubType;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final double getUnitPriceAdjustment() {
        return this.unitPriceAdjustment;
    }

    /* JADX INFO: renamed from: isOptional, reason: from getter */
    public final boolean getIsOptional() {
        return this.isOptional;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.signature);
        dest.writeString(this.itemId);
        dest.writeString(this.productType);
        dest.writeString(this.productSubType);
        this.itemDetail.writeToParcel(dest, flags);
        dest.writeString(this.itemName);
        dest.writeString(this.itemDescription);
        dest.writeDouble(this.unitPriceAdjustment);
        dest.writeInt(this.displayOrder);
        dest.writeInt(this.isOptional ? 1 : 0);
        List<ItemOptionGroup> list = this.itemOptionGroups;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<ItemOptionGroup> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
