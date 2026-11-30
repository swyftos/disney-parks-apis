package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001d¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/entity/InventoryCheckSessionWrapper;", "Landroid/os/Parcelable;", "", "inventoryCheckEnabled", "inventoryCheckAllItemsUnavailable", "refreshMenuInventory", "<init>", "(ZZZ)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getInventoryCheckEnabled", "()Z", "setInventoryCheckEnabled", "(Z)V", "getInventoryCheckAllItemsUnavailable", "setInventoryCheckAllItemsUnavailable", "getRefreshMenuInventory", "setRefreshMenuInventory", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InventoryCheckSessionWrapper implements Parcelable {
    private boolean inventoryCheckAllItemsUnavailable;
    private boolean inventoryCheckEnabled;
    private boolean refreshMenuInventory;
    public static final Parcelable.Creator<InventoryCheckSessionWrapper> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<InventoryCheckSessionWrapper> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InventoryCheckSessionWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InventoryCheckSessionWrapper(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InventoryCheckSessionWrapper[] newArray(int i) {
            return new InventoryCheckSessionWrapper[i];
        }
    }

    public InventoryCheckSessionWrapper() {
        this(false, false, false, 7, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InventoryCheckSessionWrapper)) {
            return false;
        }
        InventoryCheckSessionWrapper inventoryCheckSessionWrapper = (InventoryCheckSessionWrapper) other;
        return this.inventoryCheckEnabled == inventoryCheckSessionWrapper.inventoryCheckEnabled && this.inventoryCheckAllItemsUnavailable == inventoryCheckSessionWrapper.inventoryCheckAllItemsUnavailable && this.refreshMenuInventory == inventoryCheckSessionWrapper.refreshMenuInventory;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.inventoryCheckEnabled) * 31) + Boolean.hashCode(this.inventoryCheckAllItemsUnavailable)) * 31) + Boolean.hashCode(this.refreshMenuInventory);
    }

    public String toString() {
        return "InventoryCheckSessionWrapper(inventoryCheckEnabled=" + this.inventoryCheckEnabled + ", inventoryCheckAllItemsUnavailable=" + this.inventoryCheckAllItemsUnavailable + ", refreshMenuInventory=" + this.refreshMenuInventory + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.inventoryCheckEnabled ? 1 : 0);
        dest.writeInt(this.inventoryCheckAllItemsUnavailable ? 1 : 0);
        dest.writeInt(this.refreshMenuInventory ? 1 : 0);
    }

    public InventoryCheckSessionWrapper(boolean z, boolean z2, boolean z3) {
        this.inventoryCheckEnabled = z;
        this.inventoryCheckAllItemsUnavailable = z2;
        this.refreshMenuInventory = z3;
    }

    public /* synthetic */ InventoryCheckSessionWrapper(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
