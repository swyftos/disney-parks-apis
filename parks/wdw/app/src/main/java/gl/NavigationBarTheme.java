package gl;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.e, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b\u001c\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b \u0010-¨\u0006."}, d2 = {"Lgl/e;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "paddingLeft", "paddingRight", "paddingTop", "paddingBottom", C4Constants.LogDomain.DEFAULT, "Lgl/d;", "gradientStops", "Lgl/g;", "surface", "Lgl/h;", "tab", "Lgl/f;", "notificationIndicator", "<init>", "(FFFFLjava/util/List;Lgl/g;Lgl/h;Lgl/f;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "F", "d", "()F", "b", "e", "c", "f", "Ljava/util/List;", "()Ljava/util/List;", "Lgl/g;", "g", "()Lgl/g;", "Lgl/h;", "h", "()Lgl/h;", "Lgl/f;", "()Lgl/f;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NavigationBarTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float paddingLeft;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float paddingRight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float paddingTop;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float paddingBottom;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<GradientStop> gradientStops;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final SurfaceTheme surface;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final TabTheme tab;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private final NotificationIndicatorTheme notificationIndicator;

    public NavigationBarTheme(float f, float f2, float f3, float f4, @NotNull List<GradientStop> list, @NotNull SurfaceTheme surfaceTheme, @NotNull TabTheme tabTheme, @NotNull NotificationIndicatorTheme notificationIndicatorTheme) {
        Intrinsics.checkNotNullParameter(list, "gradientStops");
        Intrinsics.checkNotNullParameter(surfaceTheme, "surface");
        Intrinsics.checkNotNullParameter(tabTheme, "tab");
        Intrinsics.checkNotNullParameter(notificationIndicatorTheme, "notificationIndicator");
        this.paddingLeft = f;
        this.paddingRight = f2;
        this.paddingTop = f3;
        this.paddingBottom = f4;
        this.gradientStops = list;
        this.surface = surfaceTheme;
        this.tab = tabTheme;
        this.notificationIndicator = notificationIndicatorTheme;
    }

    @NotNull
    public final List<GradientStop> a() {
        return this.gradientStops;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final NotificationIndicatorTheme getNotificationIndicator() {
        return this.notificationIndicator;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getPaddingBottom() {
        return this.paddingBottom;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getPaddingLeft() {
        return this.paddingLeft;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getPaddingRight() {
        return this.paddingRight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationBarTheme)) {
            return false;
        }
        NavigationBarTheme navigationBarTheme = (NavigationBarTheme) other;
        return Float.compare(this.paddingLeft, navigationBarTheme.paddingLeft) == 0 && Float.compare(this.paddingRight, navigationBarTheme.paddingRight) == 0 && Float.compare(this.paddingTop, navigationBarTheme.paddingTop) == 0 && Float.compare(this.paddingBottom, navigationBarTheme.paddingBottom) == 0 && Intrinsics.areEqual(this.gradientStops, navigationBarTheme.gradientStops) && Intrinsics.areEqual(this.surface, navigationBarTheme.surface) && Intrinsics.areEqual(this.tab, navigationBarTheme.tab) && Intrinsics.areEqual(this.notificationIndicator, navigationBarTheme.notificationIndicator);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getPaddingTop() {
        return this.paddingTop;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final SurfaceTheme getSurface() {
        return this.surface;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TabTheme getTab() {
        return this.tab;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.paddingLeft) * 31) + Float.hashCode(this.paddingRight)) * 31) + Float.hashCode(this.paddingTop)) * 31) + Float.hashCode(this.paddingBottom)) * 31) + this.gradientStops.hashCode()) * 31) + this.surface.hashCode()) * 31) + this.tab.hashCode()) * 31) + this.notificationIndicator.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigationBarTheme(paddingLeft=" + this.paddingLeft + ", paddingRight=" + this.paddingRight + ", paddingTop=" + this.paddingTop + ", paddingBottom=" + this.paddingBottom + ", gradientStops=" + this.gradientStops + ", surface=" + this.surface + ", tab=" + this.tab + ", notificationIndicator=" + this.notificationIndicator + ")";
    }
}
