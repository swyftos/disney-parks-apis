package com.go.disney.disneycruise.chat.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.presentation.views.VirtualGuestQueueLoader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualGuestChatAnimationUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a3\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0011\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader;", "view", "", "duration", "", "status", "Lkotlin/Function0;", "", "nextAction", "setLoaderFadeInAnimation", "(Lcom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader;JLjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "nextFlowAnimation", "setLoaderFadeOutAnimation", "(Lcom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader;JLkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "", "y", "setFadeInTranslateYAnimation", "(Landroid/view/View;JF)V", "setFadeOutTranslateYAnimation", "dcl-onboard-chat_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualGuestChatAnimationUtilsKt {
    public static final void setLoaderFadeInAnimation(final VirtualGuestQueueLoader virtualGuestQueueLoader, long j, final String str, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(virtualGuestQueueLoader, "view");
        Intrinsics.checkNotNullParameter(str, "status");
        Intrinsics.checkNotNullParameter(function0, "nextAction");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(virtualGuestQueueLoader, "alpha", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.chat.utils.VirtualGuestChatAnimationUtilsKt.setLoaderFadeInAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                virtualGuestQueueLoader.showStatus(str);
                function0.invoke();
            }
        });
        objectAnimatorOfFloat.start();
    }

    public static final void setLoaderFadeOutAnimation(final VirtualGuestQueueLoader virtualGuestQueueLoader, long j, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(virtualGuestQueueLoader, "view");
        Intrinsics.checkNotNullParameter(function0, "nextFlowAnimation");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(virtualGuestQueueLoader, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.chat.utils.VirtualGuestChatAnimationUtilsKt.setLoaderFadeOutAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                virtualGuestQueueLoader.hideStatus();
                function0.invoke();
            }
        });
        objectAnimatorOfFloat.start();
    }

    public static /* synthetic */ void setFadeInTranslateYAnimation$default(View view, long j, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 300;
        }
        if ((i & 4) != 0) {
            f = 32.0f;
        }
        setFadeInTranslateYAnimation(view, j, f);
    }

    public static final void setFadeInTranslateYAnimation(View view, long j, float f) {
        if (view != null) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", -f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat2.setDuration(j);
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(j * ((long) 2));
        animatorSet.start();
    }

    public static /* synthetic */ void setFadeOutTranslateYAnimation$default(View view, long j, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 300;
        }
        if ((i & 4) != 0) {
            f = 32.0f;
        }
        setFadeOutTranslateYAnimation(view, j, f);
    }

    public static final void setFadeOutTranslateYAnimation(final View view, long j, float f) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat2.setDuration(j);
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.chat.utils.VirtualGuestChatAnimationUtilsKt.setFadeOutTranslateYAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = view;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        });
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(j * ((long) 2));
        animatorSet.start();
    }
}
