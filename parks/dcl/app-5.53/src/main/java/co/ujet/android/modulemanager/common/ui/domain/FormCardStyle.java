package co.ujet.android.modulemanager.common.ui.domain;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormCardStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$¨\u00065"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/domain/FormCardStyle;", "", "backgroundColor", "", "cornerRadius", "font", "Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "border", "Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;", "title", "Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;", "subtitle", MessagingConstants.ContentCard.UIKeys.IMAGE, "Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;", "(Ljava/lang/String;Ljava/lang/String;Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;)V", "getBackgroundColor", "()Ljava/lang/String;", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "(Ljava/lang/String;)V", "getBorder", "()Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;", "setBorder", "(Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;)V", "getCornerRadius", "setCornerRadius", "getFont", "()Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "setFont", "(Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;)V", "getImage", "()Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;", "setImage", "(Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;)V", "getSubtitle", "()Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;", "setSubtitle", "(Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;)V", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FormCardStyle {
    private String backgroundColor;
    private BorderStyle border;
    private String cornerRadius;
    private FontStyle font;
    private ImageStyle image;
    private TextStyle subtitle;
    private TextStyle title;

    public FormCardStyle() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ FormCardStyle copy$default(FormCardStyle formCardStyle, String str, String str2, FontStyle fontStyle, BorderStyle borderStyle, TextStyle textStyle, TextStyle textStyle2, ImageStyle imageStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = formCardStyle.backgroundColor;
        }
        if ((i & 2) != 0) {
            str2 = formCardStyle.cornerRadius;
        }
        if ((i & 4) != 0) {
            fontStyle = formCardStyle.font;
        }
        if ((i & 8) != 0) {
            borderStyle = formCardStyle.border;
        }
        if ((i & 16) != 0) {
            textStyle = formCardStyle.title;
        }
        if ((i & 32) != 0) {
            textStyle2 = formCardStyle.subtitle;
        }
        if ((i & 64) != 0) {
            imageStyle = formCardStyle.image;
        }
        TextStyle textStyle3 = textStyle2;
        ImageStyle imageStyle2 = imageStyle;
        TextStyle textStyle4 = textStyle;
        FontStyle fontStyle2 = fontStyle;
        return formCardStyle.copy(str, str2, fontStyle2, borderStyle, textStyle4, textStyle3, imageStyle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FontStyle getFont() {
        return this.font;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BorderStyle getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextStyle getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextStyle getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageStyle getImage() {
        return this.image;
    }

    public final FormCardStyle copy(String backgroundColor, String cornerRadius, FontStyle font, BorderStyle border, TextStyle title, TextStyle subtitle, ImageStyle image) {
        return new FormCardStyle(backgroundColor, cornerRadius, font, border, title, subtitle, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormCardStyle)) {
            return false;
        }
        FormCardStyle formCardStyle = (FormCardStyle) other;
        return Intrinsics.areEqual(this.backgroundColor, formCardStyle.backgroundColor) && Intrinsics.areEqual(this.cornerRadius, formCardStyle.cornerRadius) && Intrinsics.areEqual(this.font, formCardStyle.font) && Intrinsics.areEqual(this.border, formCardStyle.border) && Intrinsics.areEqual(this.title, formCardStyle.title) && Intrinsics.areEqual(this.subtitle, formCardStyle.subtitle) && Intrinsics.areEqual(this.image, formCardStyle.image);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cornerRadius;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FontStyle fontStyle = this.font;
        int iHashCode3 = (iHashCode2 + (fontStyle == null ? 0 : fontStyle.hashCode())) * 31;
        BorderStyle borderStyle = this.border;
        int iHashCode4 = (iHashCode3 + (borderStyle == null ? 0 : borderStyle.hashCode())) * 31;
        TextStyle textStyle = this.title;
        int iHashCode5 = (iHashCode4 + (textStyle == null ? 0 : textStyle.hashCode())) * 31;
        TextStyle textStyle2 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (textStyle2 == null ? 0 : textStyle2.hashCode())) * 31;
        ImageStyle imageStyle = this.image;
        return iHashCode6 + (imageStyle != null ? imageStyle.hashCode() : 0);
    }

    public String toString() {
        return "FormCardStyle(backgroundColor=" + this.backgroundColor + ", cornerRadius=" + this.cornerRadius + ", font=" + this.font + ", border=" + this.border + ", title=" + this.title + ", subtitle=" + this.subtitle + ", image=" + this.image + ")";
    }

    public FormCardStyle(String str, String str2, FontStyle fontStyle, BorderStyle borderStyle, TextStyle textStyle, TextStyle textStyle2, ImageStyle imageStyle) {
        this.backgroundColor = str;
        this.cornerRadius = str2;
        this.font = fontStyle;
        this.border = borderStyle;
        this.title = textStyle;
        this.subtitle = textStyle2;
        this.image = imageStyle;
    }

    public /* synthetic */ FormCardStyle(String str, String str2, FontStyle fontStyle, BorderStyle borderStyle, TextStyle textStyle, TextStyle textStyle2, ImageStyle imageStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : fontStyle, (i & 8) != 0 ? null : borderStyle, (i & 16) != 0 ? null : textStyle, (i & 32) != 0 ? null : textStyle2, (i & 64) != 0 ? null : imageStyle);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final String getCornerRadius() {
        return this.cornerRadius;
    }

    public final void setCornerRadius(String str) {
        this.cornerRadius = str;
    }

    public final FontStyle getFont() {
        return this.font;
    }

    public final void setFont(FontStyle fontStyle) {
        this.font = fontStyle;
    }

    public final BorderStyle getBorder() {
        return this.border;
    }

    public final void setBorder(BorderStyle borderStyle) {
        this.border = borderStyle;
    }

    public final TextStyle getTitle() {
        return this.title;
    }

    public final void setTitle(TextStyle textStyle) {
        this.title = textStyle;
    }

    public final TextStyle getSubtitle() {
        return this.subtitle;
    }

    public final void setSubtitle(TextStyle textStyle) {
        this.subtitle = textStyle;
    }

    public final ImageStyle getImage() {
        return this.image;
    }

    public final void setImage(ImageStyle imageStyle) {
        this.image = imageStyle;
    }
}
