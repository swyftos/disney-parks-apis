package com.disney.commerce.hkdlcommercelib.models.database;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/database/ParentItemOptionEntity;", C4Constants.LogDomain.DEFAULT, "itemOptionGroup", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", "itemOption", "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;)V", "getItemOptionGroup", "()Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", "getItemOption", "()Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionEntity;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ParentItemOptionEntity {
    public static final int $stable = 0;
    private final ItemOptionEntity itemOption;
    private final ItemOptionGroupEntity itemOptionGroup;

    public ParentItemOptionEntity(ItemOptionGroupEntity itemOptionGroupEntity, ItemOptionEntity itemOptionEntity) {
        Intrinsics.checkNotNullParameter(itemOptionGroupEntity, "itemOptionGroup");
        Intrinsics.checkNotNullParameter(itemOptionEntity, "itemOption");
        this.itemOptionGroup = itemOptionGroupEntity;
        this.itemOption = itemOptionEntity;
    }

    public static /* synthetic */ ParentItemOptionEntity copy$default(ParentItemOptionEntity parentItemOptionEntity, ItemOptionGroupEntity itemOptionGroupEntity, ItemOptionEntity itemOptionEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            itemOptionGroupEntity = parentItemOptionEntity.itemOptionGroup;
        }
        if ((i & 2) != 0) {
            itemOptionEntity = parentItemOptionEntity.itemOption;
        }
        return parentItemOptionEntity.copy(itemOptionGroupEntity, itemOptionEntity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItemOptionGroupEntity getItemOptionGroup() {
        return this.itemOptionGroup;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ItemOptionEntity getItemOption() {
        return this.itemOption;
    }

    public final ParentItemOptionEntity copy(ItemOptionGroupEntity itemOptionGroup, ItemOptionEntity itemOption) {
        Intrinsics.checkNotNullParameter(itemOptionGroup, "itemOptionGroup");
        Intrinsics.checkNotNullParameter(itemOption, "itemOption");
        return new ParentItemOptionEntity(itemOptionGroup, itemOption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentItemOptionEntity)) {
            return false;
        }
        ParentItemOptionEntity parentItemOptionEntity = (ParentItemOptionEntity) other;
        return Intrinsics.areEqual(this.itemOptionGroup, parentItemOptionEntity.itemOptionGroup) && Intrinsics.areEqual(this.itemOption, parentItemOptionEntity.itemOption);
    }

    public final ItemOptionEntity getItemOption() {
        return this.itemOption;
    }

    public final ItemOptionGroupEntity getItemOptionGroup() {
        return this.itemOptionGroup;
    }

    public int hashCode() {
        return (this.itemOptionGroup.hashCode() * 31) + this.itemOption.hashCode();
    }

    public String toString() {
        return "ParentItemOptionEntity(itemOptionGroup=" + this.itemOptionGroup + ", itemOption=" + this.itemOption + ")";
    }
}
