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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b&\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b2\u0010\"R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010\u0018R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/ItemOptionList;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "signature", "itemOptionId", "itemOptionType", "Lcom/disney/hkdlfulfillment/data/model/ItemOptionDetail;", "itemOptionDetail", "productCode", "itemOptionName", "itemOptionThumbnailUrl", "itemOptionDescription", C4Constants.LogDomain.DEFAULT, "unitPriceAdjustment", "Ljava/util/Date;", "lastUpdate", C4Constants.LogDomain.DEFAULT, "displayOrder", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroup;", "itemOptionGroups", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlfulfillment/data/model/ItemOptionDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/util/Date;ILjava/util/List;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "getSignature", "()Ljava/lang/String;", "b", "getItemOptionId", "c", "getItemOptionType", "d", "Lcom/disney/hkdlfulfillment/data/model/ItemOptionDetail;", "getItemOptionDetail", "()Lcom/disney/hkdlfulfillment/data/model/ItemOptionDetail;", "e", "getProductCode", "f", "getItemOptionName", "g", "getItemOptionThumbnailUrl", "h", "getItemOptionDescription", "i", "D", "getUnitPriceAdjustment", "()D", "j", "Ljava/util/Date;", "getLastUpdate", "()Ljava/util/Date;", "k", "I", "getDisplayOrder", "l", "Ljava/util/List;", "getItemOptionGroups", "()Ljava/util/List;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ItemOptionList implements Parcelable {
    public static final Parcelable.Creator<ItemOptionList> CREATOR = new a();
    public static final int m = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String itemOptionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String itemOptionType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ItemOptionDetail itemOptionDetail;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String productCode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String itemOptionName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String itemOptionThumbnailUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String itemOptionDescription;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final double unitPriceAdjustment;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Date lastUpdate;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int displayOrder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final List<ItemOptionGroup> itemOptionGroups;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<ItemOptionList> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ItemOptionList createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ItemOptionDetail itemOptionDetailCreateFromParcel = ItemOptionDetail.CREATOR.createFromParcel(parcel);
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            double d = parcel.readDouble();
            Date date = (Date) parcel.readSerializable();
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int i3 = 0;
                while (i3 != i2) {
                    arrayList2.add(ItemOptionGroup.CREATOR.createFromParcel(parcel));
                    i3++;
                    i2 = i2;
                }
                arrayList = arrayList2;
            }
            return new ItemOptionList(string, string2, string3, itemOptionDetailCreateFromParcel, string4, string5, string6, string7, d, date, i, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ItemOptionList[] newArray(int i) {
            return new ItemOptionList[i];
        }
    }

    public ItemOptionList(String str, String str2, String str3, ItemOptionDetail itemOptionDetail, String str4, String str5, String str6, String str7, double d, Date date, int i, List<ItemOptionGroup> list) {
        Intrinsics.checkNotNullParameter(str, "signature");
        Intrinsics.checkNotNullParameter(str2, "itemOptionId");
        Intrinsics.checkNotNullParameter(str3, "itemOptionType");
        Intrinsics.checkNotNullParameter(itemOptionDetail, "itemOptionDetail");
        Intrinsics.checkNotNullParameter(str5, "itemOptionName");
        Intrinsics.checkNotNullParameter(str7, "itemOptionDescription");
        Intrinsics.checkNotNullParameter(date, "lastUpdate");
        this.signature = str;
        this.itemOptionId = str2;
        this.itemOptionType = str3;
        this.itemOptionDetail = itemOptionDetail;
        this.productCode = str4;
        this.itemOptionName = str5;
        this.itemOptionThumbnailUrl = str6;
        this.itemOptionDescription = str7;
        this.unitPriceAdjustment = d;
        this.lastUpdate = date;
        this.displayOrder = i;
        this.itemOptionGroups = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.signature);
        dest.writeString(this.itemOptionId);
        dest.writeString(this.itemOptionType);
        this.itemOptionDetail.writeToParcel(dest, flags);
        dest.writeString(this.productCode);
        dest.writeString(this.itemOptionName);
        dest.writeString(this.itemOptionThumbnailUrl);
        dest.writeString(this.itemOptionDescription);
        dest.writeDouble(this.unitPriceAdjustment);
        dest.writeSerializable(this.lastUpdate);
        dest.writeInt(this.displayOrder);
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
