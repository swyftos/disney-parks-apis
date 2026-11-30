package com.disney.hkdluilib.view.imagestyletextlayout;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0090\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\nHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006;"}, d2 = {"Lcom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayoutDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, "Landroid/graphics/drawable/Drawable;", "text", "", "imageWidthRes", "", "imageHeightRes", "textGravity", "fontSizeRes", "fontColorRes", "fontStyleRes", "maxLines", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/CharSequence;IIIIIILjava/lang/Integer;Landroid/text/TextUtils$TruncateAt;)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getImage", "()Landroid/graphics/drawable/Drawable;", "getText", "()Ljava/lang/CharSequence;", "getImageWidthRes", "()I", "getImageHeightRes", "getTextGravity", "getFontSizeRes", "getFontColorRes", "getFontStyleRes", "getMaxLines", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEllipsize", "()Landroid/text/TextUtils$TruncateAt;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/CharSequence;IIIIIILjava/lang/Integer;Landroid/text/TextUtils$TruncateAt;)Lcom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayoutDisplayModel;", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageStyleTextLayoutDisplayModel {
    public static final int $stable = 8;
    private final String contentDescriptionValue;
    private final TextUtils.TruncateAt ellipsize;
    private final int fontColorRes;
    private final int fontSizeRes;
    private final int fontStyleRes;
    private final String id;
    private final Drawable image;
    private final int imageHeightRes;
    private final int imageWidthRes;
    private final Integer maxLines;
    private final CharSequence text;
    private final int textGravity;

    public ImageStyleTextLayoutDisplayModel() {
        this(null, null, null, null, 0, 0, 0, 0, 0, 0, null, null, 4095, null);
    }

    public static /* synthetic */ ImageStyleTextLayoutDisplayModel copy$default(ImageStyleTextLayoutDisplayModel imageStyleTextLayoutDisplayModel, String str, String str2, Drawable drawable, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, int i6, Integer num, TextUtils.TruncateAt truncateAt, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = imageStyleTextLayoutDisplayModel.id;
        }
        if ((i7 & 2) != 0) {
            str2 = imageStyleTextLayoutDisplayModel.contentDescriptionValue;
        }
        if ((i7 & 4) != 0) {
            drawable = imageStyleTextLayoutDisplayModel.image;
        }
        if ((i7 & 8) != 0) {
            charSequence = imageStyleTextLayoutDisplayModel.text;
        }
        if ((i7 & 16) != 0) {
            i = imageStyleTextLayoutDisplayModel.imageWidthRes;
        }
        if ((i7 & 32) != 0) {
            i2 = imageStyleTextLayoutDisplayModel.imageHeightRes;
        }
        if ((i7 & 64) != 0) {
            i3 = imageStyleTextLayoutDisplayModel.textGravity;
        }
        if ((i7 & Barcode.ITF) != 0) {
            i4 = imageStyleTextLayoutDisplayModel.fontSizeRes;
        }
        if ((i7 & 256) != 0) {
            i5 = imageStyleTextLayoutDisplayModel.fontColorRes;
        }
        if ((i7 & Barcode.UPC_A) != 0) {
            i6 = imageStyleTextLayoutDisplayModel.fontStyleRes;
        }
        if ((i7 & Barcode.UPC_E) != 0) {
            num = imageStyleTextLayoutDisplayModel.maxLines;
        }
        if ((i7 & Barcode.PDF417) != 0) {
            truncateAt = imageStyleTextLayoutDisplayModel.ellipsize;
        }
        Integer num2 = num;
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        int i8 = i5;
        int i9 = i6;
        int i10 = i3;
        int i11 = i4;
        int i12 = i;
        int i13 = i2;
        return imageStyleTextLayoutDisplayModel.copy(str, str2, drawable, charSequence, i12, i13, i10, i11, i8, i9, num2, truncateAt2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getFontStyleRes() {
        return this.fontStyleRes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextUtils.TruncateAt getEllipsize() {
        return this.ellipsize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Drawable getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getImageWidthRes() {
        return this.imageWidthRes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getImageHeightRes() {
        return this.imageHeightRes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTextGravity() {
        return this.textGravity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getFontSizeRes() {
        return this.fontSizeRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getFontColorRes() {
        return this.fontColorRes;
    }

    public final ImageStyleTextLayoutDisplayModel copy(String id, String contentDescriptionValue, Drawable image, CharSequence text, int imageWidthRes, int imageHeightRes, int textGravity, int fontSizeRes, int fontColorRes, int fontStyleRes, Integer maxLines, TextUtils.TruncateAt ellipsize) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new ImageStyleTextLayoutDisplayModel(id, contentDescriptionValue, image, text, imageWidthRes, imageHeightRes, textGravity, fontSizeRes, fontColorRes, fontStyleRes, maxLines, ellipsize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageStyleTextLayoutDisplayModel)) {
            return false;
        }
        ImageStyleTextLayoutDisplayModel imageStyleTextLayoutDisplayModel = (ImageStyleTextLayoutDisplayModel) other;
        return Intrinsics.areEqual(this.id, imageStyleTextLayoutDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, imageStyleTextLayoutDisplayModel.contentDescriptionValue) && Intrinsics.areEqual(this.image, imageStyleTextLayoutDisplayModel.image) && Intrinsics.areEqual(this.text, imageStyleTextLayoutDisplayModel.text) && this.imageWidthRes == imageStyleTextLayoutDisplayModel.imageWidthRes && this.imageHeightRes == imageStyleTextLayoutDisplayModel.imageHeightRes && this.textGravity == imageStyleTextLayoutDisplayModel.textGravity && this.fontSizeRes == imageStyleTextLayoutDisplayModel.fontSizeRes && this.fontColorRes == imageStyleTextLayoutDisplayModel.fontColorRes && this.fontStyleRes == imageStyleTextLayoutDisplayModel.fontStyleRes && Intrinsics.areEqual(this.maxLines, imageStyleTextLayoutDisplayModel.maxLines) && this.ellipsize == imageStyleTextLayoutDisplayModel.ellipsize;
    }

    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    public final TextUtils.TruncateAt getEllipsize() {
        return this.ellipsize;
    }

    public final int getFontColorRes() {
        return this.fontColorRes;
    }

    public final int getFontSizeRes() {
        return this.fontSizeRes;
    }

    public final int getFontStyleRes() {
        return this.fontStyleRes;
    }

    public final String getId() {
        return this.id;
    }

    public final Drawable getImage() {
        return this.image;
    }

    public final int getImageHeightRes() {
        return this.imageHeightRes;
    }

    public final int getImageWidthRes() {
        return this.imageWidthRes;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int getTextGravity() {
        return this.textGravity;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.image;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        CharSequence charSequence = this.text;
        int iHashCode4 = (((((((((((((iHashCode3 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.imageWidthRes)) * 31) + Integer.hashCode(this.imageHeightRes)) * 31) + Integer.hashCode(this.textGravity)) * 31) + Integer.hashCode(this.fontSizeRes)) * 31) + Integer.hashCode(this.fontColorRes)) * 31) + Integer.hashCode(this.fontStyleRes)) * 31;
        Integer num = this.maxLines;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        TextUtils.TruncateAt truncateAt = this.ellipsize;
        return iHashCode5 + (truncateAt != null ? truncateAt.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.contentDescriptionValue;
        Drawable drawable = this.image;
        CharSequence charSequence = this.text;
        return "ImageStyleTextLayoutDisplayModel(id=" + str + ", contentDescriptionValue=" + str2 + ", image=" + drawable + ", text=" + ((Object) charSequence) + ", imageWidthRes=" + this.imageWidthRes + ", imageHeightRes=" + this.imageHeightRes + ", textGravity=" + this.textGravity + ", fontSizeRes=" + this.fontSizeRes + ", fontColorRes=" + this.fontColorRes + ", fontStyleRes=" + this.fontStyleRes + ", maxLines=" + this.maxLines + ", ellipsize=" + this.ellipsize + ")";
    }

    public ImageStyleTextLayoutDisplayModel(String str, String str2, Drawable drawable, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, int i6, Integer num, TextUtils.TruncateAt truncateAt) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        this.id = str;
        this.contentDescriptionValue = str2;
        this.image = drawable;
        this.text = charSequence;
        this.imageWidthRes = i;
        this.imageHeightRes = i2;
        this.textGravity = i3;
        this.fontSizeRes = i4;
        this.fontColorRes = i5;
        this.fontStyleRes = i6;
        this.maxLines = num;
        this.ellipsize = truncateAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageStyleTextLayoutDisplayModel(String str, String str2, Drawable drawable, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, int i6, Integer num, TextUtils.TruncateAt truncateAt, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i7 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : drawable, (i7 & 8) != 0 ? null : charSequence, (i7 & 16) != 0 ? d.margin_normal : i, (i7 & 32) != 0 ? d.margin_normal : i2, (i7 & 64) != 0 ? 8388611 : i3, (i7 & Barcode.ITF) != 0 ? d.font_size_16 : i4, (i7 & 256) != 0 ? c.hyperion_cool_gray_700 : i5, (i7 & Barcode.UPC_A) != 0 ? f.twdc_font_light : i6, (i7 & Barcode.UPC_E) != 0 ? null : num, (i7 & Barcode.PDF417) != 0 ? null : truncateAt);
    }
}
