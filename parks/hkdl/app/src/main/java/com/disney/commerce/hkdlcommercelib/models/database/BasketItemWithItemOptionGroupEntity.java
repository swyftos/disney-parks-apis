package com.disney.commerce.hkdlcommercelib.models.database;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemWithItemOptionGroupEntity;", C4Constants.LogDomain.DEFAULT, "basketItem", "Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "itemOptionGroups", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntityWithItemOptionEntity;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;Ljava/util/List;)V", "getBasketItem", "()Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", "getItemOptionGroups", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketItemWithItemOptionGroupEntity {
    public static final int $stable = 8;
    private final BasketItemEntity basketItem;
    private final List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroups;

    public BasketItemWithItemOptionGroupEntity(BasketItemEntity basketItemEntity, List<ItemOptionGroupEntityWithItemOptionEntity> list) {
        Intrinsics.checkNotNullParameter(basketItemEntity, "basketItem");
        Intrinsics.checkNotNullParameter(list, "itemOptionGroups");
        this.basketItem = basketItemEntity;
        this.itemOptionGroups = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketItemWithItemOptionGroupEntity copy$default(BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity, BasketItemEntity basketItemEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            basketItemEntity = basketItemWithItemOptionGroupEntity.basketItem;
        }
        if ((i & 2) != 0) {
            list = basketItemWithItemOptionGroupEntity.itemOptionGroups;
        }
        return basketItemWithItemOptionGroupEntity.copy(basketItemEntity, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BasketItemEntity getBasketItem() {
        return this.basketItem;
    }

    public final List<ItemOptionGroupEntityWithItemOptionEntity> component2() {
        return this.itemOptionGroups;
    }

    public final BasketItemWithItemOptionGroupEntity copy(BasketItemEntity basketItem, List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroups) {
        Intrinsics.checkNotNullParameter(basketItem, "basketItem");
        Intrinsics.checkNotNullParameter(itemOptionGroups, "itemOptionGroups");
        return new BasketItemWithItemOptionGroupEntity(basketItem, itemOptionGroups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketItemWithItemOptionGroupEntity)) {
            return false;
        }
        BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity = (BasketItemWithItemOptionGroupEntity) other;
        return Intrinsics.areEqual(this.basketItem, basketItemWithItemOptionGroupEntity.basketItem) && Intrinsics.areEqual(this.itemOptionGroups, basketItemWithItemOptionGroupEntity.itemOptionGroups);
    }

    public final BasketItemEntity getBasketItem() {
        return this.basketItem;
    }

    public final List<ItemOptionGroupEntityWithItemOptionEntity> getItemOptionGroups() {
        return this.itemOptionGroups;
    }

    public int hashCode() {
        return (this.basketItem.hashCode() * 31) + this.itemOptionGroups.hashCode();
    }

    public String toString() {
        return "BasketItemWithItemOptionGroupEntity(basketItem=" + this.basketItem + ", itemOptionGroups=" + this.itemOptionGroups + ")";
    }
}
