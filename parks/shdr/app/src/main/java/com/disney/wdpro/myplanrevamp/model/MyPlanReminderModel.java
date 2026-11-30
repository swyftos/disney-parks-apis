package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J;\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\rR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "Ljava/io/Serializable;", "itemType", "", "isTheaterShow", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "showTimes", "", "<init>", "(Ljava/lang/String;ZLcom/disney/wdpro/facilityui/model/FinderItem;Ljava/util/List;)V", "getItemType", "()Ljava/lang/String;", "()Z", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "getShowTimes", "()Ljava/util/List;", "isShowTip", "setShowTip", "(Z)V", "selectTimes", "", "getSelectTimes", "facilityId", "getFacilityId", "isWishItem", "()Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanReminderModel implements Serializable {
    private final FinderItem finderItem;
    private boolean isShowTip;
    private final boolean isTheaterShow;
    private final String itemType;
    private final List<String> selectTimes;
    private final List<String> showTimes;

    public MyPlanReminderModel(String str, boolean z, FinderItem finderItem, List<String> list) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.itemType = str;
        this.isTheaterShow = z;
        this.finderItem = finderItem;
        this.showTimes = list;
        ArrayList arrayList = new ArrayList();
        this.selectTimes = arrayList;
        arrayList.clear();
    }

    public /* synthetic */ MyPlanReminderModel(String str, boolean z, FinderItem finderItem, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, finderItem, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyPlanReminderModel copy$default(MyPlanReminderModel myPlanReminderModel, String str, boolean z, FinderItem finderItem, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanReminderModel.itemType;
        }
        if ((i & 2) != 0) {
            z = myPlanReminderModel.isTheaterShow;
        }
        if ((i & 4) != 0) {
            finderItem = myPlanReminderModel.finderItem;
        }
        if ((i & 8) != 0) {
            list = myPlanReminderModel.showTimes;
        }
        return myPlanReminderModel.copy(str, z, finderItem, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsTheaterShow() {
        return this.isTheaterShow;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final List<String> component4() {
        return this.showTimes;
    }

    public final MyPlanReminderModel copy(String itemType, boolean isTheaterShow, FinderItem finderItem, List<String> showTimes) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return new MyPlanReminderModel(itemType, isTheaterShow, finderItem, showTimes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanReminderModel)) {
            return false;
        }
        MyPlanReminderModel myPlanReminderModel = (MyPlanReminderModel) other;
        return Intrinsics.areEqual(this.itemType, myPlanReminderModel.itemType) && this.isTheaterShow == myPlanReminderModel.isTheaterShow && Intrinsics.areEqual(this.finderItem, myPlanReminderModel.finderItem) && Intrinsics.areEqual(this.showTimes, myPlanReminderModel.showTimes);
    }

    public final String getFacilityId() {
        String id = this.finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final List<String> getSelectTimes() {
        return this.selectTimes;
    }

    public final List<String> getShowTimes() {
        return this.showTimes;
    }

    public int hashCode() {
        String str = this.itemType;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isTheaterShow)) * 31) + this.finderItem.hashCode()) * 31;
        List<String> list = this.showTimes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isShowTip, reason: from getter */
    public final boolean getIsShowTip() {
        return this.isShowTip;
    }

    public final boolean isTheaterShow() {
        return this.isTheaterShow;
    }

    public final Boolean isWishItem() {
        String str = this.itemType;
        if (Intrinsics.areEqual(str, MyPlanConstants.WISH_ITEM_KEY)) {
            return Boolean.TRUE;
        }
        if (Intrinsics.areEqual(str, MyPlanConstants.PURCHASE_ITEM_KEY)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final void setShowTip(boolean z) {
        this.isShowTip = z;
    }

    public String toString() {
        return "MyPlanReminderModel(itemType=" + this.itemType + ", isTheaterShow=" + this.isTheaterShow + ", finderItem=" + this.finderItem + ", showTimes=" + this.showTimes + ")";
    }
}
