package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.squareup.moshi.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/ItemOption;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "itemOptionName", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/ItemOptionGroupList;", "itemOptionGroupList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/hkdlfulfillment/data/model/ItemOption;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ItemOption {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String itemOptionName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List<ItemOptionGroupList> itemOptionGroupList;

    public ItemOption(@d(name = "itemOptionName") String str, @d(name = "itemOptionGroupList") List<ItemOptionGroupList> list) {
        Intrinsics.checkNotNullParameter(str, "itemOptionName");
        this.itemOptionName = str;
        this.itemOptionGroupList = list;
    }

    public final List<ItemOptionGroupList> a() {
        return this.itemOptionGroupList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getItemOptionName() {
        return this.itemOptionName;
    }

    public final ItemOption copy(@d(name = "itemOptionName") String itemOptionName, @d(name = "itemOptionGroupList") List<ItemOptionGroupList> itemOptionGroupList) {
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

    public int hashCode() {
        int iHashCode = this.itemOptionName.hashCode() * 31;
        List<ItemOptionGroupList> list = this.itemOptionGroupList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ItemOption(itemOptionName=" + this.itemOptionName + ", itemOptionGroupList=" + this.itemOptionGroupList + ")";
    }
}
