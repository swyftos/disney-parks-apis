package com.disney.commerce.hkdlcommercelib.models.database;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", C4Constants.LogDomain.DEFAULT, "itemOptionGroupEntityId", C4Constants.LogDomain.DEFAULT, "basketItemEntityId", C4Constants.LogDomain.DEFAULT, "parentItemId", C4Constants.LogDomain.DEFAULT, "parentItemOptionGroupId", "parentItemOptionEntityId", "<init>", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getItemOptionGroupEntityId", "()J", "getBasketItemEntityId", "()I", "getParentItemId", "()Ljava/lang/String;", "getParentItemOptionGroupId", "getParentItemOptionEntityId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntity;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ItemOptionGroupEntity {
    public static final int $stable = 0;
    private final int basketItemEntityId;
    private final long itemOptionGroupEntityId;
    private final String parentItemId;
    private final Long parentItemOptionEntityId;
    private final String parentItemOptionGroupId;

    public ItemOptionGroupEntity(long j, int i, String str, String str2, Long l) {
        Intrinsics.checkNotNullParameter(str, "parentItemId");
        Intrinsics.checkNotNullParameter(str2, "parentItemOptionGroupId");
        this.itemOptionGroupEntityId = j;
        this.basketItemEntityId = i;
        this.parentItemId = str;
        this.parentItemOptionGroupId = str2;
        this.parentItemOptionEntityId = l;
    }

    public static /* synthetic */ ItemOptionGroupEntity copy$default(ItemOptionGroupEntity itemOptionGroupEntity, long j, int i, String str, String str2, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = itemOptionGroupEntity.itemOptionGroupEntityId;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            i = itemOptionGroupEntity.basketItemEntityId;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = itemOptionGroupEntity.parentItemId;
        }
        String str3 = str;
        if ((i2 & 8) != 0) {
            str2 = itemOptionGroupEntity.parentItemOptionGroupId;
        }
        String str4 = str2;
        if ((i2 & 16) != 0) {
            l = itemOptionGroupEntity.parentItemOptionEntityId;
        }
        return itemOptionGroupEntity.copy(j2, i3, str3, str4, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getItemOptionGroupEntityId() {
        return this.itemOptionGroupEntityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBasketItemEntityId() {
        return this.basketItemEntityId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParentItemId() {
        return this.parentItemId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParentItemOptionGroupId() {
        return this.parentItemOptionGroupId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getParentItemOptionEntityId() {
        return this.parentItemOptionEntityId;
    }

    public final ItemOptionGroupEntity copy(long itemOptionGroupEntityId, int basketItemEntityId, String parentItemId, String parentItemOptionGroupId, Long parentItemOptionEntityId) {
        Intrinsics.checkNotNullParameter(parentItemId, "parentItemId");
        Intrinsics.checkNotNullParameter(parentItemOptionGroupId, "parentItemOptionGroupId");
        return new ItemOptionGroupEntity(itemOptionGroupEntityId, basketItemEntityId, parentItemId, parentItemOptionGroupId, parentItemOptionEntityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemOptionGroupEntity)) {
            return false;
        }
        ItemOptionGroupEntity itemOptionGroupEntity = (ItemOptionGroupEntity) other;
        return this.itemOptionGroupEntityId == itemOptionGroupEntity.itemOptionGroupEntityId && this.basketItemEntityId == itemOptionGroupEntity.basketItemEntityId && Intrinsics.areEqual(this.parentItemId, itemOptionGroupEntity.parentItemId) && Intrinsics.areEqual(this.parentItemOptionGroupId, itemOptionGroupEntity.parentItemOptionGroupId) && Intrinsics.areEqual(this.parentItemOptionEntityId, itemOptionGroupEntity.parentItemOptionEntityId);
    }

    public final int getBasketItemEntityId() {
        return this.basketItemEntityId;
    }

    public final long getItemOptionGroupEntityId() {
        return this.itemOptionGroupEntityId;
    }

    public final String getParentItemId() {
        return this.parentItemId;
    }

    public final Long getParentItemOptionEntityId() {
        return this.parentItemOptionEntityId;
    }

    public final String getParentItemOptionGroupId() {
        return this.parentItemOptionGroupId;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.itemOptionGroupEntityId) * 31) + Integer.hashCode(this.basketItemEntityId)) * 31) + this.parentItemId.hashCode()) * 31) + this.parentItemOptionGroupId.hashCode()) * 31;
        Long l = this.parentItemOptionEntityId;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "ItemOptionGroupEntity(itemOptionGroupEntityId=" + this.itemOptionGroupEntityId + ", basketItemEntityId=" + this.basketItemEntityId + ", parentItemId=" + this.parentItemId + ", parentItemOptionGroupId=" + this.parentItemOptionGroupId + ", parentItemOptionEntityId=" + this.parentItemOptionEntityId + ")";
    }

    public /* synthetic */ ItemOptionGroupEntity(long j, int i, String str, String str2, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, i, str, str2, (i2 & 16) != 0 ? null : l);
    }
}
