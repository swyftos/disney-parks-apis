package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0002*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u0016*\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "androidDirection", "Landroidx/compose/ui/focus/d;", "d", "(I)Landroidx/compose/ui/focus/d;", "c", "(I)Ljava/lang/Integer;", "Lr2/b;", "e", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/d;", "androidLayoutDirection", "Lx3/t;", "f", "(I)Lx3/t;", "Landroid/view/View;", "view", "Lh2/g;", "a", "(Landroid/view/View;Landroid/view/View;)Lh2/g;", "direction", "Landroid/graphics/Rect;", "rect", "", "b", "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    @NotNull
    public static final h2.g a(@NotNull View view, @NotNull View view2) {
        e.Companion companion = e.INSTANCE;
        view.getLocationInWindow(companion.a());
        int i6 = companion.a()[0];
        int i7 = companion.a()[1];
        view2.getLocationInWindow(companion.a());
        float f6 = i6 - companion.a()[0];
        float f7 = i7 - companion.a()[1];
        return new h2.g(f6, f7, view.getWidth() + f6, view.getHeight() + f7);
    }

    public static final boolean b(@NotNull View view, @Nullable Integer num, @Nullable Rect rect) {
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

    @Nullable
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

    @Nullable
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

    @Nullable
    public static final d e(@NotNull KeyEvent keyEvent) {
        long jA = r2.d.a(keyEvent);
        r2.a.Companion companion = r2.a.INSTANCE;
        if (r2.a.s(jA, companion.l())) {
            return d.i(d.INSTANCE.f());
        }
        if (r2.a.s(jA, companion.k())) {
            return d.i(d.INSTANCE.e());
        }
        if (r2.a.s(jA, companion.q())) {
            return d.i(r2.d.f(keyEvent) ? d.INSTANCE.f() : d.INSTANCE.e());
        }
        if (r2.a.s(jA, companion.e())) {
            return d.i(d.INSTANCE.g());
        }
        if (r2.a.s(jA, companion.d())) {
            return d.i(d.INSTANCE.d());
        }
        if (r2.a.s(jA, companion.f()) || r2.a.s(jA, companion.o())) {
            return d.i(d.INSTANCE.h());
        }
        if (r2.a.s(jA, companion.c()) || r2.a.s(jA, companion.n())) {
            return d.i(d.INSTANCE.a());
        }
        if (r2.a.s(jA, companion.b()) || r2.a.s(jA, companion.g()) || r2.a.s(jA, companion.m())) {
            return d.i(d.INSTANCE.b());
        }
        if (r2.a.s(jA, companion.a()) || r2.a.s(jA, companion.h())) {
            return d.i(d.INSTANCE.c());
        }
        return null;
    }

    @Nullable
    public static final x3.t f(int i6) {
        if (i6 == 0) {
            return x3.t.Ltr;
        }
        if (i6 != 1) {
            return null;
        }
        return x3.t.Rtl;
    }
}
