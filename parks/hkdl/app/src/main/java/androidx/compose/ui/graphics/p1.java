package androidx.compose.ui.graphics;

import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Le2/g;", "Landroid/graphics/Rect;", "a", "(Le2/g;)Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "c", "(Le2/g;)Landroid/graphics/RectF;", "e", "(Landroid/graphics/Rect;)Le2/g;", "f", "(Landroid/graphics/RectF;)Le2/g;", "Lu3/p;", "b", "(Lu3/p;)Landroid/graphics/Rect;", "d", "(Landroid/graphics/Rect;)Lu3/p;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p1 {
    @Deprecated(message = "Converting Rect to android.graphics.Rect is lossy, and requires rounding. The behavior of toAndroidRect() truncates to an integral Rect, but you should choose the method of rounding most suitable for your use case.", replaceWith = @ReplaceWith(expression = "android.graphics.Rect(left.toInt(), top.toInt(), right.toInt(), bottom.toInt())", imports = {}))
    public static final Rect a(e2.g gVar) {
        return new Rect((int) gVar.getLeft(), (int) gVar.getTop(), (int) gVar.getRight(), (int) gVar.getBottom());
    }

    public static final Rect b(u3.p pVar) {
        return new Rect(pVar.getLeft(), pVar.getTop(), pVar.getRight(), pVar.getBottom());
    }

    public static final RectF c(e2.g gVar) {
        return new RectF(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom());
    }

    public static final u3.p d(Rect rect) {
        return new u3.p(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final e2.g e(Rect rect) {
        return new e2.g(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final e2.g f(RectF rectF) {
        return new e2.g(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
