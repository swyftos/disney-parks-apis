package com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J<\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/entity/InventoryItem;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuid", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemId", "inventoryState", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUuid", "()Ljava/lang/String;", "getItemId", "()I", "getInventoryState", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/entity/InventoryItem;", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InventoryItem {
    public static final int $stable = 0;

    @Nullable
    private final Integer id;

    @Nullable
    private final String inventoryState;
    private final int itemId;

    @Nullable
    private final String uuid;

    public InventoryItem(@Nullable Integer num, @Nullable String str, int i, @Nullable String str2) {
        this.id = num;
        this.uuid = str;
        this.itemId = i;
        this.inventoryState = str2;
    }

    public static /* synthetic */ InventoryItem copy$default(InventoryItem inventoryItem, Integer num, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = inventoryItem.id;
        }
        if ((i2 & 2) != 0) {
            str = inventoryItem.uuid;
        }
        if ((i2 & 4) != 0) {
            i = inventoryItem.itemId;
        }
        if ((i2 & 8) != 0) {
            str2 = inventoryItem.inventoryState;
        }
        return inventoryItem.copy(num, str, i, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInventoryState() {
        return this.inventoryState;
    }

    @NotNull
    public final InventoryItem copy(@Nullable Integer id, @Nullable String uuid, int itemId, @Nullable String inventoryState) {
        return new InventoryItem(id, uuid, itemId, inventoryState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InventoryItem)) {
            return false;
        }
        InventoryItem inventoryItem = (InventoryItem) other;
        return Intrinsics.areEqual(this.id, inventoryItem.id) && Intrinsics.areEqual(this.uuid, inventoryItem.uuid) && this.itemId == inventoryItem.itemId && Intrinsics.areEqual(this.inventoryState, inventoryItem.inventoryState);
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final String getInventoryState() {
        return this.inventoryState;
    }

    public final int getItemId() {
        return this.itemId;
    }

    @Nullable
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.uuid;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.itemId)) * 31;
        String str2 = this.inventoryState;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InventoryItem(id=" + this.id + ", uuid=" + this.uuid + ", itemId=" + this.itemId + ", inventoryState=" + this.inventoryState + ")";
    }
}
