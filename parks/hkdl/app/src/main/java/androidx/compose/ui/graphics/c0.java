package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b(\u0010)J'\u0010-\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u000bJ7\u00100\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b0\u00101JG\u00104\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b4\u00105J'\u00108\u001a\u00020\u00022\u0006\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b8\u00109JO\u0010>\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f2\u0006\u0010=\u001a\u00020<2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b@\u0010AJ'\u0010E\u001a\u00020\u00022\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020*2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\bE\u0010FJG\u0010M\u001a\u00020\u00022\u0006\u0010C\u001a\u00020B2\b\b\u0002\u0010H\u001a\u00020G2\b\b\u0002\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020G2\b\b\u0002\u0010L\u001a\u00020I2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0002H&¢\u0006\u0004\bO\u0010\u0004J\u000f\u0010P\u001a\u00020\u0002H&¢\u0006\u0004\bP\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006QÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/c0;", "", "", "u", "()V", "n", "Le2/g;", "bounds", "Landroidx/compose/ui/graphics/i1;", "paint", "t", "(Le2/g;Landroidx/compose/ui/graphics/i1;)V", "", "dx", "dy", "d", "(FF)V", "sx", "sy", "j", "degrees", "s", "(F)V", "Landroidx/compose/ui/graphics/e1;", "matrix", "v", "([F)V", "rect", "Landroidx/compose/ui/graphics/h0;", "clipOp", "w", "(Le2/g;I)V", "left", "top", "right", "bottom", "c", "(FFFFI)V", "Landroidx/compose/ui/graphics/k1;", "path", "e", "(Landroidx/compose/ui/graphics/k1;I)V", "Le2/e;", "p1", "p2", "r", "(JJLandroidx/compose/ui/graphics/i1;)V", "m", "k", "(FFFFLandroidx/compose/ui/graphics/i1;)V", "radiusX", "radiusY", "z", "(FFFFFFLandroidx/compose/ui/graphics/i1;)V", "center", "radius", "y", "(JFLandroidx/compose/ui/graphics/i1;)V", "startAngle", "sweepAngle", "", "useCenter", "h", "(FFFFFFZLandroidx/compose/ui/graphics/i1;)V", "x", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/i1;)V", "Landroidx/compose/ui/graphics/z0;", "image", "topLeftOffset", "l", "(Landroidx/compose/ui/graphics/z0;JLandroidx/compose/ui/graphics/i1;)V", "Lu3/n;", "srcOffset", "Lu3/r;", "srcSize", "dstOffset", "dstSize", "f", "(Landroidx/compose/ui/graphics/z0;JJJJLandroidx/compose/ui/graphics/i1;)V", "p", "i", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Canvas.kt\nandroidx/compose/ui/graphics/Canvas\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,540:1\n30#2:541\n80#3:542\n*S KotlinDebug\n*F\n+ 1 Canvas.kt\nandroidx/compose/ui/graphics/Canvas\n*L\n494#1:541\n494#1:542\n*E\n"})
public interface c0 {
    static /* synthetic */ void g(c0 c0Var, e2.g gVar, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i7 & 2) != 0) {
            i6 = h0.INSTANCE.b();
        }
        c0Var.w(gVar, i6);
    }

    static /* synthetic */ void o(c0 c0Var, k1 k1Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i7 & 2) != 0) {
            i6 = h0.INSTANCE.b();
        }
        c0Var.e(k1Var, i6);
    }

    static /* synthetic */ void q(c0 c0Var, float f6, float f7, float f8, float f9, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i7 & 16) != 0) {
            i6 = h0.INSTANCE.b();
        }
        c0Var.c(f6, f7, f8, f9, i6);
    }

    void c(float left, float top, float right, float bottom, int clipOp);

    void d(float dx, float dy);

    void e(k1 path, int clipOp);

    void f(z0 image, long srcOffset, long srcSize, long dstOffset, long dstSize, i1 paint);

    void h(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, i1 paint);

    void i();

    void j(float sx, float sy);

    void k(float left, float top, float right, float bottom, i1 paint);

    void l(z0 image, long topLeftOffset, i1 paint);

    default void m(e2.g rect, i1 paint) {
        k(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), paint);
    }

    void n();

    void p();

    void r(long p6, long p7, i1 paint);

    void s(float degrees);

    void t(e2.g bounds, i1 paint);

    void u();

    void v(float[] matrix);

    default void w(e2.g rect, int clipOp) {
        c(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), clipOp);
    }

    void x(k1 path, i1 paint);

    void y(long center, float radius, i1 paint);

    void z(float left, float top, float right, float bottom, float radiusX, float radiusY, i1 paint);
}
