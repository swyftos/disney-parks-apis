package com.disney.hkdluilib.view.styletextview;

import android.text.TextUtils;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jz\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\bHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00063"}, d2 = {"Lcom/disney/hkdluilib/view/styletextview/StyleTextViewDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", "text", "", "fontColorRes", "", "fontStyleRes", "fontSizeRes", "fontWeight", "gravity", "maxLines", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;IIIIILjava/lang/Integer;Landroid/text/TextUtils$TruncateAt;)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getText", "()Ljava/lang/CharSequence;", "getFontColorRes", "()I", "getFontStyleRes", "getFontSizeRes", "getFontWeight", "getGravity", "getMaxLines", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEllipsize", "()Landroid/text/TextUtils$TruncateAt;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;IIIIILjava/lang/Integer;Landroid/text/TextUtils$TruncateAt;)Lcom/disney/hkdluilib/view/styletextview/StyleTextViewDisplayModel;", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StyleTextViewDisplayModel {
    public static final int $stable = 8;
    private final String contentDescriptionValue;
    private final TextUtils.TruncateAt ellipsize;
    private final int fontColorRes;
    private final int fontSizeRes;
    private final int fontStyleRes;
    private final int fontWeight;
    private final int gravity;
    private final String id;
    private final Integer maxLines;
    private final CharSequence text;

    public StyleTextViewDisplayModel(String str, String str2, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, Integer num, TextUtils.TruncateAt truncateAt) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        this.id = str;
        this.contentDescriptionValue = str2;
        this.text = charSequence;
        this.fontColorRes = i;
        this.fontStyleRes = i2;
        this.fontSizeRes = i3;
        this.fontWeight = i4;
        this.gravity = i5;
        this.maxLines = num;
        this.ellipsize = truncateAt;
    }

    public static /* synthetic */ StyleTextViewDisplayModel copy$default(StyleTextViewDisplayModel styleTextViewDisplayModel, String str, String str2, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, Integer num, TextUtils.TruncateAt truncateAt, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = styleTextViewDisplayModel.id;
        }
        if ((i6 & 2) != 0) {
            str2 = styleTextViewDisplayModel.contentDescriptionValue;
        }
        if ((i6 & 4) != 0) {
            charSequence = styleTextViewDisplayModel.text;
        }
        if ((i6 & 8) != 0) {
            i = styleTextViewDisplayModel.fontColorRes;
        }
        if ((i6 & 16) != 0) {
            i2 = styleTextViewDisplayModel.fontStyleRes;
        }
        if ((i6 & 32) != 0) {
            i3 = styleTextViewDisplayModel.fontSizeRes;
        }
        if ((i6 & 64) != 0) {
            i4 = styleTextViewDisplayModel.fontWeight;
        }
        if ((i6 & Barcode.ITF) != 0) {
            i5 = styleTextViewDisplayModel.gravity;
        }
        if ((i6 & 256) != 0) {
            num = styleTextViewDisplayModel.maxLines;
        }
        if ((i6 & Barcode.UPC_A) != 0) {
            truncateAt = styleTextViewDisplayModel.ellipsize;
        }
        Integer num2 = num;
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        int i7 = i4;
        int i8 = i5;
        int i9 = i2;
        int i10 = i3;
        return styleTextViewDisplayModel.copy(str, str2, charSequence, i, i9, i10, i7, i8, num2, truncateAt2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextUtils.TruncateAt getEllipsize() {
        return this.ellipsize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFontColorRes() {
        return this.fontColorRes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFontStyleRes() {
        return this.fontStyleRes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFontSizeRes() {
        return this.fontSizeRes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final StyleTextViewDisplayModel copy(String id, String contentDescriptionValue, CharSequence text, int fontColorRes, int fontStyleRes, int fontSizeRes, int fontWeight, int gravity, Integer maxLines, TextUtils.TruncateAt ellipsize) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new StyleTextViewDisplayModel(id, contentDescriptionValue, text, fontColorRes, fontStyleRes, fontSizeRes, fontWeight, gravity, maxLines, ellipsize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleTextViewDisplayModel)) {
            return false;
        }
        StyleTextViewDisplayModel styleTextViewDisplayModel = (StyleTextViewDisplayModel) other;
        return Intrinsics.areEqual(this.id, styleTextViewDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, styleTextViewDisplayModel.contentDescriptionValue) && Intrinsics.areEqual(this.text, styleTextViewDisplayModel.text) && this.fontColorRes == styleTextViewDisplayModel.fontColorRes && this.fontStyleRes == styleTextViewDisplayModel.fontStyleRes && this.fontSizeRes == styleTextViewDisplayModel.fontSizeRes && this.fontWeight == styleTextViewDisplayModel.fontWeight && this.gravity == styleTextViewDisplayModel.gravity && Intrinsics.areEqual(this.maxLines, styleTextViewDisplayModel.maxLines) && this.ellipsize == styleTextViewDisplayModel.ellipsize;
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

    public final int getFontWeight() {
        return this.fontWeight;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.text;
        int iHashCode3 = (((((((((((iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.fontColorRes)) * 31) + Integer.hashCode(this.fontStyleRes)) * 31) + Integer.hashCode(this.fontSizeRes)) * 31) + Integer.hashCode(this.fontWeight)) * 31) + Integer.hashCode(this.gravity)) * 31;
        Integer num = this.maxLines;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        TextUtils.TruncateAt truncateAt = this.ellipsize;
        return iHashCode4 + (truncateAt != null ? truncateAt.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.contentDescriptionValue;
        CharSequence charSequence = this.text;
        return "StyleTextViewDisplayModel(id=" + str + ", contentDescriptionValue=" + str2 + ", text=" + ((Object) charSequence) + ", fontColorRes=" + this.fontColorRes + ", fontStyleRes=" + this.fontStyleRes + ", fontSizeRes=" + this.fontSizeRes + ", fontWeight=" + this.fontWeight + ", gravity=" + this.gravity + ", maxLines=" + this.maxLines + ", ellipsize=" + this.ellipsize + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StyleTextViewDisplayModel(String str, String str2, CharSequence charSequence, int i, int i2, int i3, int i4, int i5, Integer num, TextUtils.TruncateAt truncateAt, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i6 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i6 & 2) != 0 ? null : str2, charSequence, (i6 & 8) != 0 ? c.hyperion_cool_gray_700 : i, (i6 & 16) != 0 ? f.twdc_font_light : i2, (i6 & 32) != 0 ? d.font_size_16 : i3, (i6 & 64) != 0 ? 0 : i4, (i6 & Barcode.ITF) != 0 ? 8388611 : i5, (i6 & 256) != 0 ? null : num, (i6 & Barcode.UPC_A) != 0 ? null : truncateAt);
    }
}
