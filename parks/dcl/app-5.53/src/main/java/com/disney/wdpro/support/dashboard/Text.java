package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.flex.ColorUI;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Text;", "Ljava/io/Serializable;", "", "text", "accessibilityText", "Lcom/disney/wdpro/support/dashboard/TextStyle;", "textStyle", "textColorHex", "Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundColor", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/TextStyle;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getAccessibilityText", "Lcom/disney/wdpro/support/dashboard/TextStyle;", "getTextStyle", "()Lcom/disney/wdpro/support/dashboard/TextStyle;", "getTextColorHex", "getTextColorHex$annotations", "()V", "Lcom/disney/wdpro/support/flex/ColorUI;", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getTextColor", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Text implements Serializable {
    private final String accessibilityText;
    private final ColorUI backgroundColor;
    private final String text;
    private final ColorUI textColor;
    private final String textColorHex;
    private final TextStyle textStyle;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Text)) {
            return false;
        }
        Text text = (Text) other;
        return Intrinsics.areEqual(this.text, text.text) && Intrinsics.areEqual(this.accessibilityText, text.accessibilityText) && this.textStyle == text.textStyle && Intrinsics.areEqual(this.textColorHex, text.textColorHex) && Intrinsics.areEqual(this.backgroundColor, text.backgroundColor) && Intrinsics.areEqual(this.textColor, text.textColor);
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

    public String toString() {
        return "Text(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", textStyle=" + this.textStyle + ", textColorHex=" + this.textColorHex + ", backgroundColor=" + this.backgroundColor + ", textColor=" + this.textColor + ")";
    }

    @JsonCreator
    public Text(@JsonProperty("text") String str, @JsonProperty("accessibilityText") String str2, @JsonProperty("textStyle") TextStyle textStyle, @JsonProperty("textColorHex") String str3, @JsonProperty("backgroundColor") ColorUI colorUI, @JsonProperty("textColor") ColorUI colorUI2) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.accessibilityText = str2;
        this.textStyle = textStyle;
        this.textColorHex = str3;
        this.backgroundColor = colorUI;
        this.textColor = colorUI2;
    }

    public final String getText() {
        return this.text;
    }

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public /* synthetic */ Text(String str, String str2, TextStyle textStyle, String str3, ColorUI colorUI, ColorUI colorUI2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? TextStyle.DEFAULT : textStyle, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : colorUI, (i & 32) != 0 ? null : colorUI2);
    }
}
