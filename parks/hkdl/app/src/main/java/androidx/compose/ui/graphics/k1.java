package androidx.compose.ui.graphics;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 82\u00020\u0001:\u0002\n8J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0007J/\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J/\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0012J/\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010 \u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u001dJ!\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010$\u001a\u00020#H&¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00002\b\b\u0002\u0010-\u001a\u00020,H&¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0005H&¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u00101J\u0017\u00104\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,H&¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020!H&¢\u0006\u0004\b:\u0010;J'\u0010A\u001a\u00020@2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>H&¢\u0006\u0004\bA\u0010BJ\u0018\u0010C\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\bC\u0010DR\u001c\u0010J\u001a\u00020E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020@8&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010Lø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006MÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/k1;", "", "", "x", "y", "", "l", "(FF)V", "dx", "dy", "b", "n", "w", "x1", "y1", "x2", "y2", "o", "(FFFF)V", "q", "dx1", "dy1", "dx2", "dy2", "d", "h", "x3", "y3", "u", "(FFFFFF)V", "dx3", "dy3", "c", "Le2/g;", "rect", "Landroidx/compose/ui/graphics/k1$b;", "direction", "e", "(Le2/g;Landroidx/compose/ui/graphics/k1$b;)V", "Le2/i;", "roundRect", "s", "(Le2/i;Landroidx/compose/ui/graphics/k1$b;)V", "path", "Le2/e;", "offset", "m", "(Landroidx/compose/ui/graphics/k1;J)V", "close", "()V", "reset", "f", "g", "(J)V", "Landroidx/compose/ui/graphics/e1;", "matrix", "a", "([F)V", "getBounds", "()Le2/g;", "path1", "path2", "Landroidx/compose/ui/graphics/o1;", "operation", "", "v", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/k1;I)Z", "i", "(Landroidx/compose/ui/graphics/k1;)Landroidx/compose/ui/graphics/k1;", "Landroidx/compose/ui/graphics/m1;", "j", "()I", "p", "(I)V", "fillType", "isEmpty", "()Z", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nandroidx/compose/ui/graphics/Path\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"})
public interface k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f5119a;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.k1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/k1$a;", "", "<init>", "()V", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f5119a = new Companion();

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/k1$b;", "", "<init>", "(Ljava/lang/String;I)V", "CounterClockwise", "Clockwise", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum b {
        CounterClockwise,
        Clockwise;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    static /* synthetic */ void k(k1 k1Var, k1 k1Var2, long j6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i6 & 2) != 0) {
            j6 = e2.e.INSTANCE.c();
        }
        k1Var.m(k1Var2, j6);
    }

    static /* synthetic */ void r(k1 k1Var, e2.g gVar, b bVar, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i6 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        k1Var.e(gVar, bVar);
    }

    static /* synthetic */ void t(k1 k1Var, e2.i iVar, b bVar, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i6 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        k1Var.s(iVar, bVar);
    }

    default void a(float[] matrix) {
    }

    void b(float dx, float dy);

    void c(float dx1, float dy1, float dx2, float dy2, float dx3, float dy3);

    void close();

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use relativeQuadraticTo() for consistency with relativeCubicTo()", replaceWith = @ReplaceWith(expression = "relativeQuadraticTo(dx1, dy1, dx2, dy2)", imports = {}))
    void d(float dx1, float dy1, float dx2, float dy2);

    void e(e2.g rect, b direction);

    default void f() {
        reset();
    }

    void g(long offset);

    e2.g getBounds();

    default void h(float dx1, float dy1, float dx2, float dy2) {
        d(dx1, dy1, dx2, dy2);
    }

    default k1 i(k1 path) {
        k1 k1VarA = s.a();
        k1VarA.v(this, path, o1.INSTANCE.b());
        return k1VarA;
    }

    boolean isEmpty();

    int j();

    void l(float x6, float y6);

    void m(k1 path, long offset);

    void n(float x6, float y6);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use quadraticTo() for consistency with cubicTo()", replaceWith = @ReplaceWith(expression = "quadraticTo(x1, y1, x2, y2)", imports = {}))
    void o(float x6, float y6, float x7, float y7);

    void p(int i6);

    default void q(float x6, float y6, float x7, float y7) {
        o(x6, y6, x7, y7);
    }

    void reset();

    void s(e2.i roundRect, b direction);

    void u(float x6, float y6, float x7, float y7, float x8, float y8);

    boolean v(k1 path1, k1 path2, int operation);

    void w(float dx, float dy);
}
