package com.snap.camerakit.support.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import jk0.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/snap/camerakit/support/widget/b;", "Landroid/animation/AnimatorListenerAdapter;", Utils.Str.EMPTY_STRING, "d", "()Lkotlin/Unit;", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "b", "()Landroid/animation/ValueAnimator;", "Landroid/animation/Animator;", "animation", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "a", "Landroid/animation/ValueAnimator;", "progressAnimator", "camera-kit-support-snap-button_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private ValueAnimator progressAnimator;
    final /* synthetic */ SnapButtonView b;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/snap/camerakit/support/widget/b$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", Utils.Str.EMPTY_STRING, "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationRepeat", "camera-kit-support-snap-button_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ SnapButtonView a;

        a(SnapButtonView snapButtonView) {
            this.a = snapButtonView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.a.progressRepeatCycle++;
            this.a.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.a.progressRepeatCycle = 0;
        }
    }

    b(SnapButtonView snapButtonView) {
        this.b = snapButtonView;
    }

    private final ValueAnimator b() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final SnapButtonView snapButtonView = this.b;
        valueAnimatorOfFloat.setInterpolator(e.c);
        valueAnimatorOfFloat.setDuration(snapButtonView.getProgressDuration());
        valueAnimatorOfFloat.setRepeatCount(snapButtonView.getProgressCycleRepeatCount());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jk0.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.snap.camerakit.support.widget.b.c(snapButtonView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a(snapButtonView));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(SnapButtonView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.progress = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final Unit d() {
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator == null) {
            return null;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        return Unit.INSTANCE;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.b.progressCycleExpandFactor != 1.0f || this.b.getProgress() == 1.0f) {
            return;
        }
        d();
        ValueAnimator valueAnimatorB = b();
        valueAnimatorB.start();
        this.progressAnimator = valueAnimatorB;
        if (this.b.getCenterFill()) {
            this.b.s();
            ValueAnimator valueAnimator = this.b.centerFillExpandAnimator;
            valueAnimator.setDuration(this.b.getCenterFillExpandDuration());
            valueAnimator.start();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.b.progressCycleExpandFactor == 1.0f) {
            d();
            this.b.progress = 0.0f;
        }
        this.b.centerFillExpandFactor = 0.0f;
    }
}
