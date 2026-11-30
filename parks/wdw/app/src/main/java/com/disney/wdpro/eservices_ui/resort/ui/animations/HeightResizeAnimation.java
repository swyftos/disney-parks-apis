package com.disney.wdpro.eservices_ui.resort.ui.animations;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/animations/HeightResizeAnimation;", "Landroid/view/animation/Animation;", "<init>", "()V", "targetHeight", "", "startHeight", "durationMillis", "view", "Landroid/view/View;", "willChangeBounds", "", "applyTransformation", "", "interpolatedTime", "", "t", "Landroid/view/animation/Transformation;", "Builder", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HeightResizeAnimation extends Animation {
    private static final int DEFAULT_INT_VALUE = -1;

    @Nullable
    private View view;
    private int targetHeight = -1;
    private int startHeight = -1;
    private int durationMillis = -1;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/animations/HeightResizeAnimation$Builder;", "", "<init>", "()V", "heightResizeAnimation", "Lcom/disney/wdpro/eservices_ui/resort/ui/animations/HeightResizeAnimation;", "setView", "view", "Landroid/view/View;", "setStartHeight", "startHeight", "", "setTargetHeight", "targetHeight", "setDurationMillis", "durationMillis", "build", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private HeightResizeAnimation heightResizeAnimation = new HeightResizeAnimation();

        @NotNull
        public final HeightResizeAnimation build() {
            s.p(this.heightResizeAnimation.view != null, "The view must be non-null", new Object[0]);
            s.p(this.heightResizeAnimation.startHeight >= 0, "The start height must be positive", new Object[0]);
            s.p(this.heightResizeAnimation.targetHeight >= 0, "The target height must be positive", new Object[0]);
            s.p(this.heightResizeAnimation.durationMillis > 0, "The duration must we a positive non-zero value", new Object[0]);
            HeightResizeAnimation heightResizeAnimation = this.heightResizeAnimation;
            heightResizeAnimation.durationMillis = heightResizeAnimation.durationMillis;
            return this.heightResizeAnimation;
        }

        @NotNull
        public final Builder setDurationMillis(int durationMillis) {
            this.heightResizeAnimation.durationMillis = durationMillis;
            return this;
        }

        @NotNull
        public final Builder setStartHeight(int startHeight) {
            this.heightResizeAnimation.startHeight = startHeight;
            return this;
        }

        @NotNull
        public final Builder setTargetHeight(int targetHeight) {
            this.heightResizeAnimation.targetHeight = targetHeight;
            return this;
        }

        @NotNull
        public final Builder setView(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.heightResizeAnimation.view = view;
            return this;
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float interpolatedTime, @NotNull Transformation t) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(t, "t");
        View view = this.view;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            int i = this.startHeight;
            layoutParams.height = (int) (i + ((this.targetHeight - i) * interpolatedTime));
        }
        View view2 = this.view;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
