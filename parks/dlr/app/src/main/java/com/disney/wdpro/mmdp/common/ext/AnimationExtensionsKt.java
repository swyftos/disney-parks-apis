package com.disney.wdpro.mmdp.common.ext;

import android.view.View;
import android.view.ViewPropertyAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0000\u001a&\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0000\u001a0\u0010\t\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0000¨\u0006\n"}, d2 = {"animateVisibleAndFadeInWithEndAction", "", "Landroid/view/View;", "delay", "", "duration", "endAction", "Lkotlin/Function0;", "animateFadeOutAndGoneWithEndAction", "animateFadeOutAndInvisibleWithEndAction", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnimationExtensionsKt {
    public static final void animateFadeOutAndGoneWithEndAction(@NotNull final View view, long j, @Nullable final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().setDuration(j).alpha(AnimationConstant.ALPHA_TRANSPARENT).withEndAction(new Runnable() { // from class: com.disney.wdpro.mmdp.common.ext.h
            @Override // java.lang.Runnable
            public final void run() {
                AnimationExtensionsKt.animateFadeOutAndGoneWithEndAction$lambda$0(view, function0);
            }
        }).start();
    }

    public static /* synthetic */ void animateFadeOutAndGoneWithEndAction$default(View view, long j, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        animateFadeOutAndGoneWithEndAction(view, j, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateFadeOutAndGoneWithEndAction$lambda$0(View view, Function0 function0) {
        ViewExtensionsKt.setAsGone(view);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void animateFadeOutAndInvisibleWithEndAction(@NotNull final View view, long j, long j2, @Nullable final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().setDuration(j2).setStartDelay(j).alpha(AnimationConstant.ALPHA_TRANSPARENT).withEndAction(new Runnable() { // from class: com.disney.wdpro.mmdp.common.ext.g
            @Override // java.lang.Runnable
            public final void run() {
                AnimationExtensionsKt.animateFadeOutAndInvisibleWithEndAction$lambda$0(view, function0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
        if (j != 0) {
            viewPropertyAnimatorWithEndAction.setStartDelay(j);
        }
        viewPropertyAnimatorWithEndAction.start();
    }

    public static /* synthetic */ void animateFadeOutAndInvisibleWithEndAction$default(View view, long j, long j2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            function0 = null;
        }
        animateFadeOutAndInvisibleWithEndAction(view, j3, j2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateFadeOutAndInvisibleWithEndAction$lambda$0(View view, Function0 function0) {
        ViewExtensionsKt.setAsInvisible(view);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void animateVisibleAndFadeInWithEndAction(@NotNull View view, long j, long j2, @Nullable final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setAlpha(AnimationConstant.ALPHA_TRANSPARENT);
        ViewExtensionsKt.setAsVisible(view);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().setDuration(j2).alpha(1.0f);
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAlpha, "alpha(...)");
        if (function0 != null) {
            viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: com.disney.wdpro.mmdp.common.ext.f
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
        if (j != 0) {
            viewPropertyAnimatorAlpha.setStartDelay(j);
        }
        viewPropertyAnimatorAlpha.start();
    }

    public static /* synthetic */ void animateVisibleAndFadeInWithEndAction$default(View view, long j, long j2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            function0 = null;
        }
        animateVisibleAndFadeInWithEndAction(view, j3, j2, function0);
    }
}
