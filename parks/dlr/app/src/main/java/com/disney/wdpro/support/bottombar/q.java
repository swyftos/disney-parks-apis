package com.disney.wdpro.support.bottombar;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.l1;
import androidx.core.view.r0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/bottombar/q;", "", "<init>", "()V", "Landroid/view/View;", "flutterView", "Landroid/view/ViewGroup;", "c", "(Landroid/view/View;)Landroid/view/ViewGroup;", "parentContainer", "Landroidx/fragment/app/r;", "activity", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "g", "(Landroid/view/ViewGroup;Landroidx/fragment/app/r;Landroidx/lifecycle/e0;)V", "d", "(Landroid/view/ViewGroup;)V", "f", "(Landroid/view/View;Landroidx/fragment/app/r;Landroidx/lifecycle/e0;)V", "", "currentBottomNavInsetPx", "I", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q {

    @NotNull
    private static final String LOG_PREFIX = "[FlutterInsets]";

    @NotNull
    private static final String TAG = "FlutterWindowInsetsForwarder";
    private int currentBottomNavInsetPx;
    public static final int $stable = 8;

    private final ViewGroup c(View flutterView) {
        ViewParent parent = flutterView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        return viewGroup;
    }

    private final void d(ViewGroup parentContainer) {
        r0.A0(parentContainer, new androidx.core.view.d0() { // from class: com.disney.wdpro.support.bottombar.p
            public final l1 a(View view, l1 l1Var) {
                return q.e(this.a, view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 e(q qVar, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        return m0.INSTANCE.a(l1Var, qVar.currentBottomNavInsetPx);
    }

    private final void g(final ViewGroup parentContainer, androidx.fragment.app.r activity, androidx.lifecycle.e0 lifecycleOwner) {
        d0 d0Var = new d0(activity, lifecycleOwner);
        if (d0Var.c()) {
            d0Var.d(new Function1() { // from class: com.disney.wdpro.support.bottombar.o
                public final Object invoke(Object obj) {
                    return q.h(this.a, parentContainer, ((Integer) obj).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(q qVar, ViewGroup viewGroup, int i) {
        qVar.currentBottomNavInsetPx = i;
        r0.k0(viewGroup);
        return Unit.INSTANCE;
    }

    public final void f(@NotNull View flutterView, @NotNull androidx.fragment.app.r activity, @NotNull androidx.lifecycle.e0 lifecycleOwner) {
        Intrinsics.checkNotNullParameter(flutterView, "flutterView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ViewGroup viewGroupC = c(flutterView);
        if (viewGroupC == null) {
            return;
        }
        g(viewGroupC, activity, lifecycleOwner);
        d(viewGroupC);
    }
}
