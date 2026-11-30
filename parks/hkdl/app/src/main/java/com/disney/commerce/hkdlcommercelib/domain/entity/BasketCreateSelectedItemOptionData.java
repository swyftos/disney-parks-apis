package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketCreateSelectedItemOptionData;", C4Constants.LogDomain.DEFAULT, "itemOptionIds", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "parentItemOptionGroup", "parentItem", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getItemOptionIds", "()Ljava/util/List;", "getParentItemOptionGroup", "()Ljava/lang/String;", "getParentItem", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketCreateSelectedItemOptionData {
    public static final int $stable = 8;
    private final List<String> itemOptionIds;
    private final String parentItem;
    private final String parentItemOptionGroup;

    public BasketCreateSelectedItemOptionData(List<String> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(list, "itemOptionIds");
        Intrinsics.checkNotNullParameter(str, "parentItemOptionGroup");
        Intrinsics.checkNotNullParameter(str2, "parentItem");
        this.itemOptionIds = list;
        this.parentItemOptionGroup = str;
        this.parentItem = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketCreateSelectedItemOptionData copy$default(BasketCreateSelectedItemOptionData basketCreateSelectedItemOptionData, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = basketCreateSelectedItemOptionData.itemOptionIds;
        }
        if ((i & 2) != 0) {
            str = basketCreateSelectedItemOptionData.parentItemOptionGroup;
        }
        if ((i & 4) != 0) {
            str2 = basketCreateSelectedItemOptionData.parentItem;
        }
        return basketCreateSelectedItemOptionData.copy(list, str, str2);
    }

    public final List<String> component1() {
        return this.itemOptionIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentItemOptionGroup() {
        return this.parentItemOptionGroup;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParentItem() {
        return this.parentItem;
    }

    public final BasketCreateSelectedItemOptionData copy(List<String> itemOptionIds, String parentItemOptionGroup, String parentItem) {
        Intrinsics.checkNotNullParameter(itemOptionIds, "itemOptionIds");
        Intrinsics.checkNotNullParameter(parentItemOptionGroup, "parentItemOptionGroup");
        Intrinsics.checkNotNullParameter(parentItem, "parentItem");
        return new BasketCreateSelectedItemOptionData(itemOptionIds, parentItemOptionGroup, parentItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketCreateSelectedItemOptionData)) {
            return false;
        }
        BasketCreateSelectedItemOptionData basketCreateSelectedItemOptionData = (BasketCreateSelectedItemOptionData) other;
        return Intrinsics.areEqual(this.itemOptionIds, basketCreateSelectedItemOptionData.itemOptionIds) && Intrinsics.areEqual(this.parentItemOptionGroup, basketCreateSelectedItemOptionData.parentItemOptionGroup) && Intrinsics.areEqual(this.parentItem, basketCreateSelectedItemOptionData.parentItem);
    }

    public final List<String> getItemOptionIds() {
        return this.itemOptionIds;
    }

    public final String getParentItem() {
        return this.parentItem;
    }

    public final String getParentItemOptionGroup() {
        return this.parentItemOptionGroup;
    }

    public int hashCode() {
        return (((this.itemOptionIds.hashCode() * 31) + this.parentItemOptionGroup.hashCode()) * 31) + this.parentItem.hashCode();
    }

    public String toString() {
        return "BasketCreateSelectedItemOptionData(itemOptionIds=" + this.itemOptionIds + ", parentItemOptionGroup=" + this.parentItemOptionGroup + ", parentItem=" + this.parentItem + ")";
    }
}
