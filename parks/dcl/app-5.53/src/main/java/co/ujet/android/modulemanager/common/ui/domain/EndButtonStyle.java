package co.ujet.android.modulemanager.common.ui.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndButtonStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/domain/EndButtonStyle;", "", "visible", "", "font", "Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "(Ljava/lang/Boolean;Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;)V", "getFont", "()Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "setFont", "(Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;)V", "getVisible", "()Ljava/lang/Boolean;", "setVisible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;)Lco/ujet/android/modulemanager/common/ui/domain/EndButtonStyle;", "equals", "other", "hashCode", "", "toString", "", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class EndButtonStyle {
    private FontStyle font;
    private Boolean visible;

    /* JADX WARN: Multi-variable type inference failed */
    public EndButtonStyle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EndButtonStyle copy$default(EndButtonStyle endButtonStyle, Boolean bool, FontStyle fontStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = endButtonStyle.visible;
        }
        if ((i & 2) != 0) {
            fontStyle = endButtonStyle.font;
        }
        return endButtonStyle.copy(bool, fontStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FontStyle getFont() {
        return this.font;
    }

    public final EndButtonStyle copy(Boolean visible, FontStyle font) {
        return new EndButtonStyle(visible, font);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndButtonStyle)) {
            return false;
        }
        EndButtonStyle endButtonStyle = (EndButtonStyle) other;
        return Intrinsics.areEqual(this.visible, endButtonStyle.visible) && Intrinsics.areEqual(this.font, endButtonStyle.font);
    }

    public int hashCode() {
        Boolean bool = this.visible;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        FontStyle fontStyle = this.font;
        return iHashCode + (fontStyle != null ? fontStyle.hashCode() : 0);
    }

    public String toString() {
        return "EndButtonStyle(visible=" + this.visible + ", font=" + this.font + ")";
    }

    public EndButtonStyle(Boolean bool, FontStyle fontStyle) {
        this.visible = bool;
        this.font = fontStyle;
    }

    public /* synthetic */ EndButtonStyle(Boolean bool, FontStyle fontStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.TRUE : bool, (i & 2) != 0 ? null : fontStyle);
    }

    public final Boolean getVisible() {
        return this.visible;
    }

    public final void setVisible(Boolean bool) {
        this.visible = bool;
    }

    public final FontStyle getFont() {
        return this.font;
    }

    public final void setFont(FontStyle fontStyle) {
        this.font = fontStyle;
    }
}
