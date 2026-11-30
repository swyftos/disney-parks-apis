package gc0;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Lgc0/a;", "", "", "minX", "maxX", "minY", "maxY", "<init>", "(DDDD)V", "x", "y", "", "a", "(DD)Z", "Lgc0/b;", "point", "c", "(Lgc0/b;)Z", "d", "(DDDD)Z", "bounds", "e", "(Lgc0/a;)Z", "b", "D", "midX", "f", "midY", "library_release"}, k = 1, mv = {2, 3, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @JvmField
    public final double minX;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    public final double maxX;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @JvmField
    public final double minY;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @JvmField
    public final double maxY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final double midX;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @JvmField
    public final double midY;

    public a(double d, double d2, double d3, double d4) {
        this.minX = d;
        this.maxX = d2;
        this.minY = d3;
        this.maxY = d4;
        double d5 = d + d2;
        double d6 = 2;
        this.midX = d5 / d6;
        this.midY = (d3 + d4) / d6;
    }

    public final boolean a(double x, double y) {
        return this.minX <= x && x <= this.maxX && this.minY <= y && y <= this.maxY;
    }

    public final boolean b(@NotNull a bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return bounds.minX >= this.minX && bounds.maxX <= this.maxX && bounds.minY >= this.minY && bounds.maxY <= this.maxY;
    }

    public final boolean c(@NotNull Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        return a(point.x, point.y);
    }

    public final boolean d(double minX, double maxX, double minY, double maxY) {
        return minX < this.maxX && this.minX < maxX && minY < this.maxY && this.minY < maxY;
    }

    public final boolean e(@NotNull a bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return d(bounds.minX, bounds.maxX, bounds.minY, bounds.maxY);
    }
}
