package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001f\u001a\u00020\u0007J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003JN\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u0011\u0010\u0010R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/AddInterestedFinderItemModel;", "", "isSelected", "", "isAdded", "orderFixed", "closeCopy", "", "group", "Lcom/disney/wdpro/myplanrevamp/model/GroupBean;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "<init>", "(ZZLjava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/GroupBean;Lcom/disney/wdpro/facilityui/model/FinderItem;)V", "()Z", "setSelected", "(Z)V", "setAdded", "getOrderFixed", "()Ljava/lang/Boolean;", "setOrderFixed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCloseCopy", "()Ljava/lang/String;", "setCloseCopy", "(Ljava/lang/String;)V", "getGroup", "()Lcom/disney/wdpro/myplanrevamp/model/GroupBean;", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "getGroupKey", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "(ZZLjava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/GroupBean;Lcom/disney/wdpro/facilityui/model/FinderItem;)Lcom/disney/wdpro/myplanrevamp/model/AddInterestedFinderItemModel;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AddInterestedFinderItemModel {
    private String closeCopy;
    private final FinderItem finderItem;
    private final GroupBean group;
    private boolean isAdded;
    private boolean isSelected;
    private Boolean orderFixed;

    public AddInterestedFinderItemModel(boolean z, boolean z2, Boolean bool, String str, GroupBean group, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.isSelected = z;
        this.isAdded = z2;
        this.orderFixed = bool;
        this.closeCopy = str;
        this.group = group;
        this.finderItem = finderItem;
    }

    public /* synthetic */ AddInterestedFinderItemModel(boolean z, boolean z2, Boolean bool, String str, GroupBean groupBean, FinderItem finderItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? "" : str, groupBean, finderItem);
    }

    public static /* synthetic */ AddInterestedFinderItemModel copy$default(AddInterestedFinderItemModel addInterestedFinderItemModel, boolean z, boolean z2, Boolean bool, String str, GroupBean groupBean, FinderItem finderItem, int i, Object obj) {
        if ((i & 1) != 0) {
            z = addInterestedFinderItemModel.isSelected;
        }
        if ((i & 2) != 0) {
            z2 = addInterestedFinderItemModel.isAdded;
        }
        if ((i & 4) != 0) {
            bool = addInterestedFinderItemModel.orderFixed;
        }
        if ((i & 8) != 0) {
            str = addInterestedFinderItemModel.closeCopy;
        }
        if ((i & 16) != 0) {
            groupBean = addInterestedFinderItemModel.group;
        }
        if ((i & 32) != 0) {
            finderItem = addInterestedFinderItemModel.finderItem;
        }
        GroupBean groupBean2 = groupBean;
        FinderItem finderItem2 = finderItem;
        return addInterestedFinderItemModel.copy(z, z2, bool, str, groupBean2, finderItem2);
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
    public final Boolean getOrderFixed() {
        return this.orderFixed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCloseCopy() {
        return this.closeCopy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GroupBean getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final AddInterestedFinderItemModel copy(boolean isSelected, boolean isAdded, Boolean orderFixed, String closeCopy, GroupBean group, FinderItem finderItem) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return new AddInterestedFinderItemModel(isSelected, isAdded, orderFixed, closeCopy, group, finderItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddInterestedFinderItemModel)) {
            return false;
        }
        AddInterestedFinderItemModel addInterestedFinderItemModel = (AddInterestedFinderItemModel) other;
        return this.isSelected == addInterestedFinderItemModel.isSelected && this.isAdded == addInterestedFinderItemModel.isAdded && Intrinsics.areEqual(this.orderFixed, addInterestedFinderItemModel.orderFixed) && Intrinsics.areEqual(this.closeCopy, addInterestedFinderItemModel.closeCopy) && Intrinsics.areEqual(this.group, addInterestedFinderItemModel.group) && Intrinsics.areEqual(this.finderItem, addInterestedFinderItemModel.finderItem);
    }

    public final String getCloseCopy() {
        return this.closeCopy;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final GroupBean getGroup() {
        return this.group;
    }

    public final String getGroupKey() {
        String name = this.group.getName();
        return name == null ? "" : name;
    }

    public final Boolean getOrderFixed() {
        return this.orderFixed;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isSelected) * 31) + Boolean.hashCode(this.isAdded)) * 31;
        Boolean bool = this.orderFixed;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.closeCopy;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.group.hashCode()) * 31) + this.finderItem.hashCode();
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

    public final void setOrderFixed(Boolean bool) {
        this.orderFixed = bool;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        return "AddInterestedFinderItemModel(isSelected=" + this.isSelected + ", isAdded=" + this.isAdded + ", orderFixed=" + this.orderFixed + ", closeCopy=" + this.closeCopy + ", group=" + this.group + ", finderItem=" + this.finderItem + ")";
    }
}
