package gl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.i, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, d2 = {"Lgl/i;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "fontFamily", C4Constants.LogDomain.DEFAULT, "fontSize", C4Constants.LogDomain.DEFAULT, "fontWeight", "lineHeight", "letterSpacing", "<init>", "(Ljava/lang/String;FIFF)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "F", "()F", "c", "I", "d", "e", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Typography {
    public static final int f = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String fontFamily;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float fontSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int fontWeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float lineHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final float letterSpacing;

    public Typography(@NotNull String str, float f2, int i, float f3, float f4) {
        Intrinsics.checkNotNullParameter(str, "fontFamily");
        this.fontFamily = str;
        this.fontSize = f2;
        this.fontWeight = i;
        this.lineHeight = f3;
        this.letterSpacing = f4;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getLineHeight() {
        return this.lineHeight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return Intrinsics.areEqual(this.fontFamily, typography.fontFamily) && Float.compare(this.fontSize, typography.fontSize) == 0 && this.fontWeight == typography.fontWeight && Float.compare(this.lineHeight, typography.lineHeight) == 0 && Float.compare(this.letterSpacing, typography.letterSpacing) == 0;
    }

    public int hashCode() {
        return (((((((this.fontFamily.hashCode() * 31) + Float.hashCode(this.fontSize)) * 31) + Integer.hashCode(this.fontWeight)) * 31) + Float.hashCode(this.lineHeight)) * 31) + Float.hashCode(this.letterSpacing);
    }

    @NotNull
    public String toString() {
        return "Typography(fontFamily=" + this.fontFamily + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", lineHeight=" + this.lineHeight + ", letterSpacing=" + this.letterSpacing + ")";
    }
}
