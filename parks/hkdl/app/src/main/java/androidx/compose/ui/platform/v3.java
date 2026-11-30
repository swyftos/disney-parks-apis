package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\f\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0015"}, d2 = {"Lw2/j0;", "container", "Lk1/a;", "a", "(Lw2/j0;)Lk1/a;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Lk1/t;", "parent", "Lkotlin/Function0;", "", "content", "Lk1/s;", "c", "(Landroidx/compose/ui/platform/AbstractComposeView;Lk1/t;Lkotlin/jvm/functions/Function2;)Lk1/s;", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "b", "(Landroidx/compose/ui/platform/AndroidComposeView;Lk1/t;Lkotlin/jvm/functions/Function2;)Lk1/s;", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultLayoutParams", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f5971a = new ViewGroup.LayoutParams(-2, -2);

    public static final p008k1.a<w2.j0> a(w2.j0 j0Var) {
        return new w2.m2(j0Var);
    }

    private static final p008k1.s b(AndroidComposeView androidComposeView, p008k1.t tVar, Function2<? super Composer, ? super Integer, Unit> function2) {
        if (w1.b() && androidComposeView.getTag(y1.l.K) == null) {
            androidComposeView.setTag(y1.l.K, Collections.newSetFromMap(new WeakHashMap()));
        }
        Object tag = androidComposeView.getView().getTag(y1.l.L);
        t3 t3Var = tag instanceof t3 ? (t3) tag : null;
        if (t3Var == null) {
            t3Var = new t3(androidComposeView, p008k1.w.a(new w2.m2(androidComposeView.getRoot()), tVar));
            androidComposeView.getView().setTag(y1.l.L, t3Var);
        }
        t3Var.e(function2);
        if (!Intrinsics.areEqual(androidComposeView.getCoroutineContext(), tVar.getEffectCoroutineContext())) {
            androidComposeView.setCoroutineContext(tVar.getEffectCoroutineContext());
        }
        return t3Var;
    }

    public static final p008k1.s c(AbstractComposeView abstractComposeView, p008k1.t tVar, Function2<? super Composer, ? super Integer, Unit> function2) {
        p1.f5852a.b();
        AndroidComposeView androidComposeView = null;
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
        } else {
            abstractComposeView.removeAllViews();
        }
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), tVar.getEffectCoroutineContext());
            abstractComposeView.addView(androidComposeView.getView(), f5971a);
        }
        return b(androidComposeView, tVar, function2);
    }
}
