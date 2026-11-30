package com.disney.hkdluilib.view.column;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import j70.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J\u0010\u0010$\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0019J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0019J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u0019J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u0019J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u0019J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u0019JÔ\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u0019J\u0010\u00103\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b3\u0010'J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b:\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b;\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00108\u001a\u0004\b<\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\b>\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010?\u001a\u0004\b@\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\bA\u0010\u0019R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\bB\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\bC\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010D\u001a\u0004\bE\u0010'R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\bF\u0010\u0019R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\bG\u0010\u0019R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\bH\u0010\u0019R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u00108\u001a\u0004\bI\u0010\u0019R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\bJ\u0010\u0019R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\bK\u0010\u0019R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u00108\u001a\u0004\bL\u0010\u0019¨\u0006M"}, d2 = {"Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "", "", NotificationCenterActivity.NOTIFICATION_ID, "title", "subtitle", "description1", "", "description1IconResId", "Lu3/h;", "description1IconSizeDp", "thumbnailUrl", "thumbnailImageSizeDp", "rightAccessoryIconResId", "containerBorderColorResId", "containerContentDescription", "thumbnailUrlContentDescription", "subtitleContentDescription", "titleContentDescription", "description1IconContentDescription", "description1ContentDescription", "rightAccessoryContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;FLjava/lang/String;FLjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6-D9Ej5fM", "()F", "component6", "component7", "component8-D9Ej5fM", "component8", "component9", "component10", "()I", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy-4OCKviQ", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;FLjava/lang/String;FLjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "copy", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitle", "getSubtitle", "getDescription1", "Ljava/lang/Integer;", "getDescription1IconResId", "F", "getDescription1IconSizeDp-D9Ej5fM", "getThumbnailUrl", "getThumbnailImageSizeDp-D9Ej5fM", "getRightAccessoryIconResId", "I", "getContainerBorderColorResId", "getContainerContentDescription", "getThumbnailUrlContentDescription", "getSubtitleContentDescription", "getTitleContentDescription", "getDescription1IconContentDescription", "getDescription1ContentDescription", "getRightAccessoryContentDescription", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItemStatusRowDisplayModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemStatusRowDisplayModel.kt\ncom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,25:1\n113#2:26\n113#2:27\n*S KotlinDebug\n*F\n+ 1 ItemStatusRowDisplayModel.kt\ncom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel\n*L\n12#1:26\n14#1:27\n*E\n"})
public final /* data */ class ItemStatusRowDisplayModel {
    public static final int $stable = 0;
    private final int containerBorderColorResId;
    private final String containerContentDescription;
    private final String description1;
    private final String description1ContentDescription;
    private final String description1IconContentDescription;
    private final Integer description1IconResId;
    private final float description1IconSizeDp;
    private final String id;
    private final String rightAccessoryContentDescription;
    private final Integer rightAccessoryIconResId;
    private final String subtitle;
    private final String subtitleContentDescription;
    private final float thumbnailImageSizeDp;
    private final String thumbnailUrl;
    private final String thumbnailUrlContentDescription;
    private final String title;
    private final String titleContentDescription;

    public /* synthetic */ ItemStatusRowDisplayModel(String str, String str2, String str3, String str4, Integer num, float f, String str5, float f2, Integer num2, int i, String str6, String str7, String str8, String str9, String str10, String str11, String str12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, num, f, str5, f2, num2, i, str6, str7, str8, str9, str10, str11, str12);
    }

    /* JADX INFO: renamed from: copy-4OCKviQ$default, reason: not valid java name */
    public static /* synthetic */ ItemStatusRowDisplayModel m89copy4OCKviQ$default(ItemStatusRowDisplayModel itemStatusRowDisplayModel, String str, String str2, String str3, String str4, Integer num, float f, String str5, float f2, Integer num2, int i, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i2, Object obj) {
        String str13;
        String str14;
        String str15 = (i2 & 1) != 0 ? itemStatusRowDisplayModel.id : str;
        String str16 = (i2 & 2) != 0 ? itemStatusRowDisplayModel.title : str2;
        String str17 = (i2 & 4) != 0 ? itemStatusRowDisplayModel.subtitle : str3;
        String str18 = (i2 & 8) != 0 ? itemStatusRowDisplayModel.description1 : str4;
        Integer num3 = (i2 & 16) != 0 ? itemStatusRowDisplayModel.description1IconResId : num;
        float f3 = (i2 & 32) != 0 ? itemStatusRowDisplayModel.description1IconSizeDp : f;
        String str19 = (i2 & 64) != 0 ? itemStatusRowDisplayModel.thumbnailUrl : str5;
        float f4 = (i2 & Barcode.ITF) != 0 ? itemStatusRowDisplayModel.thumbnailImageSizeDp : f2;
        Integer num4 = (i2 & 256) != 0 ? itemStatusRowDisplayModel.rightAccessoryIconResId : num2;
        int i3 = (i2 & Barcode.UPC_A) != 0 ? itemStatusRowDisplayModel.containerBorderColorResId : i;
        String str20 = (i2 & Barcode.UPC_E) != 0 ? itemStatusRowDisplayModel.containerContentDescription : str6;
        String str21 = (i2 & Barcode.PDF417) != 0 ? itemStatusRowDisplayModel.thumbnailUrlContentDescription : str7;
        String str22 = (i2 & Barcode.AZTEC) != 0 ? itemStatusRowDisplayModel.subtitleContentDescription : str8;
        String str23 = (i2 & 8192) != 0 ? itemStatusRowDisplayModel.titleContentDescription : str9;
        String str24 = str15;
        String str25 = (i2 & 16384) != 0 ? itemStatusRowDisplayModel.description1IconContentDescription : str10;
        String str26 = (i2 & 32768) != 0 ? itemStatusRowDisplayModel.description1ContentDescription : str11;
        if ((i2 & 65536) != 0) {
            str14 = str26;
            str13 = itemStatusRowDisplayModel.rightAccessoryContentDescription;
        } else {
            str13 = str12;
            str14 = str26;
        }
        return itemStatusRowDisplayModel.m92copy4OCKviQ(str24, str16, str17, str18, num3, f3, str19, f4, num4, i3, str20, str21, str22, str23, str25, str14, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getContainerBorderColorResId() {
        return this.containerBorderColorResId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getThumbnailUrlContentDescription() {
        return this.thumbnailUrlContentDescription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDescription1IconContentDescription() {
        return this.description1IconContentDescription;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getDescription1ContentDescription() {
        return this.description1ContentDescription;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getRightAccessoryContentDescription() {
        return this.rightAccessoryContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription1() {
        return this.description1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDescription1IconResId() {
        return this.description1IconResId;
    }

    /* JADX INFO: renamed from: component6-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDescription1IconSizeDp() {
        return this.description1IconSizeDp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component8-D9Ej5fM, reason: not valid java name and from getter */
    public final float getThumbnailImageSizeDp() {
        return this.thumbnailImageSizeDp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getRightAccessoryIconResId() {
        return this.rightAccessoryIconResId;
    }

    /* JADX INFO: renamed from: copy-4OCKviQ, reason: not valid java name */
    public final ItemStatusRowDisplayModel m92copy4OCKviQ(String id, String title, String subtitle, String description1, Integer description1IconResId, float description1IconSizeDp, String thumbnailUrl, float thumbnailImageSizeDp, Integer rightAccessoryIconResId, int containerBorderColorResId, String containerContentDescription, String thumbnailUrlContentDescription, String subtitleContentDescription, String titleContentDescription, String description1IconContentDescription, String description1ContentDescription, String rightAccessoryContentDescription) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new ItemStatusRowDisplayModel(id, title, subtitle, description1, description1IconResId, description1IconSizeDp, thumbnailUrl, thumbnailImageSizeDp, rightAccessoryIconResId, containerBorderColorResId, containerContentDescription, thumbnailUrlContentDescription, subtitleContentDescription, titleContentDescription, description1IconContentDescription, description1ContentDescription, rightAccessoryContentDescription, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemStatusRowDisplayModel)) {
            return false;
        }
        ItemStatusRowDisplayModel itemStatusRowDisplayModel = (ItemStatusRowDisplayModel) other;
        return Intrinsics.areEqual(this.id, itemStatusRowDisplayModel.id) && Intrinsics.areEqual(this.title, itemStatusRowDisplayModel.title) && Intrinsics.areEqual(this.subtitle, itemStatusRowDisplayModel.subtitle) && Intrinsics.areEqual(this.description1, itemStatusRowDisplayModel.description1) && Intrinsics.areEqual(this.description1IconResId, itemStatusRowDisplayModel.description1IconResId) && h.l(this.description1IconSizeDp, itemStatusRowDisplayModel.description1IconSizeDp) && Intrinsics.areEqual(this.thumbnailUrl, itemStatusRowDisplayModel.thumbnailUrl) && h.l(this.thumbnailImageSizeDp, itemStatusRowDisplayModel.thumbnailImageSizeDp) && Intrinsics.areEqual(this.rightAccessoryIconResId, itemStatusRowDisplayModel.rightAccessoryIconResId) && this.containerBorderColorResId == itemStatusRowDisplayModel.containerBorderColorResId && Intrinsics.areEqual(this.containerContentDescription, itemStatusRowDisplayModel.containerContentDescription) && Intrinsics.areEqual(this.thumbnailUrlContentDescription, itemStatusRowDisplayModel.thumbnailUrlContentDescription) && Intrinsics.areEqual(this.subtitleContentDescription, itemStatusRowDisplayModel.subtitleContentDescription) && Intrinsics.areEqual(this.titleContentDescription, itemStatusRowDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.description1IconContentDescription, itemStatusRowDisplayModel.description1IconContentDescription) && Intrinsics.areEqual(this.description1ContentDescription, itemStatusRowDisplayModel.description1ContentDescription) && Intrinsics.areEqual(this.rightAccessoryContentDescription, itemStatusRowDisplayModel.rightAccessoryContentDescription);
    }

    public final int getContainerBorderColorResId() {
        return this.containerBorderColorResId;
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getDescription1() {
        return this.description1;
    }

    public final String getDescription1ContentDescription() {
        return this.description1ContentDescription;
    }

    public final String getDescription1IconContentDescription() {
        return this.description1IconContentDescription;
    }

    public final Integer getDescription1IconResId() {
        return this.description1IconResId;
    }

    /* JADX INFO: renamed from: getDescription1IconSizeDp-D9Ej5fM, reason: not valid java name */
    public final float m93getDescription1IconSizeDpD9Ej5fM() {
        return this.description1IconSizeDp;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRightAccessoryContentDescription() {
        return this.rightAccessoryContentDescription;
    }

    public final Integer getRightAccessoryIconResId() {
        return this.rightAccessoryIconResId;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    /* JADX INFO: renamed from: getThumbnailImageSizeDp-D9Ej5fM, reason: not valid java name */
    public final float m94getThumbnailImageSizeDpD9Ej5fM() {
        return this.thumbnailImageSizeDp;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getThumbnailUrlContentDescription() {
        return this.thumbnailUrlContentDescription;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description1;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.description1IconResId;
        int iHashCode5 = (((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + h.m(this.description1IconSizeDp)) * 31;
        String str4 = this.thumbnailUrl;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + h.m(this.thumbnailImageSizeDp)) * 31;
        Integer num2 = this.rightAccessoryIconResId;
        int iHashCode7 = (((iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.containerBorderColorResId)) * 31;
        String str5 = this.containerContentDescription;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.thumbnailUrlContentDescription;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subtitleContentDescription;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.titleContentDescription;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.description1IconContentDescription;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.description1ContentDescription;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.rightAccessoryContentDescription;
        return iHashCode13 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "ItemStatusRowDisplayModel(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", description1=" + this.description1 + ", description1IconResId=" + this.description1IconResId + ", description1IconSizeDp=" + h.n(this.description1IconSizeDp) + ", thumbnailUrl=" + this.thumbnailUrl + ", thumbnailImageSizeDp=" + h.n(this.thumbnailImageSizeDp) + ", rightAccessoryIconResId=" + this.rightAccessoryIconResId + ", containerBorderColorResId=" + this.containerBorderColorResId + ", containerContentDescription=" + this.containerContentDescription + ", thumbnailUrlContentDescription=" + this.thumbnailUrlContentDescription + ", subtitleContentDescription=" + this.subtitleContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", description1IconContentDescription=" + this.description1IconContentDescription + ", description1ContentDescription=" + this.description1ContentDescription + ", rightAccessoryContentDescription=" + this.rightAccessoryContentDescription + ")";
    }

    private ItemStatusRowDisplayModel(String str, String str2, String str3, String str4, Integer num, float f, String str5, float f2, Integer num2, int i, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
        this.description1 = str4;
        this.description1IconResId = num;
        this.description1IconSizeDp = f;
        this.thumbnailUrl = str5;
        this.thumbnailImageSizeDp = f2;
        this.rightAccessoryIconResId = num2;
        this.containerBorderColorResId = i;
        this.containerContentDescription = str6;
        this.thumbnailUrlContentDescription = str7;
        this.subtitleContentDescription = str8;
        this.titleContentDescription = str9;
        this.description1IconContentDescription = str10;
        this.description1ContentDescription = str11;
        this.rightAccessoryContentDescription = str12;
    }

    public /* synthetic */ ItemStatusRowDisplayModel(String str, String str2, String str3, String str4, Integer num, float f, String str5, float f2, Integer num2, int i, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? h.h(12) : f, (i2 & 64) != 0 ? null : str5, (i2 & Barcode.ITF) != 0 ? h.h(64) : f2, (i2 & 256) != 0 ? null : num2, (i2 & Barcode.UPC_A) != 0 ? c.hyperion_cool_gray_200 : i, (i2 & Barcode.UPC_E) != 0 ? null : str6, (i2 & Barcode.PDF417) != 0 ? null : str7, (i2 & Barcode.AZTEC) != 0 ? null : str8, (i2 & 8192) != 0 ? null : str9, (i2 & 16384) != 0 ? null : str10, (32768 & i2) != 0 ? null : str11, (i2 & 65536) != 0 ? null : str12, null);
    }
}
