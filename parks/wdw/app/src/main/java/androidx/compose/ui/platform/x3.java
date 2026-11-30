package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\f\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0015"}, d2 = {"Lz2/j0;", "container", "Ln1/a;", "a", "(Lz2/j0;)Ln1/a;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Ln1/y;", "parent", "Lkotlin/Function0;", "", "content", "Ln1/x;", "c", "(Landroidx/compose/ui/platform/AbstractComposeView;Ln1/y;Lkotlin/jvm/functions/Function2;)Ln1/x;", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "b", "(Landroidx/compose/ui/platform/AndroidComposeView;Ln1/y;Lkotlin/jvm/functions/Function2;)Ln1/x;", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultLayoutParams", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final ViewGroup.LayoutParams f6080a = new ViewGroup.LayoutParams(-2, -2);

    @NotNull
    public static final p008n1.a<z2.j0> a(@NotNull z2.j0 j0Var) {
        return new z2.m2(j0Var);
    }

    private static final p008n1.x b(AndroidComposeView androidComposeView, p008n1.y yVar, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
        if (w1.b() && androidComposeView.getTag(b2.l.inspection_slot_table_set) == null) {
            androidComposeView.setTag(b2.l.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
        }
        Object tag = androidComposeView.getView().getTag(b2.l.wrapped_composition_tag);
        v3 v3Var = tag instanceof v3 ? (v3) tag : null;
        if (v3Var == null) {
            v3Var = new v3(androidComposeView, p008n1.c0.a(new z2.m2(androidComposeView.getRoot()), yVar));
            androidComposeView.getView().setTag(b2.l.wrapped_composition_tag, v3Var);
        }
        v3Var.f(function2);
        if (!Intrinsics.areEqual(androidComposeView.getCoroutineContext(), yVar.getEffectCoroutineContext())) {
            androidComposeView.setCoroutineContext(yVar.getEffectCoroutineContext());
        }
        return v3Var;
    }

    @NotNull
    public static final p008n1.x c(@NotNull AbstractComposeView abstractComposeView, @NotNull p008n1.y yVar, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2) {
        p1.f5905a.b();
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
            androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), yVar.getEffectCoroutineContext());
            abstractComposeView.addView(androidComposeView.getView(), f6080a);
        }
        return b(androidComposeView, yVar, function2);
    }
}
