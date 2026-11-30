package androidx.compose.ui.graphics;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 <2\u00020\u0001:\u0002\n<J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\u0003\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0007J/\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\u0011J/\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0011J?\u0010\u001b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H&¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u001cJ!\u0010$\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010#\u001a\u00020\"H&¢\u0006\u0004\b(\u0010)J'\u0010-\u001a\u00020\u00052\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0002H&¢\u0006\u0004\b-\u0010.J!\u00102\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00002\b\b\u0002\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H&¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0005H&¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u00105J\u0017\u00108\u001a\u00020\u00052\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020 H&¢\u0006\u0004\b>\u0010?J'\u0010E\u001a\u00020D2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00002\u0006\u0010C\u001a\u00020BH&¢\u0006\u0004\bE\u0010FJ\u0018\u0010G\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\bG\u0010HR\u001c\u0010N\u001a\u00020I8&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020D8&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010Pø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006QÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/k1;", "", "", "x", "y", "", "m", "(FF)V", "dx", "dy", "b", "o", "x1", "y1", "x2", "y2", "p", "(FFFF)V", "s", "dx1", "dy1", "dx2", "dy2", "d", "h", "x3", "y3", "v", "(FFFFFF)V", "dx3", "dy3", "c", "Lh2/g;", "rect", "Landroidx/compose/ui/graphics/k1$b;", "direction", "u", "(Lh2/g;Landroidx/compose/ui/graphics/k1$b;)V", "Lh2/i;", "roundRect", "j", "(Lh2/i;Landroidx/compose/ui/graphics/k1$b;)V", "oval", "startAngleDegrees", "sweepAngleDegrees", "t", "(Lh2/g;FF)V", "path", "Lh2/e;", "offset", "n", "(Landroidx/compose/ui/graphics/k1;J)V", "close", "()V", "reset", "f", "g", "(J)V", "Landroidx/compose/ui/graphics/e1;", "matrix", "a", "([F)V", "getBounds", "()Lh2/g;", "path1", "path2", "Landroidx/compose/ui/graphics/o1;", "operation", "", "w", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/k1;I)Z", "i", "(Landroidx/compose/ui/graphics/k1;)Landroidx/compose/ui/graphics/k1;", "Landroidx/compose/ui/graphics/m1;", "k", "()I", "q", "(I)V", "fillType", "isEmpty", "()Z", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nandroidx/compose/ui/graphics/Path\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"})
public interface k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f5174a;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.k1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/k1$a;", "", "<init>", "()V", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f5174a = new Companion();

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/k1$b;", "", "<init>", "(Ljava/lang/String;I)V", "CounterClockwise", "Clockwise", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum b {
        CounterClockwise,
        Clockwise;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    static /* synthetic */ void e(k1 k1Var, h2.g gVar, b bVar, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i6 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        k1Var.u(gVar, bVar);
    }

    static /* synthetic */ void l(k1 k1Var, k1 k1Var2, long j6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i6 & 2) != 0) {
            j6 = h2.e.INSTANCE.c();
        }
        k1Var.n(k1Var2, j6);
    }

    static /* synthetic */ void r(k1 k1Var, h2.i iVar, b bVar, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i6 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        k1Var.j(iVar, bVar);
    }

    default void a(@NotNull float[] matrix) {
    }

    void b(float dx, float dy);

    void c(float dx1, float dy1, float dx2, float dy2, float dx3, float dy3);

    void close();

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use relativeQuadraticTo() for consistency with relativeCubicTo()", replaceWith = @ReplaceWith(expression = "relativeQuadraticTo(dx1, dy1, dx2, dy2)", imports = {}))
    void d(float dx1, float dy1, float dx2, float dy2);

    default void f() {
        reset();
    }

    void g(long offset);

    @NotNull
    h2.g getBounds();

    default void h(float dx1, float dy1, float dx2, float dy2) {
        d(dx1, dy1, dx2, dy2);
    }

    @NotNull
    default k1 i(@NotNull k1 path) {
        k1 k1VarA = s.a();
        k1VarA.w(this, path, o1.INSTANCE.b());
        return k1VarA;
    }

    boolean isEmpty();

    void j(@NotNull h2.i roundRect, @NotNull b direction);

    int k();

    void m(float x5, float y5);

    void n(@NotNull k1 path, long offset);

    void o(float x5, float y5);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use quadraticTo() for consistency with cubicTo()", replaceWith = @ReplaceWith(expression = "quadraticTo(x1, y1, x2, y2)", imports = {}))
    void p(float x5, float y5, float x6, float y6);

    void q(int i6);

    void reset();

    default void s(float x5, float y5, float x6, float y6) {
        p(x5, y5, x6, y6);
    }

    void t(@NotNull h2.g oval, float startAngleDegrees, float sweepAngleDegrees);

    void u(@NotNull h2.g rect, @NotNull b direction);

    void v(float x5, float y5, float x6, float y6, float x7, float y7);

    boolean w(@NotNull k1 path1, @NotNull k1 path2, int operation);

    void x(float dx, float dy);
}
