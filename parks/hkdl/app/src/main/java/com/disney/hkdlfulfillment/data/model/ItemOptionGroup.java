package com.disney.hkdlfulfillment.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0013R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroup;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "itemOptionGroupId", "itemOptionGroupType", "Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroupDetail;", "itemOptionGroupDetail", "itemOptionGroupName", "itemOptionGroupDescription", "Ljava/util/Date;", "lastUpdate", C4Constants.LogDomain.DEFAULT, "displayOrder", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/ItemOptionList;", "itemOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroupDetail;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ILjava/util/List;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "getItemOptionGroupId", "()Ljava/lang/String;", "b", "getItemOptionGroupType", "c", "Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroupDetail;", "getItemOptionGroupDetail", "()Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroupDetail;", "d", "getItemOptionGroupName", "e", "getItemOptionGroupDescription", "f", "Ljava/util/Date;", "getLastUpdate", "()Ljava/util/Date;", "g", "I", "getDisplayOrder", "h", "Ljava/util/List;", "getItemOptions", "()Ljava/util/List;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ItemOptionGroup implements Parcelable {
    public static final Parcelable.Creator<ItemOptionGroup> CREATOR = new a();
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String itemOptionGroupId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String itemOptionGroupType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ItemOptionGroupDetail itemOptionGroupDetail;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String itemOptionGroupName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String itemOptionGroupDescription;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Date lastUpdate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int displayOrder;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final List<ItemOptionList> itemOptions;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<ItemOptionGroup> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ItemOptionGroup createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ItemOptionGroupDetail itemOptionGroupDetailCreateFromParcel = ItemOptionGroupDetail.CREATOR.createFromParcel(parcel);
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Date date = (Date) parcel.readSerializable();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(ItemOptionList.CREATOR.createFromParcel(parcel));
            }
            return new ItemOptionGroup(string, string2, itemOptionGroupDetailCreateFromParcel, string3, string4, date, i, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ItemOptionGroup[] newArray(int i) {
            return new ItemOptionGroup[i];
        }
    }

    public ItemOptionGroup(String str, String str2, ItemOptionGroupDetail itemOptionGroupDetail, String str3, String str4, Date date, int i2, List<ItemOptionList> list) {
        Intrinsics.checkNotNullParameter(str, "itemOptionGroupId");
        Intrinsics.checkNotNullParameter(str2, "itemOptionGroupType");
        Intrinsics.checkNotNullParameter(itemOptionGroupDetail, "itemOptionGroupDetail");
        Intrinsics.checkNotNullParameter(str3, "itemOptionGroupName");
        Intrinsics.checkNotNullParameter(str4, "itemOptionGroupDescription");
        Intrinsics.checkNotNullParameter(date, "lastUpdate");
        Intrinsics.checkNotNullParameter(list, "itemOptions");
        this.itemOptionGroupId = str;
        this.itemOptionGroupType = str2;
        this.itemOptionGroupDetail = itemOptionGroupDetail;
        this.itemOptionGroupName = str3;
        this.itemOptionGroupDescription = str4;
        this.lastUpdate = date;
        this.displayOrder = i2;
        this.itemOptions = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.itemOptionGroupId);
        dest.writeString(this.itemOptionGroupType);
        this.itemOptionGroupDetail.writeToParcel(dest, flags);
        dest.writeString(this.itemOptionGroupName);
        dest.writeString(this.itemOptionGroupDescription);
        dest.writeSerializable(this.lastUpdate);
        dest.writeInt(this.displayOrder);
        List<ItemOptionList> list = this.itemOptions;
        dest.writeInt(list.size());
        Iterator<ItemOptionList> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
