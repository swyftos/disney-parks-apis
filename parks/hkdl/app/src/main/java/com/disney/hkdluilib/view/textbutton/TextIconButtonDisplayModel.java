package com.disney.hkdluilib.view.textbutton;

import android.graphics.drawable.Drawable;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0003\u0010\f\u001a\u00020\u0006\u0012\b\b\u0003\u0010\r\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\u009d\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u000b\u001a\u00020\u00062\b\b\u0003\u0010\f\u001a\u00020\u00062\b\b\u0003\u0010\r\u001a\u00020\u00062\b\b\u0003\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u0011\u001a\u00020\u00062\b\b\u0003\u0010\u0012\u001a\u00020\u00062\b\b\u0003\u0010\u0013\u001a\u00020\u0006HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001a¨\u0006<"}, d2 = {"Lcom/disney/hkdluilib/view/textbutton/TextIconButtonDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", "backgroundColorRes", "", "label", "", "labelImage", "Landroid/graphics/drawable/Drawable;", "labelImageWidthRes", "labelImageHeightRes", "labelFontSizeRes", "labelFontStyleRes", "labelFontColorRes", "buttonImage", "buttonImageWidthRes", "buttonImageHeightRes", "dividerSizeRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/CharSequence;Landroid/graphics/drawable/Drawable;IIIIILandroid/graphics/drawable/Drawable;III)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getBackgroundColorRes", "()I", "getLabel", "()Ljava/lang/CharSequence;", "getLabelImage", "()Landroid/graphics/drawable/Drawable;", "getLabelImageWidthRes", "getLabelImageHeightRes", "getLabelFontSizeRes", "getLabelFontStyleRes", "getLabelFontColorRes", "getButtonImage", "getButtonImageWidthRes", "getButtonImageHeightRes", "getDividerSizeRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TextIconButtonDisplayModel {
    public static final int $stable = 8;
    private final int backgroundColorRes;
    private final Drawable buttonImage;
    private final int buttonImageHeightRes;
    private final int buttonImageWidthRes;
    private final String contentDescriptionValue;
    private final int dividerSizeRes;
    private final String id;
    private final CharSequence label;
    private final int labelFontColorRes;
    private final int labelFontSizeRes;
    private final int labelFontStyleRes;
    private final Drawable labelImage;
    private final int labelImageHeightRes;
    private final int labelImageWidthRes;

    public TextIconButtonDisplayModel(String str, String str2, int i, CharSequence charSequence, Drawable drawable, int i2, int i3, int i4, int i5, int i6, Drawable drawable2, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        this.id = str;
        this.contentDescriptionValue = str2;
        this.backgroundColorRes = i;
        this.label = charSequence;
        this.labelImage = drawable;
        this.labelImageWidthRes = i2;
        this.labelImageHeightRes = i3;
        this.labelFontSizeRes = i4;
        this.labelFontStyleRes = i5;
        this.labelFontColorRes = i6;
        this.buttonImage = drawable2;
        this.buttonImageWidthRes = i7;
        this.buttonImageHeightRes = i8;
        this.dividerSizeRes = i9;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getLabelFontColorRes() {
        return this.labelFontColorRes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Drawable getButtonImage() {
        return this.buttonImage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getButtonImageWidthRes() {
        return this.buttonImageWidthRes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getButtonImageHeightRes() {
        return this.buttonImageHeightRes;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getDividerSizeRes() {
        return this.dividerSizeRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Drawable getLabelImage() {
        return this.labelImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLabelImageWidthRes() {
        return this.labelImageWidthRes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLabelImageHeightRes() {
        return this.labelImageHeightRes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLabelFontSizeRes() {
        return this.labelFontSizeRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getLabelFontStyleRes() {
        return this.labelFontStyleRes;
    }

    public final TextIconButtonDisplayModel copy(String id, String contentDescriptionValue, int backgroundColorRes, CharSequence label, Drawable labelImage, int labelImageWidthRes, int labelImageHeightRes, int labelFontSizeRes, int labelFontStyleRes, int labelFontColorRes, Drawable buttonImage, int buttonImageWidthRes, int buttonImageHeightRes, int dividerSizeRes) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new TextIconButtonDisplayModel(id, contentDescriptionValue, backgroundColorRes, label, labelImage, labelImageWidthRes, labelImageHeightRes, labelFontSizeRes, labelFontStyleRes, labelFontColorRes, buttonImage, buttonImageWidthRes, buttonImageHeightRes, dividerSizeRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextIconButtonDisplayModel)) {
            return false;
        }
        TextIconButtonDisplayModel textIconButtonDisplayModel = (TextIconButtonDisplayModel) other;
        return Intrinsics.areEqual(this.id, textIconButtonDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, textIconButtonDisplayModel.contentDescriptionValue) && this.backgroundColorRes == textIconButtonDisplayModel.backgroundColorRes && Intrinsics.areEqual(this.label, textIconButtonDisplayModel.label) && Intrinsics.areEqual(this.labelImage, textIconButtonDisplayModel.labelImage) && this.labelImageWidthRes == textIconButtonDisplayModel.labelImageWidthRes && this.labelImageHeightRes == textIconButtonDisplayModel.labelImageHeightRes && this.labelFontSizeRes == textIconButtonDisplayModel.labelFontSizeRes && this.labelFontStyleRes == textIconButtonDisplayModel.labelFontStyleRes && this.labelFontColorRes == textIconButtonDisplayModel.labelFontColorRes && Intrinsics.areEqual(this.buttonImage, textIconButtonDisplayModel.buttonImage) && this.buttonImageWidthRes == textIconButtonDisplayModel.buttonImageWidthRes && this.buttonImageHeightRes == textIconButtonDisplayModel.buttonImageHeightRes && this.dividerSizeRes == textIconButtonDisplayModel.dividerSizeRes;
    }

    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    public final Drawable getButtonImage() {
        return this.buttonImage;
    }

    public final int getButtonImageHeightRes() {
        return this.buttonImageHeightRes;
    }

    public final int getButtonImageWidthRes() {
        return this.buttonImageWidthRes;
    }

    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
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

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.backgroundColorRes)) * 31;
        CharSequence charSequence = this.label;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Drawable drawable = this.labelImage;
        int iHashCode4 = (((((((((((iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31) + Integer.hashCode(this.labelImageWidthRes)) * 31) + Integer.hashCode(this.labelImageHeightRes)) * 31) + Integer.hashCode(this.labelFontSizeRes)) * 31) + Integer.hashCode(this.labelFontStyleRes)) * 31) + Integer.hashCode(this.labelFontColorRes)) * 31;
        Drawable drawable2 = this.buttonImage;
        return ((((((iHashCode4 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31) + Integer.hashCode(this.buttonImageWidthRes)) * 31) + Integer.hashCode(this.buttonImageHeightRes)) * 31) + Integer.hashCode(this.dividerSizeRes);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.contentDescriptionValue;
        int i = this.backgroundColorRes;
        CharSequence charSequence = this.label;
        return "TextIconButtonDisplayModel(id=" + str + ", contentDescriptionValue=" + str2 + ", backgroundColorRes=" + i + ", label=" + ((Object) charSequence) + ", labelImage=" + this.labelImage + ", labelImageWidthRes=" + this.labelImageWidthRes + ", labelImageHeightRes=" + this.labelImageHeightRes + ", labelFontSizeRes=" + this.labelFontSizeRes + ", labelFontStyleRes=" + this.labelFontStyleRes + ", labelFontColorRes=" + this.labelFontColorRes + ", buttonImage=" + this.buttonImage + ", buttonImageWidthRes=" + this.buttonImageWidthRes + ", buttonImageHeightRes=" + this.buttonImageHeightRes + ", dividerSizeRes=" + this.dividerSizeRes + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextIconButtonDisplayModel(String str, String str2, int i, CharSequence charSequence, Drawable drawable, int i2, int i3, int i4, int i5, int i6, Drawable drawable2, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        if ((i10 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str3 = string;
        } else {
            str3 = str;
        }
        this(str3, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? c.white : i, charSequence, (i10 & 16) != 0 ? null : drawable, (i10 & 32) != 0 ? d.margin_normal : i2, (i10 & 64) != 0 ? d.margin_normal : i3, (i10 & Barcode.ITF) != 0 ? d.font_size_16 : i4, (i10 & 256) != 0 ? f.twdc_font_heavy : i5, (i10 & Barcode.UPC_A) != 0 ? c.hyperion_blue_700 : i6, drawable2, (i10 & Barcode.PDF417) != 0 ? d.margin_normal : i7, (i10 & Barcode.AZTEC) != 0 ? d.margin_normal : i8, (i10 & 8192) != 0 ? d.margin_normal : i9);
    }
}
