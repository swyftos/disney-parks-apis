package q3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.n;
import androidx.compose.ui.graphics.p;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.t1;
import e2.j;
import g2.Stroke;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a;\u0010\u000f\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0018\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroid/graphics/Paint;", "Lg2/g;", "value", "", "f", "(Landroid/graphics/Paint;Lg2/g;)V", "Landroidx/compose/ui/graphics/g1;", "Landroid/graphics/Canvas;", "canvas", "paint", "", "xStart", "yCenter", "", "dir", "d", "(Landroidx/compose/ui/graphics/g1;Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V", "Landroidx/compose/ui/graphics/a0;", "brush", "alpha", "Le2/k;", "size", "Lkotlin/Function0;", "draw", "e", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/a0;FJLkotlin/jvm/functions/Function0;)V", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBulletSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/BulletSpan_androidKt\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,206:1\n62#2:207\n62#2:222\n57#2:223\n62#2:224\n36#3,5:208\n36#3,5:214\n1#4:213\n48#5:219\n60#6:220\n22#7:221\n*S KotlinDebug\n*F\n+ 1 BulletSpan.android.kt\nandroidx/compose/ui/text/platform/style/BulletSpan_androidKt\n*L\n135#1:207\n163#1:222\n164#1:223\n165#1:224\n136#1:208,5\n144#1:214,5\n148#1:219\n148#1:220\n148#1:221\n*E\n"})
public final class a {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void d(g1 g1Var, Canvas canvas, Paint paint, float f6, float f7, int i6) throws NoWhenBranchMatchedException {
        if (g1Var instanceof g1.a) {
            canvas.save();
            g1.a aVar = (g1.a) g1Var;
            e2.g rect = aVar.getRect();
            canvas.translate(f6, f7 - ((rect.getBottom() - rect.getTop()) / 2.0f));
            k1 path = aVar.getPath();
            if (!(path instanceof n)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            canvas.drawPath(((n) path).getInternalPath(), paint);
            canvas.restore();
            return;
        }
        if (!(g1Var instanceof g1.c)) {
            if (!(g1Var instanceof g1.b)) {
                throw new NoWhenBranchMatchedException();
            }
            g1.b bVar = (g1.b) g1Var;
            e2.g gVarB = bVar.b();
            float bottom = f7 - ((gVarB.getBottom() - gVarB.getTop()) / 2.0f);
            e2.g gVarB2 = bVar.b();
            float right = f6 + (i6 * (gVarB2.getRight() - gVarB2.getLeft()));
            e2.g gVarB3 = bVar.b();
            canvas.drawRect(f6, bottom, right, f7 + ((gVarB3.getBottom() - gVarB3.getTop()) / 2.0f), paint);
            return;
        }
        g1.c cVar = (g1.c) g1Var;
        if (j.h(cVar.getRoundRect())) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.getRoundRect().getTopLeftCornerRadius() >> 32));
            canvas.drawRoundRect(f6, f7 - (cVar.getRoundRect().d() / 2.0f), (i6 * cVar.getRoundRect().j()) + f6, (cVar.getRoundRect().d() / 2.0f) + f7, fIntBitsToFloat, fIntBitsToFloat, paint);
            return;
        }
        k1 k1VarA = s.a();
        k1.t(k1VarA, cVar.getRoundRect(), null, 2, null);
        canvas.save();
        canvas.translate(f6, f7 - (cVar.getRoundRect().d() / 2.0f));
        if (!(k1VarA instanceof n)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((n) k1VarA).getInternalPath(), paint);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void e(Paint paint, a0 a0Var, float f6, long j6, Function0<Unit> function0) throws NoWhenBranchMatchedException {
        Integer numValueOf = null;
        if (a0Var == null) {
            if (!Float.isNaN(f6)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f6 * 255.0f));
            }
            function0.invoke();
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
                return;
            }
            return;
        }
        if (a0Var instanceof SolidColor) {
            int color = paint.getColor();
            if (!Float.isNaN(f6)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f6 * 255.0f));
            }
            paint.setColor(k0.k(((SolidColor) a0Var).getValue()));
            function0.invoke();
            paint.setColor(color);
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
                return;
            }
            return;
        }
        if (!(a0Var instanceof t1)) {
            throw new NoWhenBranchMatchedException();
        }
        Shader shader = paint.getShader();
        if (!Float.isNaN(f6)) {
            numValueOf = Integer.valueOf(paint.getAlpha());
            paint.setAlpha((int) Math.rint(f6 * 255.0f));
        }
        paint.setShader(((t1) a0Var).b(j6));
        function0.invoke();
        paint.setShader(shader);
        if (numValueOf != null) {
            paint.setAlpha(numValueOf.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void f(Paint paint, g2.g gVar) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(gVar, g2.j.f15662a)) {
            paint.setStyle(Paint.Style.FILL);
            return;
        }
        if (!(gVar instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        paint.setStyle(Paint.Style.STROKE);
        Stroke stroke = (Stroke) gVar;
        paint.setStrokeWidth(stroke.getWidth());
        paint.setStrokeMiter(stroke.getMiter());
        paint.setStrokeCap(e.a(stroke.getCap()));
        paint.setStrokeJoin(e.b(stroke.getJoin()));
        l1 pathEffect = stroke.getPathEffect();
        paint.setPathEffect(pathEffect != null ? p.b(pathEffect) : null);
    }
}
