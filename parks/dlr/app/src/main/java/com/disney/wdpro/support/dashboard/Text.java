package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.flex.ColorUI;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Text;", "Ljava/io/Serializable;", "text", "", "accessibilityText", "textStyle", "Lcom/disney/wdpro/support/dashboard/TextStyle;", "textColorHex", "backgroundColor", "Lcom/disney/wdpro/support/flex/ColorUI;", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/TextStyle;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;)V", "getText", "()Ljava/lang/String;", "getAccessibilityText", "getTextStyle", "()Lcom/disney/wdpro/support/dashboard/TextStyle;", "getTextColorHex$annotations", "()V", "getTextColorHex", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getTextColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Text implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final String accessibilityText;

    @Nullable
    private final ColorUI backgroundColor;

    @NotNull
    private final String text;

    @Nullable
    private final ColorUI textColor;

    @Nullable
    private final String textColorHex;

    @Nullable
    private final TextStyle textStyle;

    @JsonCreator
    public Text(@JsonProperty("text") @NotNull String str, @JsonProperty("accessibilityText") @Nullable String str2, @JsonProperty("textStyle") @Nullable TextStyle textStyle, @JsonProperty("textColorHex") @Nullable String str3, @JsonProperty("backgroundColor") @Nullable ColorUI colorUI, @JsonProperty("textColor") @Nullable ColorUI colorUI2) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.accessibilityText = str2;
        this.textStyle = textStyle;
        this.textColorHex = str3;
        this.backgroundColor = colorUI;
        this.textColor = colorUI2;
    }

    public static /* synthetic */ Text copy$default(Text text, String str, String str2, TextStyle textStyle, String str3, ColorUI colorUI, ColorUI colorUI2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = text.text;
        }
        if ((i & 2) != 0) {
            str2 = text.accessibilityText;
        }
        if ((i & 4) != 0) {
            textStyle = text.textStyle;
        }
        if ((i & 8) != 0) {
            str3 = text.textColorHex;
        }
        if ((i & 16) != 0) {
            colorUI = text.backgroundColor;
        }
        if ((i & 32) != 0) {
            colorUI2 = text.textColor;
        }
        ColorUI colorUI3 = colorUI;
        ColorUI colorUI4 = colorUI2;
        return text.copy(str, str2, textStyle, str3, colorUI3, colorUI4);
    }

    @Deprecated(message = "use [Text.textColor] field")
    public static /* synthetic */ void getTextColorHex$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColorHex() {
        return this.textColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ColorUI getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final Text copy(@JsonProperty("text") @NotNull String text, @JsonProperty("accessibilityText") @Nullable String accessibilityText, @JsonProperty("textStyle") @Nullable TextStyle textStyle, @JsonProperty("textColorHex") @Nullable String textColorHex, @JsonProperty("backgroundColor") @Nullable ColorUI backgroundColor, @JsonProperty("textColor") @Nullable ColorUI textColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Text(text, accessibilityText, textStyle, textColorHex, backgroundColor, textColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Text)) {
            return false;
        }
        Text text = (Text) other;
        return Intrinsics.areEqual(this.text, text.text) && Intrinsics.areEqual(this.accessibilityText, text.accessibilityText) && this.textStyle == text.textStyle && Intrinsics.areEqual(this.textColorHex, text.textColorHex) && Intrinsics.areEqual(this.backgroundColor, text.backgroundColor) && Intrinsics.areEqual(this.textColor, text.textColor);
    }

    @Nullable
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Nullable
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final ColorUI getTextColor() {
        return this.textColor;
    }

    @Nullable
    public final String getTextColorHex() {
        return this.textColorHex;
    }

    @Nullable
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.accessibilityText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextStyle textStyle = this.textStyle;
        int iHashCode3 = (iHashCode2 + (textStyle == null ? 0 : textStyle.hashCode())) * 31;
        String str2 = this.textColorHex;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ColorUI colorUI = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (colorUI == null ? 0 : colorUI.hashCode())) * 31;
        ColorUI colorUI2 = this.textColor;
        return iHashCode5 + (colorUI2 != null ? colorUI2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Text(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", textStyle=" + this.textStyle + ", textColorHex=" + this.textColorHex + ", backgroundColor=" + this.backgroundColor + ", textColor=" + this.textColor + ")";
    }

    public /* synthetic */ Text(String str, String str2, TextStyle textStyle, String str3, ColorUI colorUI, ColorUI colorUI2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? TextStyle.DEFAULT : textStyle, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : colorUI, (i & 32) != 0 ? null : colorUI2);
    }
}
