package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/entity/InventoryCheckSessionWrapper;", "Landroid/os/Parcelable;", "inventoryCheckEnabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "inventoryCheckAllItemsUnavailable", "refreshMenuInventory", "<init>", "(ZZZ)V", "getInventoryCheckEnabled", "()Z", "setInventoryCheckEnabled", "(Z)V", "getInventoryCheckAllItemsUnavailable", "setInventoryCheckAllItemsUnavailable", "getRefreshMenuInventory", "setRefreshMenuInventory", "component1", "component2", "component3", "copy", "describeContents", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dest", "Landroid/os/Parcel;", "flags", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InventoryCheckSessionWrapper implements Parcelable {
    private boolean inventoryCheckAllItemsUnavailable;
    private boolean inventoryCheckEnabled;
    private boolean refreshMenuInventory;

    @NotNull
    public static final Parcelable.Creator<InventoryCheckSessionWrapper> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InventoryCheckSessionWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InventoryCheckSessionWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InventoryCheckSessionWrapper(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InventoryCheckSessionWrapper[] newArray(int i) {
            return new InventoryCheckSessionWrapper[i];
        }
    }

    public InventoryCheckSessionWrapper() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ InventoryCheckSessionWrapper copy$default(InventoryCheckSessionWrapper inventoryCheckSessionWrapper, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = inventoryCheckSessionWrapper.inventoryCheckEnabled;
        }
        if ((i & 2) != 0) {
            z2 = inventoryCheckSessionWrapper.inventoryCheckAllItemsUnavailable;
        }
        if ((i & 4) != 0) {
            z3 = inventoryCheckSessionWrapper.refreshMenuInventory;
        }
        return inventoryCheckSessionWrapper.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getInventoryCheckEnabled() {
        return this.inventoryCheckEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getInventoryCheckAllItemsUnavailable() {
        return this.inventoryCheckAllItemsUnavailable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRefreshMenuInventory() {
        return this.refreshMenuInventory;
    }

    @NotNull
    public final InventoryCheckSessionWrapper copy(boolean inventoryCheckEnabled, boolean inventoryCheckAllItemsUnavailable, boolean refreshMenuInventory) {
        return new InventoryCheckSessionWrapper(inventoryCheckEnabled, inventoryCheckAllItemsUnavailable, refreshMenuInventory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InventoryCheckSessionWrapper)) {
            return false;
        }
        InventoryCheckSessionWrapper inventoryCheckSessionWrapper = (InventoryCheckSessionWrapper) other;
        return this.inventoryCheckEnabled == inventoryCheckSessionWrapper.inventoryCheckEnabled && this.inventoryCheckAllItemsUnavailable == inventoryCheckSessionWrapper.inventoryCheckAllItemsUnavailable && this.refreshMenuInventory == inventoryCheckSessionWrapper.refreshMenuInventory;
    }

    public final boolean getInventoryCheckAllItemsUnavailable() {
        return this.inventoryCheckAllItemsUnavailable;
    }

    public final boolean getInventoryCheckEnabled() {
        return this.inventoryCheckEnabled;
    }

    public final boolean getRefreshMenuInventory() {
        return this.refreshMenuInventory;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.inventoryCheckEnabled) * 31) + Boolean.hashCode(this.inventoryCheckAllItemsUnavailable)) * 31) + Boolean.hashCode(this.refreshMenuInventory);
    }

    public final void setInventoryCheckAllItemsUnavailable(boolean z) {
        this.inventoryCheckAllItemsUnavailable = z;
    }

    public final void setInventoryCheckEnabled(boolean z) {
        this.inventoryCheckEnabled = z;
    }

    public final void setRefreshMenuInventory(boolean z) {
        this.refreshMenuInventory = z;
    }

    @NotNull
    public String toString() {
        return "InventoryCheckSessionWrapper(inventoryCheckEnabled=" + this.inventoryCheckEnabled + ", inventoryCheckAllItemsUnavailable=" + this.inventoryCheckAllItemsUnavailable + ", refreshMenuInventory=" + this.refreshMenuInventory + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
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
