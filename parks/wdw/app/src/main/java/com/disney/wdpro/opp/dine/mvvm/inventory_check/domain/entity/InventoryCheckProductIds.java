package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/entity/InventoryCheckProductIds;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cartEntryId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "vnUuid", "modifiersVnUuid", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCartEntryId", "()Ljava/lang/String;", "getVnUuid", "getModifiersVnUuid", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InventoryCheckProductIds {
    public static final int $stable = 8;

    @NotNull
    private final String cartEntryId;

    @NotNull
    private final List<String> modifiersVnUuid;

    @NotNull
    private final String vnUuid;

    public InventoryCheckProductIds(@NotNull String str, @NotNull String str2, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "cartEntryId");
        Intrinsics.checkNotNullParameter(str2, "vnUuid");
        Intrinsics.checkNotNullParameter(list, "modifiersVnUuid");
        this.cartEntryId = str;
        this.vnUuid = str2;
        this.modifiersVnUuid = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InventoryCheckProductIds copy$default(InventoryCheckProductIds inventoryCheckProductIds, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inventoryCheckProductIds.cartEntryId;
        }
        if ((i & 2) != 0) {
            str2 = inventoryCheckProductIds.vnUuid;
        }
        if ((i & 4) != 0) {
            list = inventoryCheckProductIds.modifiersVnUuid;
        }
        return inventoryCheckProductIds.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCartEntryId() {
        return this.cartEntryId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVnUuid() {
        return this.vnUuid;
    }

    @NotNull
    public final List<String> component3() {
        return this.modifiersVnUuid;
    }

    @NotNull
    public final InventoryCheckProductIds copy(@NotNull String cartEntryId, @NotNull String vnUuid, @NotNull List<String> modifiersVnUuid) {
        Intrinsics.checkNotNullParameter(cartEntryId, "cartEntryId");
        Intrinsics.checkNotNullParameter(vnUuid, "vnUuid");
        Intrinsics.checkNotNullParameter(modifiersVnUuid, "modifiersVnUuid");
        return new InventoryCheckProductIds(cartEntryId, vnUuid, modifiersVnUuid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InventoryCheckProductIds)) {
            return false;
        }
        InventoryCheckProductIds inventoryCheckProductIds = (InventoryCheckProductIds) other;
        return Intrinsics.areEqual(this.cartEntryId, inventoryCheckProductIds.cartEntryId) && Intrinsics.areEqual(this.vnUuid, inventoryCheckProductIds.vnUuid) && Intrinsics.areEqual(this.modifiersVnUuid, inventoryCheckProductIds.modifiersVnUuid);
    }

    @NotNull
    public final String getCartEntryId() {
        return this.cartEntryId;
    }

    @NotNull
    public final List<String> getModifiersVnUuid() {
        return this.modifiersVnUuid;
    }

    @NotNull
    public final String getVnUuid() {
        return this.vnUuid;
    }

    public int hashCode() {
        return (((this.cartEntryId.hashCode() * 31) + this.vnUuid.hashCode()) * 31) + this.modifiersVnUuid.hashCode();
    }

    @NotNull
    public String toString() {
        return "InventoryCheckProductIds(cartEntryId=" + this.cartEntryId + ", vnUuid=" + this.vnUuid + ", modifiersVnUuid=" + this.modifiersVnUuid + ")";
    }
}
