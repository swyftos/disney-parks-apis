package co.ujet.android.ui.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ButtonStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lco/ujet/android/ui/domain/ButtonStyle;", "", "backgroundColor", "", "cornerRadius", "border", "Lco/ujet/android/ui/domain/BorderStyle;", "font", "Lco/ujet/android/ui/domain/FontStyle;", "(Ljava/lang/String;Ljava/lang/String;Lco/ujet/android/ui/domain/BorderStyle;Lco/ujet/android/ui/domain/FontStyle;)V", "getBackgroundColor", "()Ljava/lang/String;", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "(Ljava/lang/String;)V", "getBorder", "()Lco/ujet/android/ui/domain/BorderStyle;", "setBorder", "(Lco/ujet/android/ui/domain/BorderStyle;)V", "getCornerRadius", "setCornerRadius", "getFont", "()Lco/ujet/android/ui/domain/FontStyle;", "setFont", "(Lco/ujet/android/ui/domain/FontStyle;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ButtonStyle {

    @SerializedName("background_color_reference")
    private String backgroundColor;

    @SerializedName("border")
    private BorderStyle border;

    @SerializedName("corner_radius")
    private String cornerRadius;

    @SerializedName("font")
    private FontStyle font;

    public ButtonStyle() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ButtonStyle copy$default(ButtonStyle buttonStyle, String str, String str2, BorderStyle borderStyle, FontStyle fontStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = buttonStyle.backgroundColor;
        }
        if ((i & 2) != 0) {
            str2 = buttonStyle.cornerRadius;
        }
        if ((i & 4) != 0) {
            borderStyle = buttonStyle.border;
        }
        if ((i & 8) != 0) {
            fontStyle = buttonStyle.font;
        }
        return buttonStyle.copy(str, str2, borderStyle, fontStyle);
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
    public final BorderStyle getBorder() {
        return this.border;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FontStyle getFont() {
        return this.font;
    }

    public final ButtonStyle copy(String backgroundColor, String cornerRadius, BorderStyle border, FontStyle font) {
        return new ButtonStyle(backgroundColor, cornerRadius, border, font);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonStyle)) {
            return false;
        }
        ButtonStyle buttonStyle = (ButtonStyle) other;
        return Intrinsics.areEqual(this.backgroundColor, buttonStyle.backgroundColor) && Intrinsics.areEqual(this.cornerRadius, buttonStyle.cornerRadius) && Intrinsics.areEqual(this.border, buttonStyle.border) && Intrinsics.areEqual(this.font, buttonStyle.font);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cornerRadius;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BorderStyle borderStyle = this.border;
        int iHashCode3 = (iHashCode2 + (borderStyle == null ? 0 : borderStyle.hashCode())) * 31;
        FontStyle fontStyle = this.font;
        return iHashCode3 + (fontStyle != null ? fontStyle.hashCode() : 0);
    }

    public String toString() {
        return "ButtonStyle(backgroundColor=" + this.backgroundColor + ", cornerRadius=" + this.cornerRadius + ", border=" + this.border + ", font=" + this.font + ")";
    }

    public ButtonStyle(String str, String str2, BorderStyle borderStyle, FontStyle fontStyle) {
        this.backgroundColor = str;
        this.cornerRadius = str2;
        this.border = borderStyle;
        this.font = fontStyle;
    }

    public /* synthetic */ ButtonStyle(String str, String str2, BorderStyle borderStyle, FontStyle fontStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : borderStyle, (i & 8) != 0 ? null : fontStyle);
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

    public final BorderStyle getBorder() {
        return this.border;
    }

    public final void setBorder(BorderStyle borderStyle) {
        this.border = borderStyle;
    }

    public final FontStyle getFont() {
        return this.font;
    }

    public final void setFont(FontStyle fontStyle) {
        this.font = fontStyle;
    }
}
