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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010)\u001a\u00020\u0011J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006/"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionList;", "Landroid/os/Parcelable;", "signature", C4Constants.LogDomain.DEFAULT, "itemOptionId", "itemOptionType", "itemOptionDetail", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionDetail;", "productCode", "itemOptionName", "itemOptionThumbnailUrl", "itemOptionDescription", "unitPriceAdjustment", C4Constants.LogDomain.DEFAULT, "lastUpdate", "Ljava/util/Date;", "displayOrder", C4Constants.LogDomain.DEFAULT, "itemOptionGroups", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroup;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionDetail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/util/Date;ILjava/util/List;)V", "getSignature", "()Ljava/lang/String;", "getItemOptionId", "getItemOptionType", "getItemOptionDetail", "()Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionDetail;", "getProductCode", "getItemOptionName", "getItemOptionThumbnailUrl", "getItemOptionDescription", "getUnitPriceAdjustment", "()D", "getLastUpdate", "()Ljava/util/Date;", "getDisplayOrder", "()I", "getItemOptionGroups", "()Ljava/util/List;", "describeContents", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ItemOptionList implements Parcelable {
    private final int displayOrder;
    private final String itemOptionDescription;
    private final ItemOptionDetail itemOptionDetail;
    private final List<ItemOptionGroup> itemOptionGroups;
    private final String itemOptionId;
    private final String itemOptionName;
    private final String itemOptionThumbnailUrl;
    private final String itemOptionType;
    private final Date lastUpdate;
    private final String productCode;
    private final String signature;
    private final double unitPriceAdjustment;
    public static final Parcelable.Creator<ItemOptionList> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ItemOptionList> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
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

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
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

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getItemOptionDescription() {
        return this.itemOptionDescription;
    }

    public final ItemOptionDetail getItemOptionDetail() {
        return this.itemOptionDetail;
    }

    public final List<ItemOptionGroup> getItemOptionGroups() {
        return this.itemOptionGroups;
    }

    public final String getItemOptionId() {
        return this.itemOptionId;
    }

    public final String getItemOptionName() {
        return this.itemOptionName;
    }

    public final String getItemOptionThumbnailUrl() {
        return this.itemOptionThumbnailUrl;
    }

    public final String getItemOptionType() {
        return this.itemOptionType;
    }

    public final Date getLastUpdate() {
        return this.lastUpdate;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final double getUnitPriceAdjustment() {
        return this.unitPriceAdjustment;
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
