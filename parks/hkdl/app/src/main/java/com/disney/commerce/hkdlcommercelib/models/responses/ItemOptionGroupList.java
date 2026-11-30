package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroupList;", C4Constants.LogDomain.DEFAULT, "itemOptionGroupName", C4Constants.LogDomain.DEFAULT, "itemOptionList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOption;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getItemOptionGroupName", "()Ljava/lang/String;", "getItemOptionList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ItemOptionGroupList {
    public static final int $stable = 8;
    private final String itemOptionGroupName;
    private final List<ItemOption> itemOptionList;

    public ItemOptionGroupList(String str, List<ItemOption> list) {
        Intrinsics.checkNotNullParameter(str, "itemOptionGroupName");
        Intrinsics.checkNotNullParameter(list, "itemOptionList");
        this.itemOptionGroupName = str;
        this.itemOptionList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemOptionGroupList copy$default(ItemOptionGroupList itemOptionGroupList, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = itemOptionGroupList.itemOptionGroupName;
        }
        if ((i & 2) != 0) {
            list = itemOptionGroupList.itemOptionList;
        }
        return itemOptionGroupList.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemOptionGroupName() {
        return this.itemOptionGroupName;
    }

    public final List<ItemOption> component2() {
        return this.itemOptionList;
    }

    public final ItemOptionGroupList copy(String itemOptionGroupName, List<ItemOption> itemOptionList) {
        Intrinsics.checkNotNullParameter(itemOptionGroupName, "itemOptionGroupName");
        Intrinsics.checkNotNullParameter(itemOptionList, "itemOptionList");
        return new ItemOptionGroupList(itemOptionGroupName, itemOptionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemOptionGroupList)) {
            return false;
        }
        ItemOptionGroupList itemOptionGroupList = (ItemOptionGroupList) other;
        return Intrinsics.areEqual(this.itemOptionGroupName, itemOptionGroupList.itemOptionGroupName) && Intrinsics.areEqual(this.itemOptionList, itemOptionGroupList.itemOptionList);
    }

    public final String getItemOptionGroupName() {
        return this.itemOptionGroupName;
    }

    public final List<ItemOption> getItemOptionList() {
        return this.itemOptionList;
    }

    public int hashCode() {
        return (this.itemOptionGroupName.hashCode() * 31) + this.itemOptionList.hashCode();
    }

    public String toString() {
        return "ItemOptionGroupList(itemOptionGroupName=" + this.itemOptionGroupName + ", itemOptionList=" + this.itemOptionList + ")";
    }
}
