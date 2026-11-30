package com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/entity/InventoryResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "menuItems", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/entity/InventoryItem;", "<init>", "(Ljava/util/List;)V", "getMenuItems", "()Ljava/util/List;", "component1", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InventoryResponse {
    public static final int $stable = 8;

    @NotNull
    private final List<InventoryItem> menuItems;

    public InventoryResponse(@NotNull List<InventoryItem> list) {
        Intrinsics.checkNotNullParameter(list, "menuItems");
        this.menuItems = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InventoryResponse copy$default(InventoryResponse inventoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = inventoryResponse.menuItems;
        }
        return inventoryResponse.copy(list);
    }

    @NotNull
    public final List<InventoryItem> component1() {
        return this.menuItems;
    }

    @NotNull
    public final InventoryResponse copy(@NotNull List<InventoryItem> menuItems) {
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        return new InventoryResponse(menuItems);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InventoryResponse) && Intrinsics.areEqual(this.menuItems, ((InventoryResponse) other).menuItems);
    }

    @NotNull
    public final List<InventoryItem> getMenuItems() {
        return this.menuItems;
    }

    public int hashCode() {
        return this.menuItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "InventoryResponse(menuItems=" + this.menuItems + ")";
    }
}
