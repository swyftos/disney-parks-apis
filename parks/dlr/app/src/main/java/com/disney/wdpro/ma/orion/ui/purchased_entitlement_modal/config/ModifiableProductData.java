package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifiableProductData;", "Landroid/os/Parcelable;", "productId", "", "productContentId", "orders", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "parkIds", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getOrders", "()Ljava/util/List;", "getParkIds", "getModifyState", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModifiableProductData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<ModifiableProductData> CREATOR = new Creator();

    @NotNull
    private final ModifyState modifyState;

    @Nullable
    private final List<OrderDetails> orders;

    @Nullable
    private final List<String> parkIds;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ModifiableProductData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModifiableProductData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(OrderDetails.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ModifiableProductData(string, string2, arrayList, parcel.createStringArrayList(), ModifyState.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModifiableProductData[] newArray(int i) {
            return new ModifiableProductData[i];
        }
    }

    public ModifiableProductData(@Nullable String str, @Nullable String str2, @Nullable List<OrderDetails> list, @Nullable List<String> list2, @NotNull ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        this.productId = str;
        this.productContentId = str2;
        this.orders = list;
        this.parkIds = list2;
        this.modifyState = modifyState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModifiableProductData copy$default(ModifiableProductData modifiableProductData, String str, String str2, List list, List list2, ModifyState modifyState, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modifiableProductData.productId;
        }
        if ((i & 2) != 0) {
            str2 = modifiableProductData.productContentId;
        }
        if ((i & 4) != 0) {
            list = modifiableProductData.orders;
        }
        if ((i & 8) != 0) {
            list2 = modifiableProductData.parkIds;
        }
        if ((i & 16) != 0) {
            modifyState = modifiableProductData.modifyState;
        }
        ModifyState modifyState2 = modifyState;
        List list3 = list;
        return modifiableProductData.copy(str, str2, list3, list2, modifyState2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final List<OrderDetails> component3() {
        return this.orders;
    }

    @Nullable
    public final List<String> component4() {
        return this.parkIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @NotNull
    public final ModifiableProductData copy(@Nullable String productId, @Nullable String productContentId, @Nullable List<OrderDetails> orders, @Nullable List<String> parkIds, @NotNull ModifyState modifyState) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        return new ModifiableProductData(productId, productContentId, orders, parkIds, modifyState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModifiableProductData)) {
            return false;
        }
        ModifiableProductData modifiableProductData = (ModifiableProductData) other;
        return Intrinsics.areEqual(this.productId, modifiableProductData.productId) && Intrinsics.areEqual(this.productContentId, modifiableProductData.productContentId) && Intrinsics.areEqual(this.orders, modifiableProductData.orders) && Intrinsics.areEqual(this.parkIds, modifiableProductData.parkIds) && this.modifyState == modifiableProductData.modifyState;
    }

    @NotNull
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @Nullable
    public final List<OrderDetails> getOrders() {
        return this.orders;
    }

    @Nullable
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productContentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<OrderDetails> list = this.orders;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.parkIds;
        return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.modifyState.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModifiableProductData(productId=" + this.productId + ", productContentId=" + this.productContentId + ", orders=" + this.orders + ", parkIds=" + this.parkIds + ", modifyState=" + this.modifyState + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeString(this.productContentId);
        List<OrderDetails> list = this.orders;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<OrderDetails> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeStringList(this.parkIds);
        dest.writeString(this.modifyState.name());
    }

    public /* synthetic */ ModifiableProductData(String str, String str2, List list, List list2, ModifyState modifyState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, list2, (i & 16) != 0 ? ModifyState.MULTI_PASS : modifyState);
    }
}
