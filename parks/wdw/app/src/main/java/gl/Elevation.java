package gl;

import androidx.compose.ui.graphics.i0;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.c, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, d2 = {"Lgl/c;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "x", "y", "blur", "spread", "Landroidx/compose/ui/graphics/i0;", "color", "<init>", "(FFFFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "F", "d", "()F", "b", "e", "c", "J", "()J", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Elevation {
    public static final int f = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float x;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float y;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float blur;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float spread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long color;

    public /* synthetic */ Elevation(float f2, float f3, float f4, float f5, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(f2, f3, f4, f5, j);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getBlur() {
        return this.blur;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getSpread() {
        return this.spread;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Elevation)) {
            return false;
        }
        Elevation elevation = (Elevation) other;
        return Float.compare(this.x, elevation.x) == 0 && Float.compare(this.y, elevation.y) == 0 && Float.compare(this.blur, elevation.blur) == 0 && Float.compare(this.spread, elevation.spread) == 0 && i0.s(this.color, elevation.color);
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.blur)) * 31) + Float.hashCode(this.spread)) * 31) + i0.y(this.color);
    }

    @NotNull
    public String toString() {
        return "Elevation(x=" + this.x + ", y=" + this.y + ", blur=" + this.blur + ", spread=" + this.spread + ", color=" + i0.z(this.color) + ")";
    }

    private Elevation(float f2, float f3, float f4, float f5, long j) {
        this.x = f2;
        this.y = f3;
        this.blur = f4;
        this.spread = f5;
        this.color = j;
    }
}
