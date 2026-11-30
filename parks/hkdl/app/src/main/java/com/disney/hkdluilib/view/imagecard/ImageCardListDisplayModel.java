package com.disney.hkdluilib.view.imagecard;

import com.disney.hkdluilib.R;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/hkdluilib/view/imagecard/ImageCardListDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", "itemDecorationEnd", "", "maxImageSize", "itemList", "", "Lcom/disney/hkdluilib/view/imagecard/ImageCardDisplayModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getItemDecorationEnd", "()I", "getMaxImageSize", "getItemList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageCardListDisplayModel {
    public static final int $stable = 8;
    private final String contentDescriptionValue;
    private final String id;
    private final int itemDecorationEnd;
    private final List<ImageCardDisplayModel> itemList;
    private final int maxImageSize;

    public ImageCardListDisplayModel(String str, String str2, int i, int i2, List<ImageCardDisplayModel> list) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.id = str;
        this.contentDescriptionValue = str2;
        this.itemDecorationEnd = i;
        this.maxImageSize = i2;
        this.itemList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageCardListDisplayModel copy$default(ImageCardListDisplayModel imageCardListDisplayModel, String str, String str2, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = imageCardListDisplayModel.id;
        }
        if ((i3 & 2) != 0) {
            str2 = imageCardListDisplayModel.contentDescriptionValue;
        }
        if ((i3 & 4) != 0) {
            i = imageCardListDisplayModel.itemDecorationEnd;
        }
        if ((i3 & 8) != 0) {
            i2 = imageCardListDisplayModel.maxImageSize;
        }
        if ((i3 & 16) != 0) {
            list = imageCardListDisplayModel.itemList;
        }
        List list2 = list;
        int i4 = i;
        return imageCardListDisplayModel.copy(str, str2, i4, i2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getItemDecorationEnd() {
        return this.itemDecorationEnd;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxImageSize() {
        return this.maxImageSize;
    }

    public final List<ImageCardDisplayModel> component5() {
        return this.itemList;
    }

    public final ImageCardListDisplayModel copy(String id, String contentDescriptionValue, int itemDecorationEnd, int maxImageSize, List<ImageCardDisplayModel> itemList) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new ImageCardListDisplayModel(id, contentDescriptionValue, itemDecorationEnd, maxImageSize, itemList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCardListDisplayModel)) {
            return false;
        }
        ImageCardListDisplayModel imageCardListDisplayModel = (ImageCardListDisplayModel) other;
        return Intrinsics.areEqual(this.id, imageCardListDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, imageCardListDisplayModel.contentDescriptionValue) && this.itemDecorationEnd == imageCardListDisplayModel.itemDecorationEnd && this.maxImageSize == imageCardListDisplayModel.maxImageSize && Intrinsics.areEqual(this.itemList, imageCardListDisplayModel.itemList);
    }

    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    public final String getId() {
        return this.id;
    }

    public final int getItemDecorationEnd() {
        return this.itemDecorationEnd;
    }

    public final List<ImageCardDisplayModel> getItemList() {
        return this.itemList;
    }

    public final int getMaxImageSize() {
        return this.maxImageSize;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.itemDecorationEnd)) * 31) + Integer.hashCode(this.maxImageSize)) * 31) + this.itemList.hashCode();
    }

    public String toString() {
        return "ImageCardListDisplayModel(id=" + this.id + ", contentDescriptionValue=" + this.contentDescriptionValue + ", itemDecorationEnd=" + this.itemDecorationEnd + ", maxImageSize=" + this.maxImageSize + ", itemList=" + this.itemList + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageCardListDisplayModel(String str, String str2, int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? R.dimen.decoration_10_dp : i, (i3 & 8) != 0 ? 3 : i2, list);
    }
}
