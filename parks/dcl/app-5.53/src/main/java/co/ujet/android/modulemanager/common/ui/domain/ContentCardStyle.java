package co.ujet.android.modulemanager.common.ui.domain;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0081\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001a¨\u0006D"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/domain/ContentCardStyle;", "", "backgroundColor", "", "cornerRadius", "font", "Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "border", "Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;", "title", "Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;", "subtitle", "body", MessagingConstants.ContentCard.UIKeys.IMAGE, "Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;", "primaryButton", "Lco/ujet/android/modulemanager/common/ui/domain/ButtonStyle;", "secondaryButton", "(Ljava/lang/String;Ljava/lang/String;Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;Lco/ujet/android/modulemanager/common/ui/domain/ButtonStyle;Lco/ujet/android/modulemanager/common/ui/domain/ButtonStyle;)V", "getBackgroundColor", "()Ljava/lang/String;", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "(Ljava/lang/String;)V", "getBody", "()Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;", "setBody", "(Lco/ujet/android/modulemanager/common/ui/domain/TextStyle;)V", "getBorder", "()Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;", "setBorder", "(Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;)V", "getCornerRadius", "setCornerRadius", "getFont", "()Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "setFont", "(Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;)V", "getImage", "()Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;", "setImage", "(Lco/ujet/android/modulemanager/common/ui/domain/ImageStyle;)V", "getPrimaryButton", "()Lco/ujet/android/modulemanager/common/ui/domain/ButtonStyle;", "setPrimaryButton", "(Lco/ujet/android/modulemanager/common/ui/domain/ButtonStyle;)V", "getSecondaryButton", "setSecondaryButton", "getSubtitle", "setSubtitle", "getTitle", "setTitle", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ContentCardStyle {
    private String backgroundColor;
    private TextStyle body;
    private BorderStyle border;
    private String cornerRadius;
    private FontStyle font;
    private ImageStyle image;
    private ButtonStyle primaryButton;
    private ButtonStyle secondaryButton;
    private TextStyle subtitle;
    private TextStyle title;

    public ContentCardStyle() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ ContentCardStyle copy$default(ContentCardStyle contentCardStyle, String str, String str2, FontStyle fontStyle, BorderStyle borderStyle, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, ImageStyle imageStyle, ButtonStyle buttonStyle, ButtonStyle buttonStyle2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contentCardStyle.backgroundColor;
        }
        if ((i & 2) != 0) {
            str2 = contentCardStyle.cornerRadius;
        }
        if ((i & 4) != 0) {
            fontStyle = contentCardStyle.font;
        }
        if ((i & 8) != 0) {
            borderStyle = contentCardStyle.border;
        }
        if ((i & 16) != 0) {
            textStyle = contentCardStyle.title;
        }
        if ((i & 32) != 0) {
            textStyle2 = contentCardStyle.subtitle;
        }
        if ((i & 64) != 0) {
            textStyle3 = contentCardStyle.body;
        }
        if ((i & 128) != 0) {
            imageStyle = contentCardStyle.image;
        }
        if ((i & 256) != 0) {
            buttonStyle = contentCardStyle.primaryButton;
        }
        if ((i & 512) != 0) {
            buttonStyle2 = contentCardStyle.secondaryButton;
        }
        ButtonStyle buttonStyle3 = buttonStyle;
        ButtonStyle buttonStyle4 = buttonStyle2;
        TextStyle textStyle4 = textStyle3;
        ImageStyle imageStyle2 = imageStyle;
        TextStyle textStyle5 = textStyle;
        TextStyle textStyle6 = textStyle2;
        return contentCardStyle.copy(str, str2, fontStyle, borderStyle, textStyle5, textStyle6, textStyle4, imageStyle2, buttonStyle3, buttonStyle4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ButtonStyle getSecondaryButton() {
        return this.secondaryButton;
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
    public final TextStyle getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageStyle getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ButtonStyle getPrimaryButton() {
        return this.primaryButton;
    }

    public final ContentCardStyle copy(String backgroundColor, String cornerRadius, FontStyle font, BorderStyle border, TextStyle title, TextStyle subtitle, TextStyle body, ImageStyle image, ButtonStyle primaryButton, ButtonStyle secondaryButton) {
        return new ContentCardStyle(backgroundColor, cornerRadius, font, border, title, subtitle, body, image, primaryButton, secondaryButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentCardStyle)) {
            return false;
        }
        ContentCardStyle contentCardStyle = (ContentCardStyle) other;
        return Intrinsics.areEqual(this.backgroundColor, contentCardStyle.backgroundColor) && Intrinsics.areEqual(this.cornerRadius, contentCardStyle.cornerRadius) && Intrinsics.areEqual(this.font, contentCardStyle.font) && Intrinsics.areEqual(this.border, contentCardStyle.border) && Intrinsics.areEqual(this.title, contentCardStyle.title) && Intrinsics.areEqual(this.subtitle, contentCardStyle.subtitle) && Intrinsics.areEqual(this.body, contentCardStyle.body) && Intrinsics.areEqual(this.image, contentCardStyle.image) && Intrinsics.areEqual(this.primaryButton, contentCardStyle.primaryButton) && Intrinsics.areEqual(this.secondaryButton, contentCardStyle.secondaryButton);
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
        TextStyle textStyle3 = this.body;
        int iHashCode7 = (iHashCode6 + (textStyle3 == null ? 0 : textStyle3.hashCode())) * 31;
        ImageStyle imageStyle = this.image;
        int iHashCode8 = (iHashCode7 + (imageStyle == null ? 0 : imageStyle.hashCode())) * 31;
        ButtonStyle buttonStyle = this.primaryButton;
        int iHashCode9 = (iHashCode8 + (buttonStyle == null ? 0 : buttonStyle.hashCode())) * 31;
        ButtonStyle buttonStyle2 = this.secondaryButton;
        return iHashCode9 + (buttonStyle2 != null ? buttonStyle2.hashCode() : 0);
    }

    public String toString() {
        return "ContentCardStyle(backgroundColor=" + this.backgroundColor + ", cornerRadius=" + this.cornerRadius + ", font=" + this.font + ", border=" + this.border + ", title=" + this.title + ", subtitle=" + this.subtitle + ", body=" + this.body + ", image=" + this.image + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ")";
    }

    public ContentCardStyle(String str, String str2, FontStyle fontStyle, BorderStyle borderStyle, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, ImageStyle imageStyle, ButtonStyle buttonStyle, ButtonStyle buttonStyle2) {
        this.backgroundColor = str;
        this.cornerRadius = str2;
        this.font = fontStyle;
        this.border = borderStyle;
        this.title = textStyle;
        this.subtitle = textStyle2;
        this.body = textStyle3;
        this.image = imageStyle;
        this.primaryButton = buttonStyle;
        this.secondaryButton = buttonStyle2;
    }

    public /* synthetic */ ContentCardStyle(String str, String str2, FontStyle fontStyle, BorderStyle borderStyle, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, ImageStyle imageStyle, ButtonStyle buttonStyle, ButtonStyle buttonStyle2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : fontStyle, (i & 8) != 0 ? null : borderStyle, (i & 16) != 0 ? null : textStyle, (i & 32) != 0 ? null : textStyle2, (i & 64) != 0 ? null : textStyle3, (i & 128) != 0 ? null : imageStyle, (i & 256) != 0 ? null : buttonStyle, (i & 512) != 0 ? null : buttonStyle2);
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

    public final TextStyle getBody() {
        return this.body;
    }

    public final void setBody(TextStyle textStyle) {
        this.body = textStyle;
    }

    public final ImageStyle getImage() {
        return this.image;
    }

    public final void setImage(ImageStyle imageStyle) {
        this.image = imageStyle;
    }

    public final ButtonStyle getPrimaryButton() {
        return this.primaryButton;
    }

    public final void setPrimaryButton(ButtonStyle buttonStyle) {
        this.primaryButton = buttonStyle;
    }

    public final ButtonStyle getSecondaryButton() {
        return this.secondaryButton;
    }

    public final void setSecondaryButton(ButtonStyle buttonStyle) {
        this.secondaryButton = buttonStyle;
    }
}
