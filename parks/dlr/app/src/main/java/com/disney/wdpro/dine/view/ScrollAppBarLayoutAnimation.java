package com.disney.wdpro.dine.view;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/view/ScrollAppBarLayoutAnimation;", "Landroid/view/animation/Animation;", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "totalScrollAmount", "", "targetView", "Landroid/view/View;", "coordinatorLayout", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "<init>", "(Lcom/google/android/material/appbar/AppBarLayout;ILandroid/view/View;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V", "mRemainingAmount", "mLastInterpolatedTime", "", "mBehavior", "Lcom/google/android/material/appbar/AppBarLayout$Behavior;", "applyTransformation", "", "interpolatedTime", "t", "Landroid/view/animation/Transformation;", "willChangeTransformationMatrix", "", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScrollAppBarLayoutAnimation extends Animation {
    private static final int ANIMATION_DURATION_MILLIS = 300;
    private static final float EPSILON = 1.0E-10f;

    @NotNull
    private final AppBarLayout appBarLayout;

    @NotNull
    private final CoordinatorLayout coordinatorLayout;

    @NotNull
    private final AppBarLayout.Behavior mBehavior;
    private float mLastInterpolatedTime;
    private int mRemainingAmount;

    @NotNull
    private final View targetView;
    private final int totalScrollAmount;

    public ScrollAppBarLayoutAnimation(@NotNull AppBarLayout appBarLayout, int i, @NotNull View view, @NotNull CoordinatorLayout coordinatorLayout) {
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        Intrinsics.checkNotNullParameter(view, "targetView");
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        this.appBarLayout = appBarLayout;
        this.totalScrollAmount = i;
        this.targetView = view;
        this.coordinatorLayout = coordinatorLayout;
        this.mRemainingAmount = i;
        setDuration(300L);
        setInterpolator(new DecelerateInterpolator());
        CoordinatorLayout.f layoutParams = appBarLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        AppBarLayout.Behavior behaviorF = layoutParams.f();
        Intrinsics.checkNotNull(behaviorF, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.Behavior");
        this.mBehavior = behaviorF;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float interpolatedTime, @NotNull Transformation t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (this.mRemainingAmount <= 0) {
            return;
        }
        int i = (int) ((interpolatedTime - this.mLastInterpolatedTime) * this.totalScrollAmount);
        if (Math.abs(interpolatedTime - 1.0f) < EPSILON) {
            i = this.mRemainingAmount;
        }
        int i2 = i;
        this.mBehavior.I(this.coordinatorLayout, this.appBarLayout, this.targetView, 0, i2, new int[2], 1);
        this.mRemainingAmount -= i2;
        this.mLastInterpolatedTime = interpolatedTime;
    }

    @Override // android.view.animation.Animation
    public boolean willChangeTransformationMatrix() {
        return false;
    }
}
