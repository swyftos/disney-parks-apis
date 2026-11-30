package com.disney.wdpro.recommender.core.di;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/ViewAnimator;", "", "startValue", "", "endValue", "duration", "", "view", "Landroid/view/View;", "<init>", "(IIJLandroid/view/View;)V", "getStartValue", "()I", "getEndValue", "getDuration", "()J", "getView", "()Landroid/view/View;", "valueAnimator", "Landroid/animation/ValueAnimator;", "value", "getValue", "setValue", "(I)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ViewAnimator {
    public static final int $stable = 8;
    private final long duration;
    private final int endValue;
    private final int startValue;
    private int value;

    @NotNull
    private final ValueAnimator valueAnimator;

    @Nullable
    private final View view;

    public ViewAnimator(int i, int i2, long j, @Nullable View view) {
        this.startValue = i;
        this.endValue = i2;
        this.duration = j;
        this.view = view;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.valueAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.di.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewAnimator._init_$lambda$0(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(ViewAnimator viewAnimator, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        viewAnimator.value = ((Integer) animatedValue).intValue();
        View view = viewAnimator.view;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = viewAnimator.value;
        }
        View view2 = viewAnimator.view;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getEndValue() {
        return this.endValue;
    }

    public final int getStartValue() {
        return this.startValue;
    }

    public final int getValue() {
        return this.value;
    }

    @Nullable
    public final View getView() {
        return this.view;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public /* synthetic */ ViewAnimator(int i, int i2, long j, View view, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, j, (i3 & 8) != 0 ? null : view);
    }
}
