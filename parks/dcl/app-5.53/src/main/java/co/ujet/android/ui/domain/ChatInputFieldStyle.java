package co.ujet.android.ui.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatInputFieldStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012¨\u0006'"}, d2 = {"Lco/ujet/android/ui/domain/ChatInputFieldStyle;", "", "cursorColor", "", "placeholderText", "cornerRadius", "font", "Lco/ujet/android/ui/domain/FontStyle;", "border", "Lco/ujet/android/ui/domain/BorderStyle;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lco/ujet/android/ui/domain/FontStyle;Lco/ujet/android/ui/domain/BorderStyle;)V", "getBorder", "()Lco/ujet/android/ui/domain/BorderStyle;", "setBorder", "(Lco/ujet/android/ui/domain/BorderStyle;)V", "getCornerRadius", "()Ljava/lang/String;", "setCornerRadius", "(Ljava/lang/String;)V", "getCursorColor", "setCursorColor", "getFont", "()Lco/ujet/android/ui/domain/FontStyle;", "setFont", "(Lco/ujet/android/ui/domain/FontStyle;)V", "getPlaceholderText", "setPlaceholderText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ChatInputFieldStyle {

    @SerializedName("border")
    private BorderStyle border;

    @SerializedName("corner_radius")
    private String cornerRadius;

    @SerializedName("cursor_color_reference")
    private String cursorColor;

    @SerializedName("font")
    private FontStyle font;

    @SerializedName("placeholder_text")
    private String placeholderText;

    public ChatInputFieldStyle() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ChatInputFieldStyle copy$default(ChatInputFieldStyle chatInputFieldStyle, String str, String str2, String str3, FontStyle fontStyle, BorderStyle borderStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatInputFieldStyle.cursorColor;
        }
        if ((i & 2) != 0) {
            str2 = chatInputFieldStyle.placeholderText;
        }
        if ((i & 4) != 0) {
            str3 = chatInputFieldStyle.cornerRadius;
        }
        if ((i & 8) != 0) {
            fontStyle = chatInputFieldStyle.font;
        }
        if ((i & 16) != 0) {
            borderStyle = chatInputFieldStyle.border;
        }
        BorderStyle borderStyle2 = borderStyle;
        String str4 = str3;
        return chatInputFieldStyle.copy(str, str2, str4, fontStyle, borderStyle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCursorColor() {
        return this.cursorColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FontStyle getFont() {
        return this.font;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BorderStyle getBorder() {
        return this.border;
    }

    public final ChatInputFieldStyle copy(String cursorColor, String placeholderText, String cornerRadius, FontStyle font, BorderStyle border) {
        return new ChatInputFieldStyle(cursorColor, placeholderText, cornerRadius, font, border);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatInputFieldStyle)) {
            return false;
        }
        ChatInputFieldStyle chatInputFieldStyle = (ChatInputFieldStyle) other;
        return Intrinsics.areEqual(this.cursorColor, chatInputFieldStyle.cursorColor) && Intrinsics.areEqual(this.placeholderText, chatInputFieldStyle.placeholderText) && Intrinsics.areEqual(this.cornerRadius, chatInputFieldStyle.cornerRadius) && Intrinsics.areEqual(this.font, chatInputFieldStyle.font) && Intrinsics.areEqual(this.border, chatInputFieldStyle.border);
    }

    public int hashCode() {
        String str = this.cursorColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeholderText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cornerRadius;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FontStyle fontStyle = this.font;
        int iHashCode4 = (iHashCode3 + (fontStyle == null ? 0 : fontStyle.hashCode())) * 31;
        BorderStyle borderStyle = this.border;
        return iHashCode4 + (borderStyle != null ? borderStyle.hashCode() : 0);
    }

    public String toString() {
        return "ChatInputFieldStyle(cursorColor=" + this.cursorColor + ", placeholderText=" + this.placeholderText + ", cornerRadius=" + this.cornerRadius + ", font=" + this.font + ", border=" + this.border + ")";
    }

    public ChatInputFieldStyle(String str, String str2, String str3, FontStyle fontStyle, BorderStyle borderStyle) {
        this.cursorColor = str;
        this.placeholderText = str2;
        this.cornerRadius = str3;
        this.font = fontStyle;
        this.border = borderStyle;
    }

    public /* synthetic */ ChatInputFieldStyle(String str, String str2, String str3, FontStyle fontStyle, BorderStyle borderStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : fontStyle, (i & 16) != 0 ? null : borderStyle);
    }

    public final String getCursorColor() {
        return this.cursorColor;
    }

    public final void setCursorColor(String str) {
        this.cursorColor = str;
    }

    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    public final void setPlaceholderText(String str) {
        this.placeholderText = str;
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
}
