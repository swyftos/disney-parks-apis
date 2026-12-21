package co.ujet.android.modulemanager.common.ui.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeStampStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/domain/TimeStampStyle;", "", "font", "Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "(Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;)V", "getFont", "()Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "setFont", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TimeStampStyle {
    private FontStyle font;

    /* JADX WARN: Illegal instructions before constructor call */
    public TimeStampStyle() {
        FontStyle fontStyle = null;
        this(fontStyle, 1, fontStyle);
    }

    public static /* synthetic */ TimeStampStyle copy$default(TimeStampStyle timeStampStyle, FontStyle fontStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            fontStyle = timeStampStyle.font;
        }
        return timeStampStyle.copy(fontStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FontStyle getFont() {
        return this.font;
    }

    public final TimeStampStyle copy(FontStyle font) {
        return new TimeStampStyle(font);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TimeStampStyle) && Intrinsics.areEqual(this.font, ((TimeStampStyle) other).font);
    }

    public int hashCode() {
        FontStyle fontStyle = this.font;
        if (fontStyle == null) {
            return 0;
        }
        return fontStyle.hashCode();
    }

    public String toString() {
        return "TimeStampStyle(font=" + this.font + ")";
    }

    public TimeStampStyle(FontStyle fontStyle) {
        this.font = fontStyle;
    }

    public /* synthetic */ TimeStampStyle(FontStyle fontStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fontStyle);
    }

    public final FontStyle getFont() {
        return this.font;
    }

    public final void setFont(FontStyle fontStyle) {
        this.font = fontStyle;
    }
}
