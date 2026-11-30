package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\"\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u00020(*\u00020 ¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J7\u00100\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u00101JG\u00104\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u00105J'\u00108\u001a\u00020\u00042\u0006\u00106\u001a\u00020+2\u0006\u00107\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u00109JO\u0010>\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020\r2\u0006\u0010=\u001a\u00020<2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010AJ'\u0010E\u001a\u00020\u00042\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020+2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010FJ?\u0010M\u001a\u00020\u00042\u0006\u0010C\u001a\u00020B2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020G2\u0006\u0010L\u001a\u00020I2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0004H\u0016¢\u0006\u0004\bO\u0010\u0003J\u000f\u0010P\u001a\u00020\u0004H\u0016¢\u0006\u0004\bP\u0010\u0003R,\u0010Y\u001a\u00060Qj\u0002`R8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bX\u0010\u0003\u001a\u0004\bS\u0010U\"\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010[¨\u0006^"}, d2 = {"Landroidx/compose/ui/graphics/b;", "Landroidx/compose/ui/graphics/c0;", "<init>", "()V", "", "u", "o", "Lh2/g;", "bounds", "Landroidx/compose/ui/graphics/i1;", "paint", "i", "(Lh2/g;Landroidx/compose/ui/graphics/i1;)V", "", "dx", "dy", "d", "(FF)V", "sx", "sy", "l", "degrees", "t", "(F)V", "Landroidx/compose/ui/graphics/e1;", "matrix", "v", "([F)V", "left", "top", "right", "bottom", "Landroidx/compose/ui/graphics/h0;", "clipOp", "c", "(FFFFI)V", "Landroidx/compose/ui/graphics/k1;", "path", "e", "(Landroidx/compose/ui/graphics/k1;I)V", "Landroid/graphics/Region$Op;", "z", "(I)Landroid/graphics/Region$Op;", "Lh2/e;", "p1", "p2", "s", "(JJLandroidx/compose/ui/graphics/i1;)V", "m", "(FFFFLandroidx/compose/ui/graphics/i1;)V", "radiusX", "radiusY", "y", "(FFFFFFLandroidx/compose/ui/graphics/i1;)V", "center", "radius", "x", "(JFLandroidx/compose/ui/graphics/i1;)V", "startAngle", "sweepAngle", "", "useCenter", "h", "(FFFFFFZLandroidx/compose/ui/graphics/i1;)V", "w", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/i1;)V", "Landroidx/compose/ui/graphics/z0;", "image", "topLeftOffset", "n", "(Landroidx/compose/ui/graphics/z0;JLandroidx/compose/ui/graphics/i1;)V", "Lx3/n;", "srcOffset", "Lx3/r;", "srcSize", "dstOffset", "dstSize", "f", "(Landroidx/compose/ui/graphics/z0;JJJJLandroidx/compose/ui/graphics/i1;)V", "q", "j", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "a", "Landroid/graphics/Canvas;", "()Landroid/graphics/Canvas;", "b", "(Landroid/graphics/Canvas;)V", "getInternalCanvas$annotations", "internalCanvas", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "srcRect", "dstRect", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,372:1\n36#2,5:373\n36#2,5:388\n65#3:378\n69#3:381\n65#3:383\n69#3:386\n65#3:393\n69#3:396\n65#3:410\n69#3:413\n65#3:416\n69#3:419\n60#4:379\n70#4:382\n60#4:384\n70#4:387\n60#4:394\n70#4:397\n85#4:400\n90#4:402\n85#4:404\n90#4:406\n60#4:411\n70#4:414\n60#4:417\n70#4:420\n22#5:380\n22#5:385\n22#5:395\n22#5:398\n22#5:412\n22#5:418\n54#6:399\n59#6:401\n54#6:403\n59#6:405\n35#7,3:407\n39#7:415\n*S KotlinDebug\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n*L\n128#1:373,5\n199#1:388,5\n139#1:378\n139#1:381\n172#1:383\n172#1:386\n206#1:393\n207#1:396\n271#1:410\n271#1:413\n293#1:416\n293#1:419\n139#1:379\n139#1:382\n172#1:384\n172#1:387\n206#1:394\n207#1:397\n233#1:400\n234#1:402\n239#1:404\n240#1:406\n271#1:411\n271#1:414\n293#1:417\n293#1:420\n139#1:380\n172#1:385\n206#1:395\n207#1:398\n271#1:412\n293#1:418\n233#1:399\n234#1:401\n239#1:403\n240#1:405\n270#1:407,3\n270#1:415\n*E\n"})
public final class b implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Canvas internalCanvas = c.f5113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Rect srcRect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Rect dstRect;

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Canvas getInternalCanvas() {
        return this.internalCanvas;
    }

    public final void b(@NotNull Canvas canvas) {
        this.internalCanvas = canvas;
    }

    @Override // androidx.compose.ui.graphics.c0
    public void c(float left, float top, float right, float bottom, int clipOp) {
        this.internalCanvas.clipRect(left, top, right, bottom, z(clipOp));
    }

    @Override // androidx.compose.ui.graphics.c0
    public void d(float dx, float dy) {
        this.internalCanvas.translate(dx, dy);
    }

    @Override // androidx.compose.ui.graphics.c0
    public void e(@NotNull k1 path, int clipOp) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof n)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((n) path).getInternalPath(), z(clipOp));
    }

    @Override // androidx.compose.ui.graphics.c0
    public void f(@NotNull z0 image, long srcOffset, long srcSize, long dstOffset, long dstSize, @NotNull i1 paint) {
        if (this.srcRect == null) {
            this.srcRect = new Rect();
            this.dstRect = new Rect();
        }
        Canvas canvas = this.internalCanvas;
        Bitmap bitmapB = j.b(image);
        Rect rect = this.srcRect;
        Intrinsics.checkNotNull(rect);
        rect.left = x3.n.i(srcOffset);
        rect.top = x3.n.j(srcOffset);
        rect.right = x3.n.i(srcOffset) + ((int) (srcSize >> 32));
        rect.bottom = x3.n.j(srcOffset) + ((int) (srcSize & 4294967295L));
        Unit unit = Unit.INSTANCE;
        Rect rect2 = this.dstRect;
        Intrinsics.checkNotNull(rect2);
        rect2.left = x3.n.i(dstOffset);
        rect2.top = x3.n.j(dstOffset);
        rect2.right = x3.n.i(dstOffset) + ((int) (dstSize >> 32));
        rect2.bottom = x3.n.j(dstOffset) + ((int) (dstSize & 4294967295L));
        canvas.drawBitmap(bitmapB, rect, rect2, paint.o());
    }

    @Override // androidx.compose.ui.graphics.c0
    public void h(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, @NotNull i1 paint) {
        this.internalCanvas.drawArc(left, top, right, bottom, startAngle, sweepAngle, useCenter, paint.o());
    }

    @Override // androidx.compose.ui.graphics.c0
    public void i(@NotNull h2.g bounds, @NotNull i1 paint) {
        this.internalCanvas.saveLayer(bounds.getLeft(), bounds.getTop(), bounds.getRight(), bounds.getBottom(), paint.o(), 31);
    }

    @Override // androidx.compose.ui.graphics.c0
    public void j() {
        f0.f5128a.a(this.internalCanvas, false);
    }

    @Override // androidx.compose.ui.graphics.c0
    public void l(float sx, float sy) {
        this.internalCanvas.scale(sx, sy);
    }

    @Override // androidx.compose.ui.graphics.c0
    public void m(float left, float top, float right, float bottom, @NotNull i1 paint) {
        this.internalCanvas.drawRect(left, top, right, bottom, paint.o());
    }

    @Override // androidx.compose.ui.graphics.c0
    public void n(@NotNull z0 image, long topLeftOffset, @NotNull i1 paint) {
        this.internalCanvas.drawBitmap(j.b(image), Float.intBitsToFloat((int) (topLeftOffset >> 32)), Float.intBitsToFloat((int) (topLeftOffset & 4294967295L)), paint.o());
    }

    @Override // androidx.compose.ui.graphics.c0
    public void o() {
        this.internalCanvas.restore();
    }

    @Override // androidx.compose.ui.graphics.c0
    public void q() {
        f0.f5128a.a(this.internalCanvas, true);
    }

    @Override // androidx.compose.ui.graphics.c0
    public void s(long p6, long p7, @NotNull i1 paint) {
        this.internalCanvas.drawLine(Float.intBitsToFloat((int) (p6 >> 32)), Float.intBitsToFloat((int) (p6 & 4294967295L)), Float.intBitsToFloat((int) (p7 >> 32)), Float.intBitsToFloat((int) (p7 & 4294967295L)), paint.o());
    }

    @Override // androidx.compose.ui.graphics.c0
    public void t(float degrees) {
        this.internalCanvas.rotate(degrees);
    }

    @Override // androidx.compose.ui.graphics.c0
    public void u() {
        this.internalCanvas.save();
    }

    @Override // androidx.compose.ui.graphics.c0
    public void v(@NotNull float[] matrix) {
        if (f1.a(matrix)) {
            return;
        }
        Matrix matrix2 = new Matrix();
        k.a(matrix2, matrix);
        this.internalCanvas.concat(matrix2);
    }

    @Override // androidx.compose.ui.graphics.c0
    public void w(@NotNull k1 path, @NotNull i1 paint) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof n)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((n) path).getInternalPath(), paint.o());
    }

    @Override // androidx.compose.ui.graphics.c0
    public void x(long center, float radius, @NotNull i1 paint) {
        this.internalCanvas.drawCircle(Float.intBitsToFloat((int) (center >> 32)), Float.intBitsToFloat((int) (center & 4294967295L)), radius, paint.o());
    }

    @Override // androidx.compose.ui.graphics.c0
    public void y(float left, float top, float right, float bottom, float radiusX, float radiusY, @NotNull i1 paint) {
        this.internalCanvas.drawRoundRect(left, top, right, bottom, radiusX, radiusY, paint.o());
    }

    @NotNull
    public final Region.Op z(int i6) {
        return h0.d(i6, h0.INSTANCE.a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }
}
