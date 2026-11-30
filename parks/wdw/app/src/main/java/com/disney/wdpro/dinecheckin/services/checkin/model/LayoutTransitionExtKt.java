package com.disney.wdpro.dinecheckin.services.checkin.model;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¨\u0006\b"}, d2 = {"addResettingTransitionListener", "", "Landroid/animation/LayoutTransition;", "viewGroup", "Landroid/view/ViewGroup;", "onStart", "Lkotlin/Function0;", "onFinish", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LayoutTransitionExtKt {
    public static final void addResettingTransitionListener(@NotNull LayoutTransition layoutTransition, @NotNull final ViewGroup viewGroup, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(layoutTransition, "<this>");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(function0, "onStart");
        Intrinsics.checkNotNullParameter(function1, "onFinish");
        layoutTransition.addTransitionListener(new LayoutTransition.TransitionListener() { // from class: com.disney.wdpro.dine.mvvm.common.ext.LayoutTransitionExtKt.addResettingTransitionListener.3
            @Override // android.animation.LayoutTransition.TransitionListener
            public void endTransition(LayoutTransition transition, ViewGroup container, View view, int transitionType) {
                function1.invoke();
                ViewGroup viewGroup2 = viewGroup;
                LayoutTransition layoutTransition2 = new LayoutTransition();
                layoutTransition2.enableTransitionType(4);
                viewGroup2.setLayoutTransition(layoutTransition2);
            }

            @Override // android.animation.LayoutTransition.TransitionListener
            public void startTransition(LayoutTransition transition, ViewGroup container, View view, int transitionType) {
                function0.invoke();
            }
        });
    }

    public static /* synthetic */ void addResettingTransitionListener$default(LayoutTransition layoutTransition, ViewGroup viewGroup, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.dine.mvvm.common.ext.d
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function1 = new Function0() { // from class: com.disney.wdpro.dine.mvvm.common.ext.e
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        addResettingTransitionListener(layoutTransition, viewGroup, function0, function1);
    }
}
