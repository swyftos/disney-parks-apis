package com.disney.commerce.hkdlcommercelib.models.database;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntityWithItemOptionEntity;", C4Constants.LogDomain.DEFAULT, "itemOptionGroup", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", "itemOptions", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;Ljava/util/List;)V", "getItemOptionGroup", "()Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", "getItemOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ItemOptionGroupEntityWithItemOptionEntity {
    public static final int $stable = 8;
    private final ItemOptionGroupEntity itemOptionGroup;
    private final List<ItemOptionEntity> itemOptions;

    public ItemOptionGroupEntityWithItemOptionEntity(ItemOptionGroupEntity itemOptionGroupEntity, List<ItemOptionEntity> list) {
        Intrinsics.checkNotNullParameter(itemOptionGroupEntity, "itemOptionGroup");
        Intrinsics.checkNotNullParameter(list, "itemOptions");
        this.itemOptionGroup = itemOptionGroupEntity;
        this.itemOptions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemOptionGroupEntityWithItemOptionEntity copy$default(ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity, ItemOptionGroupEntity itemOptionGroupEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            itemOptionGroupEntity = itemOptionGroupEntityWithItemOptionEntity.itemOptionGroup;
        }
        if ((i & 2) != 0) {
            list = itemOptionGroupEntityWithItemOptionEntity.itemOptions;
        }
        return itemOptionGroupEntityWithItemOptionEntity.copy(itemOptionGroupEntity, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItemOptionGroupEntity getItemOptionGroup() {
        return this.itemOptionGroup;
    }

    public final List<ItemOptionEntity> component2() {
        return this.itemOptions;
    }

    public final ItemOptionGroupEntityWithItemOptionEntity copy(ItemOptionGroupEntity itemOptionGroup, List<ItemOptionEntity> itemOptions) {
        Intrinsics.checkNotNullParameter(itemOptionGroup, "itemOptionGroup");
        Intrinsics.checkNotNullParameter(itemOptions, "itemOptions");
        return new ItemOptionGroupEntityWithItemOptionEntity(itemOptionGroup, itemOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemOptionGroupEntityWithItemOptionEntity)) {
            return false;
        }
        ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity = (ItemOptionGroupEntityWithItemOptionEntity) other;
        return Intrinsics.areEqual(this.itemOptionGroup, itemOptionGroupEntityWithItemOptionEntity.itemOptionGroup) && Intrinsics.areEqual(this.itemOptions, itemOptionGroupEntityWithItemOptionEntity.itemOptions);
    }

    public final ItemOptionGroupEntity getItemOptionGroup() {
        return this.itemOptionGroup;
    }

    public final List<ItemOptionEntity> getItemOptions() {
        return this.itemOptions;
    }

    public int hashCode() {
        return (this.itemOptionGroup.hashCode() * 31) + this.itemOptions.hashCode();
    }

    public String toString() {
        return "ItemOptionGroupEntityWithItemOptionEntity(itemOptionGroup=" + this.itemOptionGroup + ", itemOptions=" + this.itemOptions + ")";
    }
}
