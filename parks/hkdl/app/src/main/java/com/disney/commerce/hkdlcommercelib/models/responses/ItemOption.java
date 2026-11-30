package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOption;", C4Constants.LogDomain.DEFAULT, "itemOptionName", C4Constants.LogDomain.DEFAULT, "itemOptionGroupList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ItemOptionGroupList;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getItemOptionName", "()Ljava/lang/String;", "getItemOptionGroupList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ItemOption {
    public static final int $stable = 8;
    private final List<ItemOptionGroupList> itemOptionGroupList;
    private final String itemOptionName;

    public ItemOption(String str, List<ItemOptionGroupList> list) {
        Intrinsics.checkNotNullParameter(str, "itemOptionName");
        this.itemOptionName = str;
        this.itemOptionGroupList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemOption copy$default(ItemOption itemOption, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = itemOption.itemOptionName;
        }
        if ((i & 2) != 0) {
            list = itemOption.itemOptionGroupList;
        }
        return itemOption.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemOptionName() {
        return this.itemOptionName;
    }

    public final List<ItemOptionGroupList> component2() {
        return this.itemOptionGroupList;
    }

    public final ItemOption copy(String itemOptionName, List<ItemOptionGroupList> itemOptionGroupList) {
        Intrinsics.checkNotNullParameter(itemOptionName, "itemOptionName");
        return new ItemOption(itemOptionName, itemOptionGroupList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemOption)) {
            return false;
        }
        ItemOption itemOption = (ItemOption) other;
        return Intrinsics.areEqual(this.itemOptionName, itemOption.itemOptionName) && Intrinsics.areEqual(this.itemOptionGroupList, itemOption.itemOptionGroupList);
    }

    public final List<ItemOptionGroupList> getItemOptionGroupList() {
        return this.itemOptionGroupList;
    }

    public final String getItemOptionName() {
        return this.itemOptionName;
    }

    public int hashCode() {
        int iHashCode = this.itemOptionName.hashCode() * 31;
        List<ItemOptionGroupList> list = this.itemOptionGroupList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ItemOption(itemOptionName=" + this.itemOptionName + ", itemOptionGroupList=" + this.itemOptionGroupList + ")";
    }
}
