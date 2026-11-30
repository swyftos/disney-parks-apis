package gl;

import androidx.compose.ui.graphics.i0;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.h, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010$R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b%\u0010*R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b'\u0010*¨\u0006,"}, d2 = {"Lgl/h;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "width", "paddingTop", "paddingBottom", "iconToLabelSpacing", "Landroidx/compose/ui/graphics/i0;", "selectedTextColor", "unselectedTextColor", "iconSize", "Lgl/i;", "typography", "selectedTypography", "unselectedTypography", "<init>", "(FFFFJJFLgl/i;Lgl/i;Lgl/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "F", "i", "()F", "b", "d", "c", "e", "J", "()J", "f", "g", "h", "Lgl/i;", "getTypography", "()Lgl/i;", "j", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TabTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float paddingTop;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float paddingBottom;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float iconToLabelSpacing;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long selectedTextColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long unselectedTextColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final float iconSize;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private final Typography typography;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    private final Typography selectedTypography;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    private final Typography unselectedTypography;

    public /* synthetic */ TabTheme(float f, float f2, float f3, float f4, long j, long j2, float f5, Typography typography, Typography typography2, Typography typography3, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, j, j2, f5, typography, typography2, typography3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getIconSize() {
        return this.iconSize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getIconToLabelSpacing() {
        return this.iconToLabelSpacing;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getPaddingBottom() {
        return this.paddingBottom;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getPaddingTop() {
        return this.paddingTop;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabTheme)) {
            return false;
        }
        TabTheme tabTheme = (TabTheme) other;
        return Float.compare(this.width, tabTheme.width) == 0 && Float.compare(this.paddingTop, tabTheme.paddingTop) == 0 && Float.compare(this.paddingBottom, tabTheme.paddingBottom) == 0 && Float.compare(this.iconToLabelSpacing, tabTheme.iconToLabelSpacing) == 0 && i0.s(this.selectedTextColor, tabTheme.selectedTextColor) && i0.s(this.unselectedTextColor, tabTheme.unselectedTextColor) && Float.compare(this.iconSize, tabTheme.iconSize) == 0 && Intrinsics.areEqual(this.typography, tabTheme.typography) && Intrinsics.areEqual(this.selectedTypography, tabTheme.selectedTypography) && Intrinsics.areEqual(this.unselectedTypography, tabTheme.unselectedTypography);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Typography getSelectedTypography() {
        return this.selectedTypography;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Typography getUnselectedTypography() {
        return this.unselectedTypography;
    }

    public int hashCode() {
        return (((((((((((((((((Float.hashCode(this.width) * 31) + Float.hashCode(this.paddingTop)) * 31) + Float.hashCode(this.paddingBottom)) * 31) + Float.hashCode(this.iconToLabelSpacing)) * 31) + i0.y(this.selectedTextColor)) * 31) + i0.y(this.unselectedTextColor)) * 31) + Float.hashCode(this.iconSize)) * 31) + this.typography.hashCode()) * 31) + this.selectedTypography.hashCode()) * 31) + this.unselectedTypography.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    @NotNull
    public String toString() {
        return "TabTheme(width=" + this.width + ", paddingTop=" + this.paddingTop + ", paddingBottom=" + this.paddingBottom + ", iconToLabelSpacing=" + this.iconToLabelSpacing + ", selectedTextColor=" + i0.z(this.selectedTextColor) + ", unselectedTextColor=" + i0.z(this.unselectedTextColor) + ", iconSize=" + this.iconSize + ", typography=" + this.typography + ", selectedTypography=" + this.selectedTypography + ", unselectedTypography=" + this.unselectedTypography + ")";
    }

    private TabTheme(float f, float f2, float f3, float f4, long j, long j2, float f5, Typography typography, Typography typography2, Typography typography3) {
        Intrinsics.checkNotNullParameter(typography, "typography");
        Intrinsics.checkNotNullParameter(typography2, "selectedTypography");
        Intrinsics.checkNotNullParameter(typography3, "unselectedTypography");
        this.width = f;
        this.paddingTop = f2;
        this.paddingBottom = f3;
        this.iconToLabelSpacing = f4;
        this.selectedTextColor = j;
        this.unselectedTextColor = j2;
        this.iconSize = f5;
        this.typography = typography;
        this.selectedTypography = typography2;
        this.unselectedTypography = typography3;
    }
}
