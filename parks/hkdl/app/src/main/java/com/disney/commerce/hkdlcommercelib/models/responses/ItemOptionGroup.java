package com.disney.commerce.hkdlcommercelib.models.responses;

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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u001f\u001a\u00020\fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroup;", "Landroid/os/Parcelable;", "itemOptionGroupId", C4Constants.LogDomain.DEFAULT, "itemOptionGroupType", "itemOptionGroupDetail", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroupDetail;", "itemOptionGroupName", "itemOptionGroupDescription", "lastUpdate", "Ljava/util/Date;", "displayOrder", C4Constants.LogDomain.DEFAULT, "itemOptions", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionList;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroupDetail;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ILjava/util/List;)V", "getItemOptionGroupId", "()Ljava/lang/String;", "getItemOptionGroupType", "getItemOptionGroupDetail", "()Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroupDetail;", "getItemOptionGroupName", "getItemOptionGroupDescription", "getLastUpdate", "()Ljava/util/Date;", "getDisplayOrder", "()I", "getItemOptions", "()Ljava/util/List;", "describeContents", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ItemOptionGroup implements Parcelable {
    private final int displayOrder;
    private final String itemOptionGroupDescription;
    private final ItemOptionGroupDetail itemOptionGroupDetail;
    private final String itemOptionGroupId;
    private final String itemOptionGroupName;
    private final String itemOptionGroupType;
    private final List<ItemOptionList> itemOptions;
    private final Date lastUpdate;
    public static final Parcelable.Creator<ItemOptionGroup> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ItemOptionGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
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

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ItemOptionGroup[] newArray(int i) {
            return new ItemOptionGroup[i];
        }
    }

    public ItemOptionGroup(String str, String str2, ItemOptionGroupDetail itemOptionGroupDetail, String str3, String str4, Date date, int i, List<ItemOptionList> list) {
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
        this.displayOrder = i;
        this.itemOptions = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getItemOptionGroupDescription() {
        return this.itemOptionGroupDescription;
    }

    public final ItemOptionGroupDetail getItemOptionGroupDetail() {
        return this.itemOptionGroupDetail;
    }

    public final String getItemOptionGroupId() {
        return this.itemOptionGroupId;
    }

    public final String getItemOptionGroupName() {
        return this.itemOptionGroupName;
    }

    public final String getItemOptionGroupType() {
        return this.itemOptionGroupType;
    }

    public final List<ItemOptionList> getItemOptions() {
        return this.itemOptions;
    }

    public final Date getLastUpdate() {
        return this.lastUpdate;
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
