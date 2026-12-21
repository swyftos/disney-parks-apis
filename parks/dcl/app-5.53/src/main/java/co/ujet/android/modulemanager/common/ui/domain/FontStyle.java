package co.ujet.android.modulemanager.common.ui.domain;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J>\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\f¨\u0006\""}, d2 = {"Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "", "colorReference", "", MessagingConstants.ContentCard.UIKeys.STYLE, "family", "size", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getColorReference", "()Ljava/lang/String;", "setColorReference", "(Ljava/lang/String;)V", "getFamily", "setFamily", "getSize", "()Ljava/lang/Integer;", "setSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStyle", "setStyle", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "equals", "", "other", "hashCode", "toString", "Style", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FontStyle {
    private String colorReference;
    private String family;
    private Integer size;
    private String style;

    public FontStyle() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ FontStyle copy$default(FontStyle fontStyle, String str, String str2, String str3, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fontStyle.colorReference;
        }
        if ((i & 2) != 0) {
            str2 = fontStyle.style;
        }
        if ((i & 4) != 0) {
            str3 = fontStyle.family;
        }
        if ((i & 8) != 0) {
            num = fontStyle.size;
        }
        return fontStyle.copy(str, str2, str3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColorReference() {
        return this.colorReference;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFamily() {
        return this.family;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    public final FontStyle copy(String colorReference, String style, String family, Integer size) {
        return new FontStyle(colorReference, style, family, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontStyle)) {
            return false;
        }
        FontStyle fontStyle = (FontStyle) other;
        return Intrinsics.areEqual(this.colorReference, fontStyle.colorReference) && Intrinsics.areEqual(this.style, fontStyle.style) && Intrinsics.areEqual(this.family, fontStyle.family) && Intrinsics.areEqual(this.size, fontStyle.size);
    }

    public int hashCode() {
        String str = this.colorReference;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.style;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.family;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.size;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "FontStyle(colorReference=" + this.colorReference + ", style=" + this.style + ", family=" + this.family + ", size=" + this.size + ")";
    }

    public FontStyle(String str, String str2, String str3, Integer num) {
        this.colorReference = str;
        this.style = str2;
        this.family = str3;
        this.size = num;
    }

    public /* synthetic */ FontStyle(String str, String str2, String str3, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num);
    }

    public final String getColorReference() {
        return this.colorReference;
    }

    public final void setColorReference(String str) {
        this.colorReference = str;
    }

    public final String getStyle() {
        return this.style;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public final String getFamily() {
        return this.family;
    }

    public final void setFamily(String str) {
        this.family = str;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final void setSize(Integer num) {
        this.size = num;
    }

    /* JADX INFO: compiled from: FontStyle.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/domain/FontStyle$Style;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NORMAL", "BOLD", "ITALIC", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Style {
        NORMAL(""),
        BOLD("bold"),
        ITALIC("italic");

        private final String value;

        Style(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }
}
