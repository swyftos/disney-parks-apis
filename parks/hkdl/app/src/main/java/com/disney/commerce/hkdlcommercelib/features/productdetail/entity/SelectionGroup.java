package com.disney.commerce.hkdlcommercelib.features.productdetail.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÆ\u0003J/\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroup;", C4Constants.LogDomain.DEFAULT, "type", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupType;", "options", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupLvl1Selection;", "extra", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupType;Ljava/util/List;Ljava/lang/Object;)V", "getType", "()Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupType;", "setType", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupType;)V", "getOptions", "()Ljava/util/List;", "setOptions", "(Ljava/util/List;)V", "getExtra", "()Ljava/lang/Object;", "setExtra", "(Ljava/lang/Object;)V", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SelectionGroup {
    public static final int $stable = 8;
    private Object extra;
    private List<SelectionGroupLvl1Selection> options;
    private SelectionGroupType type;

    public SelectionGroup() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectionGroup copy$default(SelectionGroup selectionGroup, SelectionGroupType selectionGroupType, List list, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            selectionGroupType = selectionGroup.type;
        }
        if ((i & 2) != 0) {
            list = selectionGroup.options;
        }
        if ((i & 4) != 0) {
            obj = selectionGroup.extra;
        }
        return selectionGroup.copy(selectionGroupType, list, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SelectionGroupType getType() {
        return this.type;
    }

    public final List<SelectionGroupLvl1Selection> component2() {
        return this.options;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getExtra() {
        return this.extra;
    }

    public final SelectionGroup copy(SelectionGroupType type, List<SelectionGroupLvl1Selection> options, Object extra) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(options, "options");
        return new SelectionGroup(type, options, extra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectionGroup)) {
            return false;
        }
        SelectionGroup selectionGroup = (SelectionGroup) other;
        return this.type == selectionGroup.type && Intrinsics.areEqual(this.options, selectionGroup.options) && Intrinsics.areEqual(this.extra, selectionGroup.extra);
    }

    public final Object getExtra() {
        return this.extra;
    }

    public final List<SelectionGroupLvl1Selection> getOptions() {
        return this.options;
    }

    public final SelectionGroupType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.options.hashCode()) * 31;
        Object obj = this.extra;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final void setExtra(Object obj) {
        this.extra = obj;
    }

    public final void setOptions(List<SelectionGroupLvl1Selection> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.options = list;
    }

    public final void setType(SelectionGroupType selectionGroupType) {
        Intrinsics.checkNotNullParameter(selectionGroupType, "<set-?>");
        this.type = selectionGroupType;
    }

    public String toString() {
        return "SelectionGroup(type=" + this.type + ", options=" + this.options + ", extra=" + this.extra + ")";
    }

    public SelectionGroup(SelectionGroupType selectionGroupType, List<SelectionGroupLvl1Selection> list, Object obj) {
        Intrinsics.checkNotNullParameter(selectionGroupType, "type");
        Intrinsics.checkNotNullParameter(list, "options");
        this.type = selectionGroupType;
        this.options = list;
        this.extra = obj;
    }

    public /* synthetic */ SelectionGroup(SelectionGroupType selectionGroupType, List list, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SelectionGroupType.OPTION : selectionGroupType, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : obj);
    }
}
