package com.disney.wdpro.myplanrevamp.viewmodels;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000b\"\u0004\b\u000e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchFinderItemModel;", "", "isSelected", "", "isAdded", "closeCopy", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "<init>", "(ZZLjava/lang/String;Lcom/disney/wdpro/facilityui/model/FinderItem;)V", "()Z", "setSelected", "(Z)V", "setAdded", "getCloseCopy", "()Ljava/lang/String;", "setCloseCopy", "(Ljava/lang/String;)V", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanSearchFinderItemModel {
    private String closeCopy;
    private final FinderItem finderItem;
    private boolean isAdded;
    private boolean isSelected;

    public MyPlanSearchFinderItemModel(boolean z, boolean z2, String str, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.isSelected = z;
        this.isAdded = z2;
        this.closeCopy = str;
        this.finderItem = finderItem;
    }

    public /* synthetic */ MyPlanSearchFinderItemModel(boolean z, boolean z2, String str, FinderItem finderItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? "" : str, finderItem);
    }

    public static /* synthetic */ MyPlanSearchFinderItemModel copy$default(MyPlanSearchFinderItemModel myPlanSearchFinderItemModel, boolean z, boolean z2, String str, FinderItem finderItem, int i, Object obj) {
        if ((i & 1) != 0) {
            z = myPlanSearchFinderItemModel.isSelected;
        }
        if ((i & 2) != 0) {
            z2 = myPlanSearchFinderItemModel.isAdded;
        }
        if ((i & 4) != 0) {
            str = myPlanSearchFinderItemModel.closeCopy;
        }
        if ((i & 8) != 0) {
            finderItem = myPlanSearchFinderItemModel.finderItem;
        }
        return myPlanSearchFinderItemModel.copy(z, z2, str, finderItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAdded() {
        return this.isAdded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCloseCopy() {
        return this.closeCopy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final MyPlanSearchFinderItemModel copy(boolean isSelected, boolean isAdded, String closeCopy, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return new MyPlanSearchFinderItemModel(isSelected, isAdded, closeCopy, finderItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanSearchFinderItemModel)) {
            return false;
        }
        MyPlanSearchFinderItemModel myPlanSearchFinderItemModel = (MyPlanSearchFinderItemModel) other;
        return this.isSelected == myPlanSearchFinderItemModel.isSelected && this.isAdded == myPlanSearchFinderItemModel.isAdded && Intrinsics.areEqual(this.closeCopy, myPlanSearchFinderItemModel.closeCopy) && Intrinsics.areEqual(this.finderItem, myPlanSearchFinderItemModel.finderItem);
    }

    public final String getCloseCopy() {
        return this.closeCopy;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isSelected) * 31) + Boolean.hashCode(this.isAdded)) * 31;
        String str = this.closeCopy;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.finderItem.hashCode();
    }

    public final boolean isAdded() {
        return this.isAdded;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setAdded(boolean z) {
        this.isAdded = z;
    }

    public final void setCloseCopy(String str) {
        this.closeCopy = str;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "MyPlanSearchFinderItemModel(isSelected=" + this.isSelected + ", isAdded=" + this.isAdded + ", closeCopy=" + this.closeCopy + ", finderItem=" + this.finderItem + ")";
    }
}
