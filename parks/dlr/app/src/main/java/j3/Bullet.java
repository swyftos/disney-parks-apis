package j3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: j3.k, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001bBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b#\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\b'\u0010-¨\u0006."}, d2 = {"Lj3/k;", "Lj3/e$a;", "Landroidx/compose/ui/graphics/x1;", "shape", "Lx3/v;", "width", "height", "padding", "Landroidx/compose/ui/graphics/a0;", "brush", "", "alpha", "Lj2/g;", "drawStyle", "<init>", "(Landroidx/compose/ui/graphics/x1;JJJLandroidx/compose/ui/graphics/a0;FLj2/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/graphics/x1;", "h", "()Landroidx/compose/ui/graphics/x1;", "b", "J", "i", "()J", "c", "f", "d", "g", "e", "Landroidx/compose/ui/graphics/a0;", "()Landroidx/compose/ui/graphics/a0;", "F", "()F", "Lj2/g;", "()Lj2/g;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Bullet implements e.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f16996i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f16997j = x3.w.f(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f16998k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f16999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private static final Bullet f17000m;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final androidx.compose.ui.graphics.x1 shape;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long size;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long height;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final long padding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final androidx.compose.ui.graphics.a0 brush;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final float alpha;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final j2.g drawStyle;

    /* JADX INFO: renamed from: j3.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lj3/k$a;", "", "<init>", "()V", "Lx3/v;", "DefaultIndentation", "J", "b", "()J", "Lj3/k;", "Default", "Lj3/k;", "a", "()Lj3/k;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bullet a() {
            return Bullet.f17000m;
        }

        public final long b() {
            return Bullet.f16997j;
        }

        private Companion() {
        }
    }

    static {
        long jD = x3.w.d(0.25d);
        f16998k = jD;
        long jD2 = x3.w.d(0.25d);
        f16999l = jD2;
        f17000m = new Bullet(m.f17024a, jD, jD, jD2, null, 0.0f, null, 112, null);
    }

    public /* synthetic */ Bullet(androidx.compose.ui.graphics.x1 x1Var, long j6, long j7, long j8, androidx.compose.ui.graphics.a0 a0Var, float f6, j2.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(x1Var, j6, j7, j8, a0Var, f6, gVar);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final androidx.compose.ui.graphics.a0 getBrush() {
        return this.brush;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final j2.g getDrawStyle() {
        return this.drawStyle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof Bullet)) {
            Bullet bullet = (Bullet) other;
            return Intrinsics.areEqual(this.shape, bullet.shape) && x3.v.e(this.size, bullet.size) && x3.v.e(this.height, bullet.height) && x3.v.e(this.padding, bullet.padding) && Intrinsics.areEqual(this.brush, bullet.brush) && this.alpha == bullet.alpha && Intrinsics.areEqual(this.drawStyle, bullet.drawStyle);
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getPadding() {
        return this.padding;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final androidx.compose.ui.graphics.x1 getShape() {
        return this.shape;
    }

    public int hashCode() {
        int iHashCode = ((((((this.shape.hashCode() * 31) + x3.v.i(this.size)) * 31) + x3.v.i(this.height)) * 31) + x3.v.i(this.padding)) * 31;
        androidx.compose.ui.graphics.a0 a0Var = this.brush;
        return ((((iHashCode + (a0Var != null ? a0Var.hashCode() : 0)) * 31) + Float.hashCode(this.alpha)) * 31) + this.drawStyle.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @NotNull
    public String toString() {
        return "Bullet(shape=" + this.shape + ", size=(" + ((Object) x3.v.k(this.size)) + ", " + ((Object) x3.v.k(this.height)) + "), padding=" + ((Object) x3.v.k(this.padding)) + ", brush=" + this.brush + ", alpha=" + this.alpha + ", drawStyle=" + this.drawStyle + ')';
    }

    private Bullet(androidx.compose.ui.graphics.x1 x1Var, long j6, long j7, long j8, androidx.compose.ui.graphics.a0 a0Var, float f6, j2.g gVar) {
        this.shape = x1Var;
        this.size = j6;
        this.height = j7;
        this.padding = j8;
        this.brush = a0Var;
        this.alpha = f6;
        this.drawStyle = gVar;
    }

    public /* synthetic */ Bullet(androidx.compose.ui.graphics.x1 x1Var, long j6, long j7, long j8, androidx.compose.ui.graphics.a0 a0Var, float f6, j2.g gVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(x1Var, j6, j7, j8, (i6 & 16) != 0 ? null : a0Var, (i6 & 32) != 0 ? Float.NaN : f6, (i6 & 64) != 0 ? j2.j.f16865a : gVar, null);
    }
}
