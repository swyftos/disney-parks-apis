package com.disney.hkdluilib.view.noticebar;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import j70.c;
import j70.d;
import j70.f;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\bF\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\b\b\u0003\u0010\u0014\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\f\u0012\b\b\u0003\u0010\u0016\u001a\u00020\f\u0012\b\b\u0003\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\b\b\u0003\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u000fHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010)J\t\u0010J\u001a\u00020\fHÆ\u0003J\t\u0010K\u001a\u00020\fHÆ\u0003J\t\u0010L\u001a\u00020\fHÆ\u0003J\t\u0010M\u001a\u00020\fHÆ\u0003J\t\u0010N\u001a\u00020\fHÆ\u0003J\t\u0010O\u001a\u00020\fHÆ\u0003J\t\u0010P\u001a\u00020\fHÆ\u0003J\t\u0010Q\u001a\u00020\fHÆ\u0003J\t\u0010R\u001a\u00020\fHÆ\u0003J\u008c\u0002\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\b\u0003\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0003\u0010\u0016\u001a\u00020\f2\b\b\u0003\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0003\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020\fHÖ\u0001J\t\u0010Y\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010*\u001a\u0004\b1\u0010)R\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0015\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0011\u0010\u0016\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0011\u0010\u0017\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b6\u00103R\u0011\u0010\u0018\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b7\u00103R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b8\u00103R\u0011\u0010\u001a\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b9\u00103R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u0011\u0010\u001c\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b;\u00103¨\u0006Z"}, d2 = {"Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "containerContentDescriptionValue", "titleContentDescriptionValue", "showMoreContentDescriptionValue", "showLessContentDescriptionValue", "descriptionContentDescriptionValue", "icon", "Landroid/graphics/drawable/Drawable;", "iconBackgroundColorRes", "", "iconContentDescriptionValue", "title", "", ResortConfigurationModel.MB_DESC_KEY, "showMoreText", "showLessText", "backgroundColorRes", "titleFontSizeRes", "titleFontColorRes", "titleFontTypeRes", "descriptionFontSizeRes", "descriptionFontColorRes", "descriptionFontTypeRes", "showTextFontColorRes", "showTextFontSizeRes", "showTextFontTypeRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;IIIIIIIII)V", "getId", "()Ljava/lang/String;", "getContainerContentDescriptionValue", "getTitleContentDescriptionValue", "getShowMoreContentDescriptionValue", "getShowLessContentDescriptionValue", "getDescriptionContentDescriptionValue", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getIconBackgroundColorRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconContentDescriptionValue", "getTitle", "()Ljava/lang/CharSequence;", "getDescription", "getShowMoreText", "getShowLessText", "getBackgroundColorRes", "getTitleFontSizeRes", "()I", "getTitleFontColorRes", "getTitleFontTypeRes", "getDescriptionFontSizeRes", "getDescriptionFontColorRes", "getDescriptionFontTypeRes", "getShowTextFontColorRes", "getShowTextFontSizeRes", "getShowTextFontTypeRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;IIIIIIIII)Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NoticeBarDisplayModel {
    public static final int $stable = 8;
    private final Integer backgroundColorRes;
    private final String containerContentDescriptionValue;
    private final CharSequence description;
    private final String descriptionContentDescriptionValue;
    private final int descriptionFontColorRes;
    private final int descriptionFontSizeRes;
    private final int descriptionFontTypeRes;
    private final Drawable icon;
    private final Integer iconBackgroundColorRes;
    private final String iconContentDescriptionValue;
    private final String id;
    private final String showLessContentDescriptionValue;
    private final CharSequence showLessText;
    private final String showMoreContentDescriptionValue;
    private final CharSequence showMoreText;
    private final int showTextFontColorRes;
    private final int showTextFontSizeRes;
    private final int showTextFontTypeRes;
    private final CharSequence title;
    private final String titleContentDescriptionValue;
    private final int titleFontColorRes;
    private final int titleFontSizeRes;
    private final int titleFontTypeRes;

    public NoticeBarDisplayModel(String str, String str2, String str3, String str4, String str5, String str6, Drawable drawable, Integer num, String str7, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Integer num2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(charSequence, "title");
        this.id = str;
        this.containerContentDescriptionValue = str2;
        this.titleContentDescriptionValue = str3;
        this.showMoreContentDescriptionValue = str4;
        this.showLessContentDescriptionValue = str5;
        this.descriptionContentDescriptionValue = str6;
        this.icon = drawable;
        this.iconBackgroundColorRes = num;
        this.iconContentDescriptionValue = str7;
        this.title = charSequence;
        this.description = charSequence2;
        this.showMoreText = charSequence3;
        this.showLessText = charSequence4;
        this.backgroundColorRes = num2;
        this.titleFontSizeRes = i;
        this.titleFontColorRes = i2;
        this.titleFontTypeRes = i3;
        this.descriptionFontSizeRes = i4;
        this.descriptionFontColorRes = i5;
        this.descriptionFontTypeRes = i6;
        this.showTextFontColorRes = i7;
        this.showTextFontSizeRes = i8;
        this.showTextFontTypeRes = i9;
    }

    public static /* synthetic */ NoticeBarDisplayModel copy$default(NoticeBarDisplayModel noticeBarDisplayModel, String str, String str2, String str3, String str4, String str5, String str6, Drawable drawable, Integer num, String str7, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Integer num2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Object obj) {
        int i11;
        int i12;
        String str8 = (i10 & 1) != 0 ? noticeBarDisplayModel.id : str;
        String str9 = (i10 & 2) != 0 ? noticeBarDisplayModel.containerContentDescriptionValue : str2;
        String str10 = (i10 & 4) != 0 ? noticeBarDisplayModel.titleContentDescriptionValue : str3;
        String str11 = (i10 & 8) != 0 ? noticeBarDisplayModel.showMoreContentDescriptionValue : str4;
        String str12 = (i10 & 16) != 0 ? noticeBarDisplayModel.showLessContentDescriptionValue : str5;
        String str13 = (i10 & 32) != 0 ? noticeBarDisplayModel.descriptionContentDescriptionValue : str6;
        Drawable drawable2 = (i10 & 64) != 0 ? noticeBarDisplayModel.icon : drawable;
        Integer num3 = (i10 & Barcode.ITF) != 0 ? noticeBarDisplayModel.iconBackgroundColorRes : num;
        String str14 = (i10 & 256) != 0 ? noticeBarDisplayModel.iconContentDescriptionValue : str7;
        CharSequence charSequence5 = (i10 & Barcode.UPC_A) != 0 ? noticeBarDisplayModel.title : charSequence;
        CharSequence charSequence6 = (i10 & Barcode.UPC_E) != 0 ? noticeBarDisplayModel.description : charSequence2;
        CharSequence charSequence7 = (i10 & Barcode.PDF417) != 0 ? noticeBarDisplayModel.showMoreText : charSequence3;
        CharSequence charSequence8 = (i10 & Barcode.AZTEC) != 0 ? noticeBarDisplayModel.showLessText : charSequence4;
        Integer num4 = (i10 & 8192) != 0 ? noticeBarDisplayModel.backgroundColorRes : num2;
        String str15 = str8;
        int i13 = (i10 & 16384) != 0 ? noticeBarDisplayModel.titleFontSizeRes : i;
        int i14 = (i10 & 32768) != 0 ? noticeBarDisplayModel.titleFontColorRes : i2;
        int i15 = (i10 & 65536) != 0 ? noticeBarDisplayModel.titleFontTypeRes : i3;
        int i16 = (i10 & 131072) != 0 ? noticeBarDisplayModel.descriptionFontSizeRes : i4;
        int i17 = (i10 & 262144) != 0 ? noticeBarDisplayModel.descriptionFontColorRes : i5;
        int i18 = (i10 & 524288) != 0 ? noticeBarDisplayModel.descriptionFontTypeRes : i6;
        int i19 = (i10 & 1048576) != 0 ? noticeBarDisplayModel.showTextFontColorRes : i7;
        int i20 = (i10 & 2097152) != 0 ? noticeBarDisplayModel.showTextFontSizeRes : i8;
        if ((i10 & 4194304) != 0) {
            i12 = i20;
            i11 = noticeBarDisplayModel.showTextFontTypeRes;
        } else {
            i11 = i9;
            i12 = i20;
        }
        return noticeBarDisplayModel.copy(str15, str9, str10, str11, str12, str13, drawable2, num3, str14, charSequence5, charSequence6, charSequence7, charSequence8, num4, i13, i14, i15, i16, i17, i18, i19, i12, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CharSequence getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CharSequence getShowMoreText() {
        return this.showMoreText;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CharSequence getShowLessText() {
        return this.showLessText;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getTitleFontSizeRes() {
        return this.titleFontSizeRes;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getTitleFontColorRes() {
        return this.titleFontColorRes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getTitleFontTypeRes() {
        return this.titleFontTypeRes;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getDescriptionFontSizeRes() {
        return this.descriptionFontSizeRes;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getDescriptionFontColorRes() {
        return this.descriptionFontColorRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getDescriptionFontTypeRes() {
        return this.descriptionFontTypeRes;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getShowTextFontColorRes() {
        return this.showTextFontColorRes;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getShowTextFontSizeRes() {
        return this.showTextFontSizeRes;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getShowTextFontTypeRes() {
        return this.showTextFontTypeRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleContentDescriptionValue() {
        return this.titleContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShowMoreContentDescriptionValue() {
        return this.showMoreContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShowLessContentDescriptionValue() {
        return this.showLessContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescriptionContentDescriptionValue() {
        return this.descriptionContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getIconBackgroundColorRes() {
        return this.iconBackgroundColorRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIconContentDescriptionValue() {
        return this.iconContentDescriptionValue;
    }

    public final NoticeBarDisplayModel copy(String id, String containerContentDescriptionValue, String titleContentDescriptionValue, String showMoreContentDescriptionValue, String showLessContentDescriptionValue, String descriptionContentDescriptionValue, Drawable icon, Integer iconBackgroundColorRes, String iconContentDescriptionValue, CharSequence title, CharSequence description, CharSequence showMoreText, CharSequence showLessText, Integer backgroundColorRes, int titleFontSizeRes, int titleFontColorRes, int titleFontTypeRes, int descriptionFontSizeRes, int descriptionFontColorRes, int descriptionFontTypeRes, int showTextFontColorRes, int showTextFontSizeRes, int showTextFontTypeRes) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(title, "title");
        return new NoticeBarDisplayModel(id, containerContentDescriptionValue, titleContentDescriptionValue, showMoreContentDescriptionValue, showLessContentDescriptionValue, descriptionContentDescriptionValue, icon, iconBackgroundColorRes, iconContentDescriptionValue, title, description, showMoreText, showLessText, backgroundColorRes, titleFontSizeRes, titleFontColorRes, titleFontTypeRes, descriptionFontSizeRes, descriptionFontColorRes, descriptionFontTypeRes, showTextFontColorRes, showTextFontSizeRes, showTextFontTypeRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeBarDisplayModel)) {
            return false;
        }
        NoticeBarDisplayModel noticeBarDisplayModel = (NoticeBarDisplayModel) other;
        return Intrinsics.areEqual(this.id, noticeBarDisplayModel.id) && Intrinsics.areEqual(this.containerContentDescriptionValue, noticeBarDisplayModel.containerContentDescriptionValue) && Intrinsics.areEqual(this.titleContentDescriptionValue, noticeBarDisplayModel.titleContentDescriptionValue) && Intrinsics.areEqual(this.showMoreContentDescriptionValue, noticeBarDisplayModel.showMoreContentDescriptionValue) && Intrinsics.areEqual(this.showLessContentDescriptionValue, noticeBarDisplayModel.showLessContentDescriptionValue) && Intrinsics.areEqual(this.descriptionContentDescriptionValue, noticeBarDisplayModel.descriptionContentDescriptionValue) && Intrinsics.areEqual(this.icon, noticeBarDisplayModel.icon) && Intrinsics.areEqual(this.iconBackgroundColorRes, noticeBarDisplayModel.iconBackgroundColorRes) && Intrinsics.areEqual(this.iconContentDescriptionValue, noticeBarDisplayModel.iconContentDescriptionValue) && Intrinsics.areEqual(this.title, noticeBarDisplayModel.title) && Intrinsics.areEqual(this.description, noticeBarDisplayModel.description) && Intrinsics.areEqual(this.showMoreText, noticeBarDisplayModel.showMoreText) && Intrinsics.areEqual(this.showLessText, noticeBarDisplayModel.showLessText) && Intrinsics.areEqual(this.backgroundColorRes, noticeBarDisplayModel.backgroundColorRes) && this.titleFontSizeRes == noticeBarDisplayModel.titleFontSizeRes && this.titleFontColorRes == noticeBarDisplayModel.titleFontColorRes && this.titleFontTypeRes == noticeBarDisplayModel.titleFontTypeRes && this.descriptionFontSizeRes == noticeBarDisplayModel.descriptionFontSizeRes && this.descriptionFontColorRes == noticeBarDisplayModel.descriptionFontColorRes && this.descriptionFontTypeRes == noticeBarDisplayModel.descriptionFontTypeRes && this.showTextFontColorRes == noticeBarDisplayModel.showTextFontColorRes && this.showTextFontSizeRes == noticeBarDisplayModel.showTextFontSizeRes && this.showTextFontTypeRes == noticeBarDisplayModel.showTextFontTypeRes;
    }

    public final Integer getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final String getDescriptionContentDescriptionValue() {
        return this.descriptionContentDescriptionValue;
    }

    public final int getDescriptionFontColorRes() {
        return this.descriptionFontColorRes;
    }

    public final int getDescriptionFontSizeRes() {
        return this.descriptionFontSizeRes;
    }

    public final int getDescriptionFontTypeRes() {
        return this.descriptionFontTypeRes;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final Integer getIconBackgroundColorRes() {
        return this.iconBackgroundColorRes;
    }

    public final String getIconContentDescriptionValue() {
        return this.iconContentDescriptionValue;
    }

    public final String getId() {
        return this.id;
    }

    public final String getShowLessContentDescriptionValue() {
        return this.showLessContentDescriptionValue;
    }

    public final CharSequence getShowLessText() {
        return this.showLessText;
    }

    public final String getShowMoreContentDescriptionValue() {
        return this.showMoreContentDescriptionValue;
    }

    public final CharSequence getShowMoreText() {
        return this.showMoreText;
    }

    public final int getShowTextFontColorRes() {
        return this.showTextFontColorRes;
    }

    public final int getShowTextFontSizeRes() {
        return this.showTextFontSizeRes;
    }

    public final int getShowTextFontTypeRes() {
        return this.showTextFontTypeRes;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getTitleContentDescriptionValue() {
        return this.titleContentDescriptionValue;
    }

    public final int getTitleFontColorRes() {
        return this.titleFontColorRes;
    }

    public final int getTitleFontSizeRes() {
        return this.titleFontSizeRes;
    }

    public final int getTitleFontTypeRes() {
        return this.titleFontTypeRes;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.containerContentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleContentDescriptionValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showMoreContentDescriptionValue;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.showLessContentDescriptionValue;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.descriptionContentDescriptionValue;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode7 = (iHashCode6 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.iconBackgroundColorRes;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.iconContentDescriptionValue;
        int iHashCode9 = (((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.title.hashCode()) * 31;
        CharSequence charSequence = this.description;
        int iHashCode10 = (iHashCode9 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.showMoreText;
        int iHashCode11 = (iHashCode10 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.showLessText;
        int iHashCode12 = (iHashCode11 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        Integer num2 = this.backgroundColorRes;
        return ((((((((((((((((((iHashCode12 + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.titleFontSizeRes)) * 31) + Integer.hashCode(this.titleFontColorRes)) * 31) + Integer.hashCode(this.titleFontTypeRes)) * 31) + Integer.hashCode(this.descriptionFontSizeRes)) * 31) + Integer.hashCode(this.descriptionFontColorRes)) * 31) + Integer.hashCode(this.descriptionFontTypeRes)) * 31) + Integer.hashCode(this.showTextFontColorRes)) * 31) + Integer.hashCode(this.showTextFontSizeRes)) * 31) + Integer.hashCode(this.showTextFontTypeRes);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.containerContentDescriptionValue;
        String str3 = this.titleContentDescriptionValue;
        String str4 = this.showMoreContentDescriptionValue;
        String str5 = this.showLessContentDescriptionValue;
        String str6 = this.descriptionContentDescriptionValue;
        Drawable drawable = this.icon;
        Integer num = this.iconBackgroundColorRes;
        String str7 = this.iconContentDescriptionValue;
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.description;
        CharSequence charSequence3 = this.showMoreText;
        CharSequence charSequence4 = this.showLessText;
        return "NoticeBarDisplayModel(id=" + str + ", containerContentDescriptionValue=" + str2 + ", titleContentDescriptionValue=" + str3 + ", showMoreContentDescriptionValue=" + str4 + ", showLessContentDescriptionValue=" + str5 + ", descriptionContentDescriptionValue=" + str6 + ", icon=" + drawable + ", iconBackgroundColorRes=" + num + ", iconContentDescriptionValue=" + str7 + ", title=" + ((Object) charSequence) + ", description=" + ((Object) charSequence2) + ", showMoreText=" + ((Object) charSequence3) + ", showLessText=" + ((Object) charSequence4) + ", backgroundColorRes=" + this.backgroundColorRes + ", titleFontSizeRes=" + this.titleFontSizeRes + ", titleFontColorRes=" + this.titleFontColorRes + ", titleFontTypeRes=" + this.titleFontTypeRes + ", descriptionFontSizeRes=" + this.descriptionFontSizeRes + ", descriptionFontColorRes=" + this.descriptionFontColorRes + ", descriptionFontTypeRes=" + this.descriptionFontTypeRes + ", showTextFontColorRes=" + this.showTextFontColorRes + ", showTextFontSizeRes=" + this.showTextFontSizeRes + ", showTextFontTypeRes=" + this.showTextFontTypeRes + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NoticeBarDisplayModel(String str, String str2, String str3, String str4, String str5, String str6, Drawable drawable, Integer num, String str7, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Integer num2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        if ((i10 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str8 = string;
        } else {
            str8 = str;
        }
        this(str8, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : drawable, (i10 & Barcode.ITF) != 0 ? null : num, (i10 & 256) != 0 ? null : str7, charSequence, (i10 & Barcode.UPC_E) != 0 ? null : charSequence2, (i10 & Barcode.PDF417) != 0 ? null : charSequence3, (i10 & Barcode.AZTEC) != 0 ? null : charSequence4, (i10 & 8192) != 0 ? null : num2, (i10 & 16384) != 0 ? d.font_size_16 : i, (32768 & i10) != 0 ? c.hyperion_slate_900 : i2, (65536 & i10) != 0 ? f.twdc_font_heavy : i3, (131072 & i10) != 0 ? d.font_size_16 : i4, (262144 & i10) != 0 ? c.hyperion_slate_900 : i5, (524288 & i10) != 0 ? f.twdc_font_medium : i6, (1048576 & i10) != 0 ? c.hyperion_blue_700 : i7, (2097152 & i10) != 0 ? d.font_size_16 : i8, (i10 & 4194304) != 0 ? f.twdc_font_heavy : i9);
    }
}
