package com.disney.hkdluilib.view.labelcontent;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import j70.d;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", "itemList", "", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "onClickItem", "Lkotlin/Function1;", "", "", "decorationSizeRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;I)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getItemList", "()Ljava/util/List;", "getOnClickItem", "()Lkotlin/jvm/functions/Function1;", "getDecorationSizeRes", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LabelContentListDisplayModel {
    public static final int $stable = 8;
    private final String contentDescriptionValue;
    private final int decorationSizeRes;
    private final String id;
    private final List<LabelContentDisplayModel> itemList;
    private final Function1<Integer, Unit> onClickItem;

    /* JADX WARN: Multi-variable type inference failed */
    public LabelContentListDisplayModel(String str, String str2, List<LabelContentDisplayModel> list, Function1<? super Integer, Unit> function1, int i) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.id = str;
        this.contentDescriptionValue = str2;
        this.itemList = list;
        this.onClickItem = function1;
        this.decorationSizeRes = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LabelContentListDisplayModel copy$default(LabelContentListDisplayModel labelContentListDisplayModel, String str, String str2, List list, Function1 function1, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = labelContentListDisplayModel.id;
        }
        if ((i2 & 2) != 0) {
            str2 = labelContentListDisplayModel.contentDescriptionValue;
        }
        if ((i2 & 4) != 0) {
            list = labelContentListDisplayModel.itemList;
        }
        if ((i2 & 8) != 0) {
            function1 = labelContentListDisplayModel.onClickItem;
        }
        if ((i2 & 16) != 0) {
            i = labelContentListDisplayModel.decorationSizeRes;
        }
        int i3 = i;
        List list2 = list;
        return labelContentListDisplayModel.copy(str, str2, list2, function1, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    public final List<LabelContentDisplayModel> component3() {
        return this.itemList;
    }

    public final Function1<Integer, Unit> component4() {
        return this.onClickItem;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDecorationSizeRes() {
        return this.decorationSizeRes;
    }

    public final LabelContentListDisplayModel copy(String id, String contentDescriptionValue, List<LabelContentDisplayModel> itemList, Function1<? super Integer, Unit> onClickItem, int decorationSizeRes) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new LabelContentListDisplayModel(id, contentDescriptionValue, itemList, onClickItem, decorationSizeRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelContentListDisplayModel)) {
            return false;
        }
        LabelContentListDisplayModel labelContentListDisplayModel = (LabelContentListDisplayModel) other;
        return Intrinsics.areEqual(this.id, labelContentListDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, labelContentListDisplayModel.contentDescriptionValue) && Intrinsics.areEqual(this.itemList, labelContentListDisplayModel.itemList) && Intrinsics.areEqual(this.onClickItem, labelContentListDisplayModel.onClickItem) && this.decorationSizeRes == labelContentListDisplayModel.decorationSizeRes;
    }

    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    public final int getDecorationSizeRes() {
        return this.decorationSizeRes;
    }

    public final String getId() {
        return this.id;
    }

    public final List<LabelContentDisplayModel> getItemList() {
        return this.itemList;
    }

    public final Function1<Integer, Unit> getOnClickItem() {
        return this.onClickItem;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.itemList.hashCode()) * 31;
        Function1<Integer, Unit> function1 = this.onClickItem;
        return ((iHashCode2 + (function1 != null ? function1.hashCode() : 0)) * 31) + Integer.hashCode(this.decorationSizeRes);
    }

    public String toString() {
        return "LabelContentListDisplayModel(id=" + this.id + ", contentDescriptionValue=" + this.contentDescriptionValue + ", itemList=" + this.itemList + ", onClickItem=" + this.onClickItem + ", decorationSizeRes=" + this.decorationSizeRes + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LabelContentListDisplayModel(String str, String str2, List list, Function1 function1, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i2 & 2) != 0 ? null : str2, list, (i2 & 8) != 0 ? null : function1, (i2 & 16) != 0 ? d.margin_normal : i);
    }
}
