package com.disney.wdpro.ma.orion.ui.pam.jam.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/config/OrionPamJamPurchaseNavData;", "Landroid/os/Parcelable;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "modifiableOrders", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Ljava/util/List;)V", "getModifyState", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "getModifiableOrders", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamJamPurchaseNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionPamJamPurchaseNavData> CREATOR = new Creator();

    @Nullable
    private final List<OrderDetails> modifiableOrders;

    @NotNull
    private final ModifyState modifyState;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionPamJamPurchaseNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPamJamPurchaseNavData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ModifyState modifyStateValueOf = ModifyState.valueOf(parcel.readString());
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
            return new OrionPamJamPurchaseNavData(modifyStateValueOf, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPamJamPurchaseNavData[] newArray(int i) {
            return new OrionPamJamPurchaseNavData[i];
        }
    }

    public OrionPamJamPurchaseNavData(@NotNull ModifyState modifyState, @Nullable List<OrderDetails> list) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        this.modifyState = modifyState;
        this.modifiableOrders = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamJamPurchaseNavData copy$default(OrionPamJamPurchaseNavData orionPamJamPurchaseNavData, ModifyState modifyState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            modifyState = orionPamJamPurchaseNavData.modifyState;
        }
        if ((i & 2) != 0) {
            list = orionPamJamPurchaseNavData.modifiableOrders;
        }
        return orionPamJamPurchaseNavData.copy(modifyState, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @Nullable
    public final List<OrderDetails> component2() {
        return this.modifiableOrders;
    }

    @NotNull
    public final OrionPamJamPurchaseNavData copy(@NotNull ModifyState modifyState, @Nullable List<OrderDetails> modifiableOrders) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        return new OrionPamJamPurchaseNavData(modifyState, modifiableOrders);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamJamPurchaseNavData)) {
            return false;
        }
        OrionPamJamPurchaseNavData orionPamJamPurchaseNavData = (OrionPamJamPurchaseNavData) other;
        return this.modifyState == orionPamJamPurchaseNavData.modifyState && Intrinsics.areEqual(this.modifiableOrders, orionPamJamPurchaseNavData.modifiableOrders);
    }

    @Nullable
    public final List<OrderDetails> getModifiableOrders() {
        return this.modifiableOrders;
    }

    @NotNull
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    public int hashCode() {
        int iHashCode = this.modifyState.hashCode() * 31;
        List<OrderDetails> list = this.modifiableOrders;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionPamJamPurchaseNavData(modifyState=" + this.modifyState + ", modifiableOrders=" + this.modifiableOrders + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.modifyState.name());
        List<OrderDetails> list = this.modifiableOrders;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<OrderDetails> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
