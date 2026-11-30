package com.disney.hkdluilib.view.alert;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.android.gms.vision.barcode.Barcode;
import j70.c;
import j70.d;
import j70.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\bA\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u008e\u0002\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0003\u0010\u000f\u001a\u00020\u00032\b\b\u0003\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0003\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010SJ\u0013\u0010T\u001a\u00020\t2\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020\u0003HÖ\u0001J\t\u0010W\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010&R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b)\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010+R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010+R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b8\u00105R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b9\u00105R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b:\u00105¨\u0006X"}, d2 = {"Lcom/disney/hkdluilib/view/alert/AlertMessageBarDisplayModel;", "", "iconRes", "", "iconBackgroundColorRes", "title", "", ResortConfigurationModel.MB_DESC_KEY, "isShowMoreTextButton", "", "showMoreText", "showLessText", "backgroundColorRes", "titleFontSizeRes", "titleFontColorRes", "titleFontTypeRes", "descriptionFontSizeRes", "descriptionFontColorRes", "descriptionFontTypeRes", "showTextFontColorRes", "showTextFontSizeRes", "showTextFontTypeRes", "containerContentDescriptionValue", "", "titleContentDescriptionValue", "showMoreContentDescriptionValue", "showLessContentDescriptionValue", "descriptionContentDescriptionValue", "iconContentDescriptionValue", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;IIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconBackgroundColorRes", "getTitle", "()Ljava/lang/CharSequence;", "getDescription", "()Z", "getShowMoreText", "getShowLessText", "getBackgroundColorRes", "getTitleFontSizeRes", "()I", "getTitleFontColorRes", "getTitleFontTypeRes", "getDescriptionFontSizeRes", "getDescriptionFontColorRes", "getDescriptionFontTypeRes", "getShowTextFontColorRes", "getShowTextFontSizeRes", "getShowTextFontTypeRes", "getContainerContentDescriptionValue", "()Ljava/lang/String;", "getTitleContentDescriptionValue", "getShowMoreContentDescriptionValue", "getShowLessContentDescriptionValue", "getDescriptionContentDescriptionValue", "getIconContentDescriptionValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;IIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/hkdluilib/view/alert/AlertMessageBarDisplayModel;", "equals", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AlertMessageBarDisplayModel {
    public static final int $stable = 8;
    private final Integer backgroundColorRes;
    private final String containerContentDescriptionValue;
    private final CharSequence description;
    private final String descriptionContentDescriptionValue;
    private final int descriptionFontColorRes;
    private final int descriptionFontSizeRes;
    private final int descriptionFontTypeRes;
    private final Integer iconBackgroundColorRes;
    private final String iconContentDescriptionValue;
    private final Integer iconRes;
    private final boolean isShowMoreTextButton;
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

    public AlertMessageBarDisplayModel() {
        this(null, null, null, null, false, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, 8388607, null);
    }

    public static /* synthetic */ AlertMessageBarDisplayModel copy$default(AlertMessageBarDisplayModel alertMessageBarDisplayModel, Integer num, Integer num2, CharSequence charSequence, CharSequence charSequence2, boolean z, CharSequence charSequence3, CharSequence charSequence4, Integer num3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        String str7;
        String str8;
        Integer num4 = (i10 & 1) != 0 ? alertMessageBarDisplayModel.iconRes : num;
        Integer num5 = (i10 & 2) != 0 ? alertMessageBarDisplayModel.iconBackgroundColorRes : num2;
        CharSequence charSequence5 = (i10 & 4) != 0 ? alertMessageBarDisplayModel.title : charSequence;
        CharSequence charSequence6 = (i10 & 8) != 0 ? alertMessageBarDisplayModel.description : charSequence2;
        boolean z2 = (i10 & 16) != 0 ? alertMessageBarDisplayModel.isShowMoreTextButton : z;
        CharSequence charSequence7 = (i10 & 32) != 0 ? alertMessageBarDisplayModel.showMoreText : charSequence3;
        CharSequence charSequence8 = (i10 & 64) != 0 ? alertMessageBarDisplayModel.showLessText : charSequence4;
        Integer num6 = (i10 & Barcode.ITF) != 0 ? alertMessageBarDisplayModel.backgroundColorRes : num3;
        int i11 = (i10 & 256) != 0 ? alertMessageBarDisplayModel.titleFontSizeRes : i;
        int i12 = (i10 & Barcode.UPC_A) != 0 ? alertMessageBarDisplayModel.titleFontColorRes : i2;
        int i13 = (i10 & Barcode.UPC_E) != 0 ? alertMessageBarDisplayModel.titleFontTypeRes : i3;
        int i14 = (i10 & Barcode.PDF417) != 0 ? alertMessageBarDisplayModel.descriptionFontSizeRes : i4;
        int i15 = (i10 & Barcode.AZTEC) != 0 ? alertMessageBarDisplayModel.descriptionFontColorRes : i5;
        int i16 = (i10 & 8192) != 0 ? alertMessageBarDisplayModel.descriptionFontTypeRes : i6;
        Integer num7 = num4;
        int i17 = (i10 & 16384) != 0 ? alertMessageBarDisplayModel.showTextFontColorRes : i7;
        int i18 = (i10 & 32768) != 0 ? alertMessageBarDisplayModel.showTextFontSizeRes : i8;
        int i19 = (i10 & 65536) != 0 ? alertMessageBarDisplayModel.showTextFontTypeRes : i9;
        String str9 = (i10 & 131072) != 0 ? alertMessageBarDisplayModel.containerContentDescriptionValue : str;
        String str10 = (i10 & 262144) != 0 ? alertMessageBarDisplayModel.titleContentDescriptionValue : str2;
        String str11 = (i10 & 524288) != 0 ? alertMessageBarDisplayModel.showMoreContentDescriptionValue : str3;
        String str12 = (i10 & 1048576) != 0 ? alertMessageBarDisplayModel.showLessContentDescriptionValue : str4;
        String str13 = (i10 & 2097152) != 0 ? alertMessageBarDisplayModel.descriptionContentDescriptionValue : str5;
        if ((i10 & 4194304) != 0) {
            str8 = str13;
            str7 = alertMessageBarDisplayModel.iconContentDescriptionValue;
        } else {
            str7 = str6;
            str8 = str13;
        }
        return alertMessageBarDisplayModel.copy(num7, num5, charSequence5, charSequence6, z2, charSequence7, charSequence8, num6, i11, i12, i13, i14, i15, i16, i17, i18, i19, str9, str10, str11, str12, str8, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getTitleFontColorRes() {
        return this.titleFontColorRes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getTitleFontTypeRes() {
        return this.titleFontTypeRes;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getDescriptionFontSizeRes() {
        return this.descriptionFontSizeRes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getDescriptionFontColorRes() {
        return this.descriptionFontColorRes;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getDescriptionFontTypeRes() {
        return this.descriptionFontTypeRes;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getShowTextFontColorRes() {
        return this.showTextFontColorRes;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getShowTextFontSizeRes() {
        return this.showTextFontSizeRes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getShowTextFontTypeRes() {
        return this.showTextFontTypeRes;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getContainerContentDescriptionValue() {
        return this.containerContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getTitleContentDescriptionValue() {
        return this.titleContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getIconBackgroundColorRes() {
        return this.iconBackgroundColorRes;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getShowMoreContentDescriptionValue() {
        return this.showMoreContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getShowLessContentDescriptionValue() {
        return this.showLessContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getDescriptionContentDescriptionValue() {
        return this.descriptionContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getIconContentDescriptionValue() {
        return this.iconContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsShowMoreTextButton() {
        return this.isShowMoreTextButton;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CharSequence getShowMoreText() {
        return this.showMoreText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CharSequence getShowLessText() {
        return this.showLessText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTitleFontSizeRes() {
        return this.titleFontSizeRes;
    }

    public final AlertMessageBarDisplayModel copy(Integer iconRes, Integer iconBackgroundColorRes, CharSequence title, CharSequence description, boolean isShowMoreTextButton, CharSequence showMoreText, CharSequence showLessText, Integer backgroundColorRes, int titleFontSizeRes, int titleFontColorRes, int titleFontTypeRes, int descriptionFontSizeRes, int descriptionFontColorRes, int descriptionFontTypeRes, int showTextFontColorRes, int showTextFontSizeRes, int showTextFontTypeRes, String containerContentDescriptionValue, String titleContentDescriptionValue, String showMoreContentDescriptionValue, String showLessContentDescriptionValue, String descriptionContentDescriptionValue, String iconContentDescriptionValue) {
        return new AlertMessageBarDisplayModel(iconRes, iconBackgroundColorRes, title, description, isShowMoreTextButton, showMoreText, showLessText, backgroundColorRes, titleFontSizeRes, titleFontColorRes, titleFontTypeRes, descriptionFontSizeRes, descriptionFontColorRes, descriptionFontTypeRes, showTextFontColorRes, showTextFontSizeRes, showTextFontTypeRes, containerContentDescriptionValue, titleContentDescriptionValue, showMoreContentDescriptionValue, showLessContentDescriptionValue, descriptionContentDescriptionValue, iconContentDescriptionValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertMessageBarDisplayModel)) {
            return false;
        }
        AlertMessageBarDisplayModel alertMessageBarDisplayModel = (AlertMessageBarDisplayModel) other;
        return Intrinsics.areEqual(this.iconRes, alertMessageBarDisplayModel.iconRes) && Intrinsics.areEqual(this.iconBackgroundColorRes, alertMessageBarDisplayModel.iconBackgroundColorRes) && Intrinsics.areEqual(this.title, alertMessageBarDisplayModel.title) && Intrinsics.areEqual(this.description, alertMessageBarDisplayModel.description) && this.isShowMoreTextButton == alertMessageBarDisplayModel.isShowMoreTextButton && Intrinsics.areEqual(this.showMoreText, alertMessageBarDisplayModel.showMoreText) && Intrinsics.areEqual(this.showLessText, alertMessageBarDisplayModel.showLessText) && Intrinsics.areEqual(this.backgroundColorRes, alertMessageBarDisplayModel.backgroundColorRes) && this.titleFontSizeRes == alertMessageBarDisplayModel.titleFontSizeRes && this.titleFontColorRes == alertMessageBarDisplayModel.titleFontColorRes && this.titleFontTypeRes == alertMessageBarDisplayModel.titleFontTypeRes && this.descriptionFontSizeRes == alertMessageBarDisplayModel.descriptionFontSizeRes && this.descriptionFontColorRes == alertMessageBarDisplayModel.descriptionFontColorRes && this.descriptionFontTypeRes == alertMessageBarDisplayModel.descriptionFontTypeRes && this.showTextFontColorRes == alertMessageBarDisplayModel.showTextFontColorRes && this.showTextFontSizeRes == alertMessageBarDisplayModel.showTextFontSizeRes && this.showTextFontTypeRes == alertMessageBarDisplayModel.showTextFontTypeRes && Intrinsics.areEqual(this.containerContentDescriptionValue, alertMessageBarDisplayModel.containerContentDescriptionValue) && Intrinsics.areEqual(this.titleContentDescriptionValue, alertMessageBarDisplayModel.titleContentDescriptionValue) && Intrinsics.areEqual(this.showMoreContentDescriptionValue, alertMessageBarDisplayModel.showMoreContentDescriptionValue) && Intrinsics.areEqual(this.showLessContentDescriptionValue, alertMessageBarDisplayModel.showLessContentDescriptionValue) && Intrinsics.areEqual(this.descriptionContentDescriptionValue, alertMessageBarDisplayModel.descriptionContentDescriptionValue) && Intrinsics.areEqual(this.iconContentDescriptionValue, alertMessageBarDisplayModel.iconContentDescriptionValue);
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

    public final Integer getIconBackgroundColorRes() {
        return this.iconBackgroundColorRes;
    }

    public final String getIconContentDescriptionValue() {
        return this.iconContentDescriptionValue;
    }

    public final Integer getIconRes() {
        return this.iconRes;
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
        Integer num = this.iconRes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.iconBackgroundColorRes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        CharSequence charSequence = this.title;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.description;
        int iHashCode4 = (((iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + Boolean.hashCode(this.isShowMoreTextButton)) * 31;
        CharSequence charSequence3 = this.showMoreText;
        int iHashCode5 = (iHashCode4 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        CharSequence charSequence4 = this.showLessText;
        int iHashCode6 = (iHashCode5 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
        Integer num3 = this.backgroundColorRes;
        int iHashCode7 = (((((((((((((((((((iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31) + Integer.hashCode(this.titleFontSizeRes)) * 31) + Integer.hashCode(this.titleFontColorRes)) * 31) + Integer.hashCode(this.titleFontTypeRes)) * 31) + Integer.hashCode(this.descriptionFontSizeRes)) * 31) + Integer.hashCode(this.descriptionFontColorRes)) * 31) + Integer.hashCode(this.descriptionFontTypeRes)) * 31) + Integer.hashCode(this.showTextFontColorRes)) * 31) + Integer.hashCode(this.showTextFontSizeRes)) * 31) + Integer.hashCode(this.showTextFontTypeRes)) * 31;
        String str = this.containerContentDescriptionValue;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleContentDescriptionValue;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showMoreContentDescriptionValue;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.showLessContentDescriptionValue;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.descriptionContentDescriptionValue;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.iconContentDescriptionValue;
        return iHashCode12 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isShowMoreTextButton() {
        return this.isShowMoreTextButton;
    }

    public String toString() {
        Integer num = this.iconRes;
        Integer num2 = this.iconBackgroundColorRes;
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.description;
        boolean z = this.isShowMoreTextButton;
        CharSequence charSequence3 = this.showMoreText;
        CharSequence charSequence4 = this.showLessText;
        return "AlertMessageBarDisplayModel(iconRes=" + num + ", iconBackgroundColorRes=" + num2 + ", title=" + ((Object) charSequence) + ", description=" + ((Object) charSequence2) + ", isShowMoreTextButton=" + z + ", showMoreText=" + ((Object) charSequence3) + ", showLessText=" + ((Object) charSequence4) + ", backgroundColorRes=" + this.backgroundColorRes + ", titleFontSizeRes=" + this.titleFontSizeRes + ", titleFontColorRes=" + this.titleFontColorRes + ", titleFontTypeRes=" + this.titleFontTypeRes + ", descriptionFontSizeRes=" + this.descriptionFontSizeRes + ", descriptionFontColorRes=" + this.descriptionFontColorRes + ", descriptionFontTypeRes=" + this.descriptionFontTypeRes + ", showTextFontColorRes=" + this.showTextFontColorRes + ", showTextFontSizeRes=" + this.showTextFontSizeRes + ", showTextFontTypeRes=" + this.showTextFontTypeRes + ", containerContentDescriptionValue=" + this.containerContentDescriptionValue + ", titleContentDescriptionValue=" + this.titleContentDescriptionValue + ", showMoreContentDescriptionValue=" + this.showMoreContentDescriptionValue + ", showLessContentDescriptionValue=" + this.showLessContentDescriptionValue + ", descriptionContentDescriptionValue=" + this.descriptionContentDescriptionValue + ", iconContentDescriptionValue=" + this.iconContentDescriptionValue + ")";
    }

    public AlertMessageBarDisplayModel(Integer num, Integer num2, CharSequence charSequence, CharSequence charSequence2, boolean z, CharSequence charSequence3, CharSequence charSequence4, Integer num3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, String str4, String str5, String str6) {
        this.iconRes = num;
        this.iconBackgroundColorRes = num2;
        this.title = charSequence;
        this.description = charSequence2;
        this.isShowMoreTextButton = z;
        this.showMoreText = charSequence3;
        this.showLessText = charSequence4;
        this.backgroundColorRes = num3;
        this.titleFontSizeRes = i;
        this.titleFontColorRes = i2;
        this.titleFontTypeRes = i3;
        this.descriptionFontSizeRes = i4;
        this.descriptionFontColorRes = i5;
        this.descriptionFontTypeRes = i6;
        this.showTextFontColorRes = i7;
        this.showTextFontSizeRes = i8;
        this.showTextFontTypeRes = i9;
        this.containerContentDescriptionValue = str;
        this.titleContentDescriptionValue = str2;
        this.showMoreContentDescriptionValue = str3;
        this.showLessContentDescriptionValue = str4;
        this.descriptionContentDescriptionValue = str5;
        this.iconContentDescriptionValue = str6;
    }

    public /* synthetic */ AlertMessageBarDisplayModel(Integer num, Integer num2, CharSequence charSequence, CharSequence charSequence2, boolean z, CharSequence charSequence3, CharSequence charSequence4, Integer num3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : charSequence, (i10 & 8) != 0 ? null : charSequence2, (i10 & 16) != 0 ? false : z, (i10 & 32) != 0 ? null : charSequence3, (i10 & 64) != 0 ? null : charSequence4, (i10 & Barcode.ITF) != 0 ? null : num3, (i10 & 256) != 0 ? d.font_size_16 : i, (i10 & Barcode.UPC_A) != 0 ? c.hyperion_slate_900 : i2, (i10 & Barcode.UPC_E) != 0 ? f.twdc_font_heavy : i3, (i10 & Barcode.PDF417) != 0 ? d.font_size_16 : i4, (i10 & Barcode.AZTEC) != 0 ? c.hyperion_slate_900 : i5, (i10 & 8192) != 0 ? f.twdc_font_medium : i6, (i10 & 16384) != 0 ? c.hyperion_blue_700 : i7, (i10 & 32768) != 0 ? d.font_size_16 : i8, (i10 & 65536) != 0 ? f.twdc_font_heavy : i9, (i10 & 131072) != 0 ? null : str, (i10 & 262144) != 0 ? null : str2, (i10 & 524288) != 0 ? null : str3, (i10 & 1048576) != 0 ? null : str4, (i10 & 2097152) != 0 ? null : str5, (i10 & 4194304) != 0 ? null : str6);
    }
}
