package com.disney.hkdlfulfillment.domain.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.ItemDetail;
import com.disney.hkdlfulfillment.data.model.ItemOptionGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001e\u0010*R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b,\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0017R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b\u0010\u00108R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/disney/hkdlfulfillment/domain/entity/Item;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "signature", "itemId", "productType", "productSubType", "Lcom/disney/hkdlfulfillment/data/model/ItemDetail;", "itemDetail", "itemName", "itemDescription", C4Constants.LogDomain.DEFAULT, "unitPriceAdjustment", C4Constants.LogDomain.DEFAULT, "displayOrder", C4Constants.LogDomain.DEFAULT, "isOptional", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroup;", "itemOptionGroups", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/ItemDetail;Ljava/lang/String;Ljava/lang/String;DIZLjava/util/List;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "getSignature", "()Ljava/lang/String;", "b", "getItemId", "c", "getProductType", "d", "getProductSubType", "e", "Lcom/disney/hkdlfulfillment/data/model/ItemDetail;", "()Lcom/disney/hkdlfulfillment/data/model/ItemDetail;", "f", "getItemName", "g", "getItemDescription", "h", "D", "getUnitPriceAdjustment", "()D", "i", "I", "getDisplayOrder", "j", "Z", "()Z", "k", "Ljava/util/List;", "getItemOptionGroups", "()Ljava/util/List;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Item implements Parcelable {
    public static final Parcelable.Creator<Item> CREATOR = new a();
    public static final int l = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String itemId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String productType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String productSubType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ItemDetail itemDetail;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String itemName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String itemDescription;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final double unitPriceAdjustment;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int displayOrder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final boolean isOptional;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List<ItemOptionGroup> itemOptionGroups;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<Item> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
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

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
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

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ItemDetail getItemDetail() {
        return this.itemDetail;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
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
