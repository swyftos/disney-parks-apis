package com.disney.wdpro.opp.dine.animations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import be.j;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJG\u0010\u0014\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R.\u0010\u001b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00110\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/animations/LottieAnimationQueueView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbe/j;", "composition", "", "startAnimationLoop", "(Lbe/j;)V", "transitionComposition", "loopingComposition", "", "shouldTransitionImmediately", "Lkotlin/Function0;", "onTransitionStart", "onTransitionEnd", "scheduleTransition", "(Lbe/j;Lbe/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "Ljava/util/ArrayDeque;", "Lkotlin/Pair;", "animationQueue", "Ljava/util/ArrayDeque;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LottieAnimationQueueView extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final ArrayDeque<Pair<j, Function0<Unit>>> animationQueue;

    @NotNull
    private final LottieAnimationView lottieAnimationView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieAnimationQueueView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.animationQueue = new ArrayDeque<>();
        LottieAnimationView lottieAnimationViewFindViewById = LayoutInflater.from(context).inflate(R.layout.opp_dine_lottie_animation_queue_view, (ViewGroup) this, true).findViewById(R.id.opp_dine_order_status_lottie_view);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.lottieAnimationView = lottieAnimationViewFindViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void scheduleTransition$default(LottieAnimationQueueView lottieAnimationQueueView, j jVar, j jVar2, boolean z, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.opp.dine.animations.a
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function2 = function0;
        if ((i & 16) != 0) {
            function1 = new Function0() { // from class: com.disney.wdpro.opp.dine.animations.b
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        lottieAnimationQueueView.scheduleTransition(jVar, jVar2, z2, function2, function1);
    }

    public final void scheduleTransition(@NotNull j transitionComposition, @NotNull j loopingComposition, boolean shouldTransitionImmediately, @NotNull Function0<Unit> onTransitionStart, @NotNull Function0<Unit> onTransitionEnd) {
        Intrinsics.checkNotNullParameter(transitionComposition, "transitionComposition");
        Intrinsics.checkNotNullParameter(loopingComposition, "loopingComposition");
        Intrinsics.checkNotNullParameter(onTransitionStart, "onTransitionStart");
        Intrinsics.checkNotNullParameter(onTransitionEnd, "onTransitionEnd");
        if (!shouldTransitionImmediately) {
            ArrayDeque<Pair<j, Function0<Unit>>> arrayDeque = this.animationQueue;
            arrayDeque.add(TuplesKt.to(transitionComposition, onTransitionStart));
            arrayDeque.add(TuplesKt.to(loopingComposition, onTransitionEnd));
        } else {
            LottieAnimationView lottieAnimationView = this.lottieAnimationView;
            lottieAnimationView.setComposition(transitionComposition);
            lottieAnimationView.u();
            onTransitionStart.invoke();
            this.animationQueue.add(TuplesKt.to(loopingComposition, onTransitionEnd));
        }
    }

    public final void startAnimationLoop(@NotNull j composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        final LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setComposition(composition);
        lottieAnimationView.i(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.animations.LottieAnimationQueueView$startAnimationLoop$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationRepeat(animation);
                if (this.this$0.animationQueue.isEmpty()) {
                    return;
                }
                Pair pair = (Pair) this.this$0.animationQueue.pop();
                j jVar = (j) pair.component1();
                Function0 function0 = (Function0) pair.component2();
                if (jVar != null) {
                    lottieAnimationView.setComposition(jVar);
                }
                function0.invoke();
                lottieAnimationView.u();
            }
        });
        lottieAnimationView.u();
    }
}
