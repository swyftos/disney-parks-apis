package com.disney.hkdluilib.view.selectorrow;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/hkdluilib/view/selectorrow/CircleOptionSelectorRowComposeDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "remark", "listOfOptionItem", "", "Lcom/disney/hkdluilib/view/selectorrow/OptionCircleButtonDisplayModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getRemark", "getListOfOptionItem", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CircleOptionSelectorRowComposeDisplayModel {
    public static final int $stable = 8;
    private final String id;
    private final List<OptionCircleButtonDisplayModel> listOfOptionItem;
    private final String remark;

    public CircleOptionSelectorRowComposeDisplayModel(String str, String str2, List<OptionCircleButtonDisplayModel> list) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(list, "listOfOptionItem");
        this.id = str;
        this.remark = str2;
        this.listOfOptionItem = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CircleOptionSelectorRowComposeDisplayModel copy$default(CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = circleOptionSelectorRowComposeDisplayModel.id;
        }
        if ((i & 2) != 0) {
            str2 = circleOptionSelectorRowComposeDisplayModel.remark;
        }
        if ((i & 4) != 0) {
            list = circleOptionSelectorRowComposeDisplayModel.listOfOptionItem;
        }
        return circleOptionSelectorRowComposeDisplayModel.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    public final List<OptionCircleButtonDisplayModel> component3() {
        return this.listOfOptionItem;
    }

    public final CircleOptionSelectorRowComposeDisplayModel copy(String id, String remark, List<OptionCircleButtonDisplayModel> listOfOptionItem) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(listOfOptionItem, "listOfOptionItem");
        return new CircleOptionSelectorRowComposeDisplayModel(id, remark, listOfOptionItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircleOptionSelectorRowComposeDisplayModel)) {
            return false;
        }
        CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel = (CircleOptionSelectorRowComposeDisplayModel) other;
        return Intrinsics.areEqual(this.id, circleOptionSelectorRowComposeDisplayModel.id) && Intrinsics.areEqual(this.remark, circleOptionSelectorRowComposeDisplayModel.remark) && Intrinsics.areEqual(this.listOfOptionItem, circleOptionSelectorRowComposeDisplayModel.listOfOptionItem);
    }

    public final String getId() {
        return this.id;
    }

    public final List<OptionCircleButtonDisplayModel> getListOfOptionItem() {
        return this.listOfOptionItem;
    }

    public final String getRemark() {
        return this.remark;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.remark;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.listOfOptionItem.hashCode();
    }

    public String toString() {
        return "CircleOptionSelectorRowComposeDisplayModel(id=" + this.id + ", remark=" + this.remark + ", listOfOptionItem=" + this.listOfOptionItem + ")";
    }

    public /* synthetic */ CircleOptionSelectorRowComposeDisplayModel(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, list);
    }
}
