package com.disney.commerce.hkdlcommercelib.features.productdetail.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/SelectionGroupLvl2Selection;", C4Constants.LogDomain.DEFAULT, "isSelected", C4Constants.LogDomain.DEFAULT, "<init>", "(Z)V", "()Z", "setSelected", "component1", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SelectionGroupLvl2Selection {
    public static final int $stable = 8;
    private boolean isSelected;

    public SelectionGroupLvl2Selection() {
        this(false, 1, null);
    }

    public static /* synthetic */ SelectionGroupLvl2Selection copy$default(SelectionGroupLvl2Selection selectionGroupLvl2Selection, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = selectionGroupLvl2Selection.isSelected;
        }
        return selectionGroupLvl2Selection.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final SelectionGroupLvl2Selection copy(boolean isSelected) {
        return new SelectionGroupLvl2Selection(isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SelectionGroupLvl2Selection) && this.isSelected == ((SelectionGroupLvl2Selection) other).isSelected;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "SelectionGroupLvl2Selection(isSelected=" + this.isSelected + ")";
    }

    public SelectionGroupLvl2Selection(boolean z) {
        this.isSelected = z;
    }

    public /* synthetic */ SelectionGroupLvl2Selection(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
