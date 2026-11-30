package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0002*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u0016*\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "androidDirection", "Landroidx/compose/ui/focus/d;", "d", "(I)Landroidx/compose/ui/focus/d;", "c", "(I)Ljava/lang/Integer;", "Lo2/b;", "e", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/d;", "androidLayoutDirection", "Lu3/t;", "f", "(I)Lu3/t;", "Landroid/view/View;", "view", "Le2/g;", "a", "(Landroid/view/View;Landroid/view/View;)Le2/g;", "direction", "Landroid/graphics/Rect;", "rect", "", "b", "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    public static final e2.g a(View view, View view2) {
        e.Companion companion = e.INSTANCE;
        view.getLocationInWindow(companion.a());
        int i6 = companion.a()[0];
        int i7 = companion.a()[1];
        view2.getLocationInWindow(companion.a());
        float f6 = i6 - companion.a()[0];
        float f7 = i7 - companion.a()[1];
        return new e2.g(f6, f7, view.getWidth() + f6, view.getHeight() + f7);
    }

    public static final boolean b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer c(int i6) {
        d.Companion companion = d.INSTANCE;
        if (d.l(i6, companion.h())) {
            return 33;
        }
        if (d.l(i6, companion.a())) {
            return 130;
        }
        if (d.l(i6, companion.d())) {
            return 17;
        }
        if (d.l(i6, companion.g())) {
            return 66;
        }
        if (d.l(i6, companion.e())) {
            return 2;
        }
        return d.l(i6, companion.f()) ? 1 : null;
    }

    public static final d d(int i6) {
        if (i6 == 1) {
            return d.i(d.INSTANCE.f());
        }
        if (i6 == 2) {
            return d.i(d.INSTANCE.e());
        }
        if (i6 == 17) {
            return d.i(d.INSTANCE.d());
        }
        if (i6 == 33) {
            return d.i(d.INSTANCE.h());
        }
        if (i6 == 66) {
            return d.i(d.INSTANCE.g());
        }
        if (i6 != 130) {
            return null;
        }
        return d.i(d.INSTANCE.a());
    }

    public static final d e(KeyEvent keyEvent) {
        long jA = o2.d.a(keyEvent);
        o2.a.Companion companion = o2.a.INSTANCE;
        if (o2.a.q(jA, companion.j())) {
            return d.i(d.INSTANCE.f());
        }
        if (o2.a.q(jA, companion.i())) {
            return d.i(d.INSTANCE.e());
        }
        if (o2.a.q(jA, companion.o())) {
            return d.i(o2.d.f(keyEvent) ? d.INSTANCE.f() : d.INSTANCE.e());
        }
        if (o2.a.q(jA, companion.e())) {
            return d.i(d.INSTANCE.g());
        }
        if (o2.a.q(jA, companion.d())) {
            return d.i(d.INSTANCE.d());
        }
        if (o2.a.q(jA, companion.f()) || o2.a.q(jA, companion.m())) {
            return d.i(d.INSTANCE.h());
        }
        if (o2.a.q(jA, companion.c()) || o2.a.q(jA, companion.l())) {
            return d.i(d.INSTANCE.a());
        }
        if (o2.a.q(jA, companion.b()) || o2.a.q(jA, companion.g()) || o2.a.q(jA, companion.k())) {
            return d.i(d.INSTANCE.b());
        }
        if (o2.a.q(jA, companion.a()) || o2.a.q(jA, companion.h())) {
            return d.i(d.INSTANCE.c());
        }
        return null;
    }

    public static final u3.t f(int i6) {
        if (i6 == 0) {
            return u3.t.Ltr;
        }
        if (i6 != 1) {
            return null;
        }
        return u3.t.Rtl;
    }
}
