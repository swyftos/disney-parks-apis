package com.disney.hkdluilib.view.labelcontent;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import j70.c;
import j70.d;
import j70.f;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0003\u0010\r\u001a\u00020\u000e\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0003\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0003\u0010\u0014\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\b\b\u0003\u0010\u0019\u001a\u00020\u000e\u0012\b\b\u0003\u0010\u001a\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000e\u0012\b\b\u0003\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010A\u001a\u00020\u000eHÆ\u0003J\t\u0010B\u001a\u00020\u000eHÆ\u0003J\t\u0010C\u001a\u00020\u000eHÆ\u0003J\t\u0010D\u001a\u00020\u0012HÆ\u0003J\t\u0010E\u001a\u00020\u000eHÆ\u0003J\t\u0010F\u001a\u00020\u000eHÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010H\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010J\u001a\u00020\u000eHÆ\u0003J\t\u0010K\u001a\u00020\u000eHÆ\u0003J\t\u0010L\u001a\u00020\u000eHÆ\u0003J\t\u0010M\u001a\u00020\u000eHÆ\u0003Jâ\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0003\u0010\r\u001a\u00020\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0003\u0010\u0013\u001a\u00020\u000e2\b\b\u0003\u0010\u0014\u001a\u00020\u000e2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u0019\u001a\u00020\u000e2\b\b\u0003\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0003\u0010\u001c\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010S\u001a\u00020\u000eHÖ\u0001J\t\u0010T\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\u0014\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0011\u0010\u0019\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0011\u0010\u001a\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0011\u0010\u001b\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0011\u0010\u001c\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*¨\u0006U"}, d2 = {"Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "labelContentDescriptionValue", "contentContentDescriptionValue", "onClickContainer", "Lkotlin/Function0;", "", "label", "", "labelImage", "Landroid/graphics/drawable/Drawable;", "labelFontSizeRes", "", "labelFontStyleRes", "labelFontColorRes", "labelWidthFixRatio", "", "labelImageWidthRes", "labelImageHeightRes", "labelMaxLines", "labelEllipsize", "Landroid/text/TextUtils$TruncateAt;", UXProxyConstants.FlowControl.CONTENT_KEY, "contentFontSizeRes", "contentFontStyleRes", "contentFontColorRes", "dividerSizeRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;IIIFIILjava/lang/Integer;Landroid/text/TextUtils$TruncateAt;Ljava/lang/CharSequence;IIII)V", "getId", "()Ljava/lang/String;", "getLabelContentDescriptionValue", "getContentContentDescriptionValue", "getOnClickContainer", "()Lkotlin/jvm/functions/Function0;", "getLabel", "()Ljava/lang/CharSequence;", "getLabelImage", "()Landroid/graphics/drawable/Drawable;", "getLabelFontSizeRes", "()I", "getLabelFontStyleRes", "getLabelFontColorRes", "getLabelWidthFixRatio", "()F", "getLabelImageWidthRes", "getLabelImageHeightRes", "getLabelMaxLines", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLabelEllipsize", "()Landroid/text/TextUtils$TruncateAt;", "getContent", "getContentFontSizeRes", "getContentFontStyleRes", "getContentFontColorRes", "getDividerSizeRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;IIIFIILjava/lang/Integer;Landroid/text/TextUtils$TruncateAt;Ljava/lang/CharSequence;IIII)Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LabelContentDisplayModel {
    public static final int $stable = 8;
    private final CharSequence content;
    private final String contentContentDescriptionValue;
    private final int contentFontColorRes;
    private final int contentFontSizeRes;
    private final int contentFontStyleRes;
    private final int dividerSizeRes;
    private final String id;
    private final CharSequence label;
    private final String labelContentDescriptionValue;
    private final TextUtils.TruncateAt labelEllipsize;
    private final int labelFontColorRes;
    private final int labelFontSizeRes;
    private final int labelFontStyleRes;
    private final Drawable labelImage;
    private final int labelImageHeightRes;
    private final int labelImageWidthRes;
    private final Integer labelMaxLines;
    private final float labelWidthFixRatio;
    private final Function0<Unit> onClickContainer;

    public LabelContentDisplayModel() {
        this(null, null, null, null, null, null, 0, 0, 0, 0.0f, 0, 0, null, null, null, 0, 0, 0, 0, 524287, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LabelContentDisplayModel copy$default(LabelContentDisplayModel labelContentDisplayModel, String str, String str2, String str3, Function0 function0, CharSequence charSequence, Drawable drawable, int i, int i2, int i3, float f, int i4, int i5, Integer num, TextUtils.TruncateAt truncateAt, CharSequence charSequence2, int i6, int i7, int i8, int i9, int i10, Object obj) {
        int i11;
        int i12;
        String str4 = (i10 & 1) != 0 ? labelContentDisplayModel.id : str;
        String str5 = (i10 & 2) != 0 ? labelContentDisplayModel.labelContentDescriptionValue : str2;
        String str6 = (i10 & 4) != 0 ? labelContentDisplayModel.contentContentDescriptionValue : str3;
        Function0 function1 = (i10 & 8) != 0 ? labelContentDisplayModel.onClickContainer : function0;
        CharSequence charSequence3 = (i10 & 16) != 0 ? labelContentDisplayModel.label : charSequence;
        Drawable drawable2 = (i10 & 32) != 0 ? labelContentDisplayModel.labelImage : drawable;
        int i13 = (i10 & 64) != 0 ? labelContentDisplayModel.labelFontSizeRes : i;
        int i14 = (i10 & Barcode.ITF) != 0 ? labelContentDisplayModel.labelFontStyleRes : i2;
        int i15 = (i10 & 256) != 0 ? labelContentDisplayModel.labelFontColorRes : i3;
        float f2 = (i10 & Barcode.UPC_A) != 0 ? labelContentDisplayModel.labelWidthFixRatio : f;
        int i16 = (i10 & Barcode.UPC_E) != 0 ? labelContentDisplayModel.labelImageWidthRes : i4;
        int i17 = (i10 & Barcode.PDF417) != 0 ? labelContentDisplayModel.labelImageHeightRes : i5;
        Integer num2 = (i10 & Barcode.AZTEC) != 0 ? labelContentDisplayModel.labelMaxLines : num;
        TextUtils.TruncateAt truncateAt2 = (i10 & 8192) != 0 ? labelContentDisplayModel.labelEllipsize : truncateAt;
        String str7 = str4;
        CharSequence charSequence4 = (i10 & 16384) != 0 ? labelContentDisplayModel.content : charSequence2;
        int i18 = (i10 & 32768) != 0 ? labelContentDisplayModel.contentFontSizeRes : i6;
        int i19 = (i10 & 65536) != 0 ? labelContentDisplayModel.contentFontStyleRes : i7;
        int i20 = (i10 & 131072) != 0 ? labelContentDisplayModel.contentFontColorRes : i8;
        if ((i10 & 262144) != 0) {
            i12 = i20;
            i11 = labelContentDisplayModel.dividerSizeRes;
        } else {
            i11 = i9;
            i12 = i20;
        }
        return labelContentDisplayModel.copy(str7, str5, str6, function1, charSequence3, drawable2, i13, i14, i15, f2, i16, i17, num2, truncateAt2, charSequence4, i18, i19, i12, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getLabelWidthFixRatio() {
        return this.labelWidthFixRatio;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getLabelImageWidthRes() {
        return this.labelImageWidthRes;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getLabelImageHeightRes() {
        return this.labelImageHeightRes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getLabelMaxLines() {
        return this.labelMaxLines;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextUtils.TruncateAt getLabelEllipsize() {
        return this.labelEllipsize;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CharSequence getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getContentFontSizeRes() {
        return this.contentFontSizeRes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getContentFontStyleRes() {
        return this.contentFontStyleRes;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getContentFontColorRes() {
        return this.contentFontColorRes;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getDividerSizeRes() {
        return this.dividerSizeRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabelContentDescriptionValue() {
        return this.labelContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentContentDescriptionValue() {
        return this.contentContentDescriptionValue;
    }

    public final Function0<Unit> component4() {
        return this.onClickContainer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Drawable getLabelImage() {
        return this.labelImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLabelFontSizeRes() {
        return this.labelFontSizeRes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLabelFontStyleRes() {
        return this.labelFontStyleRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getLabelFontColorRes() {
        return this.labelFontColorRes;
    }

    public final LabelContentDisplayModel copy(String id, String labelContentDescriptionValue, String contentContentDescriptionValue, Function0<Unit> onClickContainer, CharSequence label, Drawable labelImage, int labelFontSizeRes, int labelFontStyleRes, int labelFontColorRes, float labelWidthFixRatio, int labelImageWidthRes, int labelImageHeightRes, Integer labelMaxLines, TextUtils.TruncateAt labelEllipsize, CharSequence content, int contentFontSizeRes, int contentFontStyleRes, int contentFontColorRes, int dividerSizeRes) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new LabelContentDisplayModel(id, labelContentDescriptionValue, contentContentDescriptionValue, onClickContainer, label, labelImage, labelFontSizeRes, labelFontStyleRes, labelFontColorRes, labelWidthFixRatio, labelImageWidthRes, labelImageHeightRes, labelMaxLines, labelEllipsize, content, contentFontSizeRes, contentFontStyleRes, contentFontColorRes, dividerSizeRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelContentDisplayModel)) {
            return false;
        }
        LabelContentDisplayModel labelContentDisplayModel = (LabelContentDisplayModel) other;
        return Intrinsics.areEqual(this.id, labelContentDisplayModel.id) && Intrinsics.areEqual(this.labelContentDescriptionValue, labelContentDisplayModel.labelContentDescriptionValue) && Intrinsics.areEqual(this.contentContentDescriptionValue, labelContentDisplayModel.contentContentDescriptionValue) && Intrinsics.areEqual(this.onClickContainer, labelContentDisplayModel.onClickContainer) && Intrinsics.areEqual(this.label, labelContentDisplayModel.label) && Intrinsics.areEqual(this.labelImage, labelContentDisplayModel.labelImage) && this.labelFontSizeRes == labelContentDisplayModel.labelFontSizeRes && this.labelFontStyleRes == labelContentDisplayModel.labelFontStyleRes && this.labelFontColorRes == labelContentDisplayModel.labelFontColorRes && Float.compare(this.labelWidthFixRatio, labelContentDisplayModel.labelWidthFixRatio) == 0 && this.labelImageWidthRes == labelContentDisplayModel.labelImageWidthRes && this.labelImageHeightRes == labelContentDisplayModel.labelImageHeightRes && Intrinsics.areEqual(this.labelMaxLines, labelContentDisplayModel.labelMaxLines) && this.labelEllipsize == labelContentDisplayModel.labelEllipsize && Intrinsics.areEqual(this.content, labelContentDisplayModel.content) && this.contentFontSizeRes == labelContentDisplayModel.contentFontSizeRes && this.contentFontStyleRes == labelContentDisplayModel.contentFontStyleRes && this.contentFontColorRes == labelContentDisplayModel.contentFontColorRes && this.dividerSizeRes == labelContentDisplayModel.dividerSizeRes;
    }

    public final CharSequence getContent() {
        return this.content;
    }

    public final String getContentContentDescriptionValue() {
        return this.contentContentDescriptionValue;
    }

    public final int getContentFontColorRes() {
        return this.contentFontColorRes;
    }

    public final int getContentFontSizeRes() {
        return this.contentFontSizeRes;
    }

    public final int getContentFontStyleRes() {
        return this.contentFontStyleRes;
    }

    public final int getDividerSizeRes() {
        return this.dividerSizeRes;
    }

    public final String getId() {
        return this.id;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final String getLabelContentDescriptionValue() {
        return this.labelContentDescriptionValue;
    }

    public final TextUtils.TruncateAt getLabelEllipsize() {
        return this.labelEllipsize;
    }

    public final int getLabelFontColorRes() {
        return this.labelFontColorRes;
    }

    public final int getLabelFontSizeRes() {
        return this.labelFontSizeRes;
    }

    public final int getLabelFontStyleRes() {
        return this.labelFontStyleRes;
    }

    public final Drawable getLabelImage() {
        return this.labelImage;
    }

    public final int getLabelImageHeightRes() {
        return this.labelImageHeightRes;
    }

    public final int getLabelImageWidthRes() {
        return this.labelImageWidthRes;
    }

    public final Integer getLabelMaxLines() {
        return this.labelMaxLines;
    }

    public final float getLabelWidthFixRatio() {
        return this.labelWidthFixRatio;
    }

    public final Function0<Unit> getOnClickContainer() {
        return this.onClickContainer;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.labelContentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentContentDescriptionValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Function0<Unit> function0 = this.onClickContainer;
        int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        CharSequence charSequence = this.label;
        int iHashCode5 = (iHashCode4 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Drawable drawable = this.labelImage;
        int iHashCode6 = (((((((((((((iHashCode5 + (drawable == null ? 0 : drawable.hashCode())) * 31) + Integer.hashCode(this.labelFontSizeRes)) * 31) + Integer.hashCode(this.labelFontStyleRes)) * 31) + Integer.hashCode(this.labelFontColorRes)) * 31) + Float.hashCode(this.labelWidthFixRatio)) * 31) + Integer.hashCode(this.labelImageWidthRes)) * 31) + Integer.hashCode(this.labelImageHeightRes)) * 31;
        Integer num = this.labelMaxLines;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        TextUtils.TruncateAt truncateAt = this.labelEllipsize;
        int iHashCode8 = (iHashCode7 + (truncateAt == null ? 0 : truncateAt.hashCode())) * 31;
        CharSequence charSequence2 = this.content;
        return ((((((((iHashCode8 + (charSequence2 != null ? charSequence2.hashCode() : 0)) * 31) + Integer.hashCode(this.contentFontSizeRes)) * 31) + Integer.hashCode(this.contentFontStyleRes)) * 31) + Integer.hashCode(this.contentFontColorRes)) * 31) + Integer.hashCode(this.dividerSizeRes);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.labelContentDescriptionValue;
        String str3 = this.contentContentDescriptionValue;
        Function0<Unit> function0 = this.onClickContainer;
        CharSequence charSequence = this.label;
        Drawable drawable = this.labelImage;
        int i = this.labelFontSizeRes;
        int i2 = this.labelFontStyleRes;
        int i3 = this.labelFontColorRes;
        float f = this.labelWidthFixRatio;
        int i4 = this.labelImageWidthRes;
        int i5 = this.labelImageHeightRes;
        Integer num = this.labelMaxLines;
        TextUtils.TruncateAt truncateAt = this.labelEllipsize;
        CharSequence charSequence2 = this.content;
        return "LabelContentDisplayModel(id=" + str + ", labelContentDescriptionValue=" + str2 + ", contentContentDescriptionValue=" + str3 + ", onClickContainer=" + function0 + ", label=" + ((Object) charSequence) + ", labelImage=" + drawable + ", labelFontSizeRes=" + i + ", labelFontStyleRes=" + i2 + ", labelFontColorRes=" + i3 + ", labelWidthFixRatio=" + f + ", labelImageWidthRes=" + i4 + ", labelImageHeightRes=" + i5 + ", labelMaxLines=" + num + ", labelEllipsize=" + truncateAt + ", content=" + ((Object) charSequence2) + ", contentFontSizeRes=" + this.contentFontSizeRes + ", contentFontStyleRes=" + this.contentFontStyleRes + ", contentFontColorRes=" + this.contentFontColorRes + ", dividerSizeRes=" + this.dividerSizeRes + ")";
    }

    public LabelContentDisplayModel(String str, String str2, String str3, Function0<Unit> function0, CharSequence charSequence, Drawable drawable, int i, int i2, int i3, float f, int i4, int i5, Integer num, TextUtils.TruncateAt truncateAt, CharSequence charSequence2, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        this.id = str;
        this.labelContentDescriptionValue = str2;
        this.contentContentDescriptionValue = str3;
        this.onClickContainer = function0;
        this.label = charSequence;
        this.labelImage = drawable;
        this.labelFontSizeRes = i;
        this.labelFontStyleRes = i2;
        this.labelFontColorRes = i3;
        this.labelWidthFixRatio = f;
        this.labelImageWidthRes = i4;
        this.labelImageHeightRes = i5;
        this.labelMaxLines = num;
        this.labelEllipsize = truncateAt;
        this.content = charSequence2;
        this.contentFontSizeRes = i6;
        this.contentFontStyleRes = i7;
        this.contentFontColorRes = i8;
        this.dividerSizeRes = i9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LabelContentDisplayModel(String str, String str2, String str3, Function0 function0, CharSequence charSequence, Drawable drawable, int i, int i2, int i3, float f, int i4, int i5, Integer num, TextUtils.TruncateAt truncateAt, CharSequence charSequence2, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String string;
        if ((i10 & 1) != 0) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = str;
        }
        this(string, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : function0, (i10 & 16) != 0 ? null : charSequence, (i10 & 32) != 0 ? null : drawable, (i10 & 64) != 0 ? d.font_size_16 : i, (i10 & Barcode.ITF) != 0 ? f.twdc_font_light : i2, (i10 & 256) != 0 ? c.hyperion_cool_gray_700 : i3, (i10 & Barcode.UPC_A) != 0 ? 0.4f : f, (i10 & Barcode.UPC_E) != 0 ? d.margin_large : i4, (i10 & Barcode.PDF417) != 0 ? d.margin_large : i5, (i10 & Barcode.AZTEC) != 0 ? null : num, (i10 & 8192) != 0 ? null : truncateAt, (i10 & 16384) != 0 ? null : charSequence2, (i10 & 32768) != 0 ? d.font_size_16 : i6, (i10 & 65536) != 0 ? f.twdc_font_light : i7, (i10 & 131072) != 0 ? c.hyperion_slate_900 : i8, (i10 & 262144) != 0 ? d.margin_normal : i9);
    }
}
