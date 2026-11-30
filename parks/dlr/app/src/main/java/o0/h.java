package o0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0017\u001a\u00020\u00022\b\b\u0003\u0010\u0013\u001a\u00020\t2\b\b\u0003\u0010\u0014\u001a\u00020\t2\b\b\u0003\u0010\u0015\u001a\u00020\t2\b\b\u0003\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018\"\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lo0/b;", "corner", "Lo0/g;", "c", "(Lo0/b;)Lo0/g;", "Lx3/h;", "size", "d", "(F)Lo0/g;", "", "percent", "a", "(I)Lo0/g;", "topStart", "topEnd", "bottomEnd", "bottomStart", "e", "(FFFF)Lo0/g;", "topStartPercent", "topEndPercent", "bottomEndPercent", "bottomStartPercent", "b", "(IIII)Lo0/g;", "Lo0/g;", "g", "()Lo0/g;", "CircleShape", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundedCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShapeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,201:1\n113#2:202\n113#2:203\n113#2:204\n113#2:205\n*S KotlinDebug\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShapeKt\n*L\n151#1:202\n152#1:203\n153#1:204\n154#1:205\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final RoundedCornerShape f20144a = a(50);

    @NotNull
    public static final RoundedCornerShape a(int i6) {
        return c(c.a(i6));
    }

    @NotNull
    public static final RoundedCornerShape b(int i6, int i7, int i8, int i9) {
        return new RoundedCornerShape(c.a(i6), c.a(i7), c.a(i8), c.a(i9));
    }

    @NotNull
    public static final RoundedCornerShape c(@NotNull b bVar) {
        return new RoundedCornerShape(bVar, bVar, bVar, bVar);
    }

    @NotNull
    public static final RoundedCornerShape d(float f6) {
        return c(c.b(f6));
    }

    @NotNull
    public static final RoundedCornerShape e(float f6, float f7, float f8, float f9) {
        return new RoundedCornerShape(c.b(f6), c.b(f7), c.b(f8), c.b(f9));
    }

    public static /* synthetic */ RoundedCornerShape f(float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.h(0);
        }
        if ((i6 & 4) != 0) {
            f8 = x3.h.h(0);
        }
        if ((i6 & 8) != 0) {
            f9 = x3.h.h(0);
        }
        return e(f6, f7, f8, f9);
    }

    @NotNull
    public static final RoundedCornerShape g() {
        return f20144a;
    }
}
