package gl;

import androidx.compose.ui.graphics.i0;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.g, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001cR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001cR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u001f\u0010\u0019¨\u0006\""}, d2 = {"Lgl/g;", C4Constants.LogDomain.DEFAULT, "Landroidx/compose/ui/graphics/i0;", "backgroundColor", C4Constants.LogDomain.DEFAULT, "borderRadius", "shadowOffsetX", "shadowOffsetY", "shadowBlurRadius", "shadowSpread", "shadowColor", "<init>", "(JFFFFFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "F", "()F", "c", "e", "d", "f", "g", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SurfaceTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float borderRadius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float shadowOffsetX;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float shadowOffsetY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final float shadowBlurRadius;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final float shadowSpread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final long shadowColor;

    public /* synthetic */ SurfaceTheme(long j, float f, float f2, float f3, float f4, float f5, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, f, f2, f3, f4, f5, j2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getBorderRadius() {
        return this.borderRadius;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getShadowBlurRadius() {
        return this.shadowBlurRadius;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getShadowColor() {
        return this.shadowColor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getShadowOffsetX() {
        return this.shadowOffsetX;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurfaceTheme)) {
            return false;
        }
        SurfaceTheme surfaceTheme = (SurfaceTheme) other;
        return i0.s(this.backgroundColor, surfaceTheme.backgroundColor) && Float.compare(this.borderRadius, surfaceTheme.borderRadius) == 0 && Float.compare(this.shadowOffsetX, surfaceTheme.shadowOffsetX) == 0 && Float.compare(this.shadowOffsetY, surfaceTheme.shadowOffsetY) == 0 && Float.compare(this.shadowBlurRadius, surfaceTheme.shadowBlurRadius) == 0 && Float.compare(this.shadowSpread, surfaceTheme.shadowSpread) == 0 && i0.s(this.shadowColor, surfaceTheme.shadowColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getShadowOffsetY() {
        return this.shadowOffsetY;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getShadowSpread() {
        return this.shadowSpread;
    }

    public int hashCode() {
        return (((((((((((i0.y(this.backgroundColor) * 31) + Float.hashCode(this.borderRadius)) * 31) + Float.hashCode(this.shadowOffsetX)) * 31) + Float.hashCode(this.shadowOffsetY)) * 31) + Float.hashCode(this.shadowBlurRadius)) * 31) + Float.hashCode(this.shadowSpread)) * 31) + i0.y(this.shadowColor);
    }

    @NotNull
    public String toString() {
        return "SurfaceTheme(backgroundColor=" + i0.z(this.backgroundColor) + ", borderRadius=" + this.borderRadius + ", shadowOffsetX=" + this.shadowOffsetX + ", shadowOffsetY=" + this.shadowOffsetY + ", shadowBlurRadius=" + this.shadowBlurRadius + ", shadowSpread=" + this.shadowSpread + ", shadowColor=" + i0.z(this.shadowColor) + ")";
    }

    private SurfaceTheme(long j, float f, float f2, float f3, float f4, float f5, long j2) {
        this.backgroundColor = j;
        this.borderRadius = f;
        this.shadowOffsetX = f2;
        this.shadowOffsetY = f3;
        this.shadowBlurRadius = f4;
        this.shadowSpread = f5;
        this.shadowColor = j2;
    }
}
