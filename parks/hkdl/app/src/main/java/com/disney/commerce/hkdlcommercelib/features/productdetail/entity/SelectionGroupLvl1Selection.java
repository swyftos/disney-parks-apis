package com.disney.commerce.hkdlcommercelib.features.productdetail.entity;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupLvl1Selection;", C4Constants.LogDomain.DEFAULT, "isSelected", C4Constants.LogDomain.DEFAULT, "options", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupLvl2Selection;", "extra", "<init>", "(ZLjava/util/List;Ljava/lang/Object;)V", "()Z", "setSelected", "(Z)V", "getOptions", "()Ljava/util/List;", "setOptions", "(Ljava/util/List;)V", "getExtra", "()Ljava/lang/Object;", "setExtra", "(Ljava/lang/Object;)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SelectionGroupLvl1Selection {
    public static final int $stable = 8;
    private Object extra;
    private boolean isSelected;
    private List<SelectionGroupLvl2Selection> options;

    public SelectionGroupLvl1Selection() {
        this(false, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectionGroupLvl1Selection copy$default(SelectionGroupLvl1Selection selectionGroupLvl1Selection, boolean z, List list, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            z = selectionGroupLvl1Selection.isSelected;
        }
        if ((i & 2) != 0) {
            list = selectionGroupLvl1Selection.options;
        }
        if ((i & 4) != 0) {
            obj = selectionGroupLvl1Selection.extra;
        }
        return selectionGroupLvl1Selection.copy(z, list, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final List<SelectionGroupLvl2Selection> component2() {
        return this.options;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getExtra() {
        return this.extra;
    }

    public final SelectionGroupLvl1Selection copy(boolean isSelected, List<SelectionGroupLvl2Selection> options, Object extra) {
        return new SelectionGroupLvl1Selection(isSelected, options, extra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectionGroupLvl1Selection)) {
            return false;
        }
        SelectionGroupLvl1Selection selectionGroupLvl1Selection = (SelectionGroupLvl1Selection) other;
        return this.isSelected == selectionGroupLvl1Selection.isSelected && Intrinsics.areEqual(this.options, selectionGroupLvl1Selection.options) && Intrinsics.areEqual(this.extra, selectionGroupLvl1Selection.extra);
    }

    public final Object getExtra() {
        return this.extra;
    }

    public final List<SelectionGroupLvl2Selection> getOptions() {
        return this.options;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSelected) * 31;
        List<SelectionGroupLvl2Selection> list = this.options;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.extra;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setExtra(Object obj) {
        this.extra = obj;
    }

    public final void setOptions(List<SelectionGroupLvl2Selection> list) {
        this.options = list;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "SelectionGroupLvl1Selection(isSelected=" + this.isSelected + ", options=" + this.options + ", extra=" + this.extra + ")";
    }

    public SelectionGroupLvl1Selection(boolean z, List<SelectionGroupLvl2Selection> list, Object obj) {
        this.isSelected = z;
        this.options = list;
        this.extra = obj;
    }

    public /* synthetic */ SelectionGroupLvl1Selection(boolean z, List list, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : obj);
    }
}
