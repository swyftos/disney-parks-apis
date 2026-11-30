package com.disney.wdpro.sag.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u0088\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0001¢\u0006\u0002\u0010=J\u0006\u0010>\u001a\u00020\nJ\u0013\u0010?\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020\nHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001J\u0016\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010&R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b,\u0010\"R\u0011\u0010-\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b.\u0010\"R\u0011\u0010/\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b0\u0010\"¨\u0006I"}, d2 = {"Lcom/disney/wdpro/sag/data/model/BagItem;", "Landroid/os/Parcelable;", "id", "", ServicesConstants.NAME, "cost", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "image", "quantity", "", "maxQuantity", "friendlyName", "", "alcohol", "uuid", "prop65Warnings", "", "Lcom/disney/wdpro/sag/data/service/model/Prop65Warning;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ZZLjava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getCost", "()F", "getSku", "getImage", "getQuantity", "()I", "getMaxQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFriendlyName", "()Z", "getAlcohol", "getUuid", "setUuid", "(Ljava/lang/String;)V", "getProp65Warnings", "()Ljava/util/List;", "setProp65Warnings", "(Ljava/util/List;)V", "hasImage", "getHasImage", "hasPrice", "getHasPrice", "hasName", "getHasName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ZZLjava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/sag/data/model/BagItem;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class BagItem implements Parcelable {
    private final boolean alcohol;
    private final float cost;
    private final boolean friendlyName;

    @NotNull
    private final String id;

    @Nullable
    private final String image;

    @Nullable
    private final Integer maxQuantity;

    @NotNull
    private final String name;

    @NotNull
    private List<Prop65Warning> prop65Warnings;
    private final int quantity;

    @NotNull
    private final String sku;

    @Nullable
    private String uuid;

    @NotNull
    public static final Parcelable.Creator<BagItem> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BagItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BagItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            float f = parcel.readFloat();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            boolean z2 = parcel.readInt() != 0;
            String string5 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(Prop65Warning.CREATOR.createFromParcel(parcel));
            }
            return new BagItem(string, string2, f, string3, string4, i, numValueOf, z, z2, string5, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BagItem[] newArray(int i) {
            return new BagItem[i];
        }
    }

    public BagItem(@NotNull String str, @NotNull String str2, float f, @NotNull String str3, @Nullable String str4, int i, @Nullable Integer num, boolean z, boolean z2, @Nullable String str5, @NotNull List<Prop65Warning> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(str3, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(list, "prop65Warnings");
        this.id = str;
        this.name = str2;
        this.cost = f;
        this.sku = str3;
        this.image = str4;
        this.quantity = i;
        this.maxQuantity = num;
        this.friendlyName = z;
        this.alcohol = z2;
        this.uuid = str5;
        this.prop65Warnings = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BagItem copy$default(BagItem bagItem, String str, String str2, float f, String str3, String str4, int i, Integer num, boolean z, boolean z2, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bagItem.id;
        }
        if ((i2 & 2) != 0) {
            str2 = bagItem.name;
        }
        if ((i2 & 4) != 0) {
            f = bagItem.cost;
        }
        if ((i2 & 8) != 0) {
            str3 = bagItem.sku;
        }
        if ((i2 & 16) != 0) {
            str4 = bagItem.image;
        }
        if ((i2 & 32) != 0) {
            i = bagItem.quantity;
        }
        if ((i2 & 64) != 0) {
            num = bagItem.maxQuantity;
        }
        if ((i2 & 128) != 0) {
            z = bagItem.friendlyName;
        }
        if ((i2 & 256) != 0) {
            z2 = bagItem.alcohol;
        }
        if ((i2 & 512) != 0) {
            str5 = bagItem.uuid;
        }
        if ((i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            list = bagItem.prop65Warnings;
        }
        String str6 = str5;
        List list2 = list;
        boolean z3 = z;
        boolean z4 = z2;
        int i3 = i;
        Integer num2 = num;
        String str7 = str4;
        float f2 = f;
        return bagItem.copy(str, str2, f2, str3, str7, i3, num2, z3, z4, str6, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    public final List<Prop65Warning> component11() {
        return this.prop65Warnings;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getCost() {
        return this.cost;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getAlcohol() {
        return this.alcohol;
    }

    @NotNull
    public final BagItem copy(@NotNull String id, @NotNull String name, float cost, @NotNull String sku, @Nullable String image, int quantity, @Nullable Integer maxQuantity, boolean friendlyName, boolean alcohol, @Nullable String uuid, @NotNull List<Prop65Warning> prop65Warnings) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(prop65Warnings, "prop65Warnings");
        return new BagItem(id, name, cost, sku, image, quantity, maxQuantity, friendlyName, alcohol, uuid, prop65Warnings);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BagItem)) {
            return false;
        }
        BagItem bagItem = (BagItem) other;
        return Intrinsics.areEqual(this.id, bagItem.id) && Intrinsics.areEqual(this.name, bagItem.name) && Float.compare(this.cost, bagItem.cost) == 0 && Intrinsics.areEqual(this.sku, bagItem.sku) && Intrinsics.areEqual(this.image, bagItem.image) && this.quantity == bagItem.quantity && Intrinsics.areEqual(this.maxQuantity, bagItem.maxQuantity) && this.friendlyName == bagItem.friendlyName && this.alcohol == bagItem.alcohol && Intrinsics.areEqual(this.uuid, bagItem.uuid) && Intrinsics.areEqual(this.prop65Warnings, bagItem.prop65Warnings);
    }

    public final boolean getAlcohol() {
        return this.alcohol;
    }

    public final float getCost() {
        return this.cost;
    }

    public final boolean getFriendlyName() {
        return this.friendlyName;
    }

    public final boolean getHasImage() {
        String str = this.image;
        if (str != null) {
            return !StringsKt.isBlank(str);
        }
        return false;
    }

    public final boolean getHasName() {
        return !StringsKt.isBlank(this.name);
    }

    public final boolean getHasPrice() {
        return this.cost > 0.0f;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final Integer getMaxQuantity() {
        return this.maxQuantity;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<Prop65Warning> getProp65Warnings() {
        return this.prop65Warnings;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.cost)) * 31) + this.sku.hashCode()) * 31;
        String str = this.image;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31;
        Integer num = this.maxQuantity;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.friendlyName)) * 31) + Boolean.hashCode(this.alcohol)) * 31;
        String str2 = this.uuid;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.prop65Warnings.hashCode();
    }

    public final void setProp65Warnings(@NotNull List<Prop65Warning> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.prop65Warnings = list;
    }

    public final void setUuid(@Nullable String str) {
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "BagItem(id=" + this.id + ", name=" + this.name + ", cost=" + this.cost + ", sku=" + this.sku + ", image=" + this.image + ", quantity=" + this.quantity + ", maxQuantity=" + this.maxQuantity + ", friendlyName=" + this.friendlyName + ", alcohol=" + this.alcohol + ", uuid=" + this.uuid + ", prop65Warnings=" + this.prop65Warnings + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeFloat(this.cost);
        dest.writeString(this.sku);
        dest.writeString(this.image);
        dest.writeInt(this.quantity);
        Integer num = this.maxQuantity;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeInt(this.friendlyName ? 1 : 0);
        dest.writeInt(this.alcohol ? 1 : 0);
        dest.writeString(this.uuid);
        List<Prop65Warning> list = this.prop65Warnings;
        dest.writeInt(list.size());
        Iterator<Prop65Warning> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ BagItem(String str, String str2, float f, String str3, String str4, int i, Integer num, boolean z, boolean z2, String str5, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, f, str3, str4, i, num, (i2 & 128) != 0 ? false : z, z2, (i2 & 512) != 0 ? null : str5, (i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? CollectionsKt.emptyList() : list);
    }
}
