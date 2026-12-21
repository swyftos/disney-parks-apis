package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselProgressView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00014B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\bJ\u000e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\bJ\b\u0010 \u001a\u00020\u001aH\u0002J\u001c\u0010!\u001a\u00020\u001a2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%H\u0002J\u0006\u0010\"\u001a\u00020\u001aJ\u0010\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020\u001aJ\u0006\u0010*\u001a\u00020\u001aJ\u0006\u0010+\u001a\u00020\u001aJ\u0006\u0010,\u001a\u00020\u001aJ\u0006\u0010-\u001a\u00020\u001aJ\u0006\u0010.\u001a\u00020\u001aJ\u0010\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u001a2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00103\u001a\u00020\u001a2\u0006\u00100\u001a\u000201H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselProgressView;", "Landroid/widget/FrameLayout;", "Landroid/view/animation/Animation$AnimationListener;", "carouselContext", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "progressDuration", "indicatorEmptyView", "Landroid/view/View;", "indicatorProgressView", "indicatorContainer", "progressViewListener", "Lcom/go/disney/disneycruise/widget/CarouselProgressView$ProgressViewListener;", "anim", "Lcom/go/disney/disneycruise/widget/CustomTranslateAnimation;", "progressInterpolator", "Landroid/view/animation/LinearInterpolator;", "currentDuration", "", "elapsed", "setTransitionDuration", "", "transitionDuration", "setProgressViewListener", "setIndicatorProgressColor", "color", "setIndicatorEmptyColor", "callProgressViewTapped", "initView", "startAnimation", "duration", "fromXValue", "", "completeAnimation", "withAnimation", "", "stopAnimation", "pauseAnimation", "resumeAnimation", "resumeAnimationFromAdapter", "setBackground", "setForeground", "onAnimationStart", "animation", "Landroid/view/animation/Animation;", "onAnimationEnd", "onAnimationRepeat", "ProgressViewListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CarouselProgressView extends FrameLayout implements Animation.AnimationListener {
    private CustomTranslateAnimation anim;
    private final Context carouselContext;
    private long currentDuration;
    private long elapsed;
    private FrameLayout indicatorContainer;
    private View indicatorEmptyView;
    private View indicatorProgressView;
    private int progressDuration;
    private LinearInterpolator progressInterpolator;
    private ProgressViewListener progressViewListener;

    /* JADX INFO: compiled from: CarouselProgressView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/CarouselProgressView$ProgressViewListener;", "", "onAnimationEnd", "", "carouselProgressView", "Lcom/go/disney/disneycruise/widget/CarouselProgressView;", "onProgressTap", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ProgressViewListener {
        void onAnimationEnd(CarouselProgressView carouselProgressView);

        void onProgressTap(CarouselProgressView carouselProgressView);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public /* synthetic */ CarouselProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarouselProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "carouselContext");
        this.carouselContext = context;
        initView(attributeSet, i);
    }

    public final void setTransitionDuration(int transitionDuration) {
        this.progressDuration = transitionDuration;
    }

    public final void setProgressViewListener(ProgressViewListener progressViewListener) {
        this.progressViewListener = progressViewListener;
        FrameLayout frameLayout = this.indicatorContainer;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.CarouselProgressView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.callProgressViewTapped();
            }
        });
    }

    public final void setIndicatorProgressColor(int color) {
        View view = this.indicatorProgressView;
        Intrinsics.checkNotNull(view);
        view.setBackgroundColor(color);
    }

    public final void setIndicatorEmptyColor(int color) {
        View view = this.indicatorEmptyView;
        Intrinsics.checkNotNull(view);
        view.setBackgroundColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callProgressViewTapped() {
        ProgressViewListener progressViewListener = this.progressViewListener;
        Intrinsics.checkNotNull(progressViewListener);
        progressViewListener.onProgressTap(this);
    }

    private final void initView(AttributeSet attrs, int defStyleAttr) {
        View.inflate(this.carouselContext, R$layout.view_carousel_indicator, this);
        this.indicatorEmptyView = findViewById(R$id.progress_container);
        this.indicatorProgressView = findViewById(R$id.progress_filled);
        this.indicatorContainer = (FrameLayout) findViewById(R$id.layout_indicator_container);
        this.progressInterpolator = new LinearInterpolator();
        this.currentDuration = this.progressDuration;
    }

    private final void startAnimation(long duration, float fromXValue) {
        CustomTranslateAnimation customTranslateAnimation = new CustomTranslateAnimation(2, fromXValue, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        this.anim = customTranslateAnimation;
        Intrinsics.checkNotNull(customTranslateAnimation);
        customTranslateAnimation.setAnimationListener(this);
        CustomTranslateAnimation customTranslateAnimation2 = this.anim;
        Intrinsics.checkNotNull(customTranslateAnimation2);
        customTranslateAnimation2.setDuration(duration);
        CustomTranslateAnimation customTranslateAnimation3 = this.anim;
        Intrinsics.checkNotNull(customTranslateAnimation3);
        customTranslateAnimation3.setInterpolator(this.progressInterpolator);
        CustomTranslateAnimation customTranslateAnimation4 = this.anim;
        Intrinsics.checkNotNull(customTranslateAnimation4);
        customTranslateAnimation4.setFillAfter(true);
        View view = this.indicatorProgressView;
        Intrinsics.checkNotNull(view);
        view.startAnimation(this.anim);
        View view2 = this.indicatorProgressView;
        Intrinsics.checkNotNull(view2);
        view2.setVisibility(0);
    }

    public final void startAnimation() {
        int i = this.progressDuration;
        this.currentDuration = i;
        startAnimation(i, -1.0f);
    }

    public static /* synthetic */ void completeAnimation$default(CarouselProgressView carouselProgressView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        carouselProgressView.completeAnimation(z);
    }

    public final void completeAnimation(boolean withAnimation) {
        if (withAnimation) {
            CustomTranslateAnimation customTranslateAnimation = new CustomTranslateAnimation(2, -1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
            this.anim = customTranslateAnimation;
            Intrinsics.checkNotNull(customTranslateAnimation);
            customTranslateAnimation.setDuration(1L);
            CustomTranslateAnimation customTranslateAnimation2 = this.anim;
            Intrinsics.checkNotNull(customTranslateAnimation2);
            customTranslateAnimation2.setFillAfter(false);
            View view = this.indicatorProgressView;
            Intrinsics.checkNotNull(view);
            view.startAnimation(this.anim);
            View view2 = this.indicatorProgressView;
            Intrinsics.checkNotNull(view2);
            view2.setVisibility(0);
            return;
        }
        View view3 = this.indicatorProgressView;
        Intrinsics.checkNotNull(view3);
        view3.setVisibility(0);
    }

    public final void stopAnimation() {
        View view = this.indicatorProgressView;
        Intrinsics.checkNotNull(view);
        if (view.getVisibility() != 4) {
            CustomTranslateAnimation customTranslateAnimation = new CustomTranslateAnimation(2, -0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
            this.anim = customTranslateAnimation;
            Intrinsics.checkNotNull(customTranslateAnimation);
            customTranslateAnimation.setDuration(1L);
            CustomTranslateAnimation customTranslateAnimation2 = this.anim;
            Intrinsics.checkNotNull(customTranslateAnimation2);
            customTranslateAnimation2.setFillAfter(true);
            View view2 = this.indicatorProgressView;
            Intrinsics.checkNotNull(view2);
            view2.startAnimation(this.anim);
            View view3 = this.indicatorProgressView;
            Intrinsics.checkNotNull(view3);
            view3.setVisibility(4);
        }
    }

    public final void pauseAnimation() {
        CustomTranslateAnimation customTranslateAnimation = this.anim;
        if (customTranslateAnimation != null) {
            Intrinsics.checkNotNull(customTranslateAnimation);
            customTranslateAnimation.pause();
        }
    }

    public final void resumeAnimation() {
        CustomTranslateAnimation customTranslateAnimation = this.anim;
        if (customTranslateAnimation != null) {
            Intrinsics.checkNotNull(customTranslateAnimation);
            customTranslateAnimation.resume();
        }
    }

    public final void resumeAnimationFromAdapter() {
        CustomTranslateAnimation customTranslateAnimation = this.anim;
        if (customTranslateAnimation != null) {
            Intrinsics.checkNotNull(customTranslateAnimation);
            customTranslateAnimation.setAnimationListener(null);
            CustomTranslateAnimation customTranslateAnimation2 = this.anim;
            Intrinsics.checkNotNull(customTranslateAnimation2);
            this.elapsed = customTranslateAnimation2.getElapsed();
            setForeground();
        }
    }

    public final void setBackground() {
        CustomTranslateAnimation customTranslateAnimation = this.anim;
        if (customTranslateAnimation != null) {
            Intrinsics.checkNotNull(customTranslateAnimation);
            customTranslateAnimation.setAnimationListener(null);
            CustomTranslateAnimation customTranslateAnimation2 = this.anim;
            Intrinsics.checkNotNull(customTranslateAnimation2);
            customTranslateAnimation2.pause();
            CustomTranslateAnimation customTranslateAnimation3 = this.anim;
            Intrinsics.checkNotNull(customTranslateAnimation3);
            this.elapsed = customTranslateAnimation3.getElapsed();
        }
    }

    public final void setForeground() {
        if (this.anim != null) {
            long j = this.currentDuration;
            long j2 = this.elapsed;
            float f = (1.0f / (j / j2)) - 1.0f;
            long j3 = j - j2 >= 0 ? j - j2 : 0L;
            this.currentDuration = j3;
            startAnimation(j3, f);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ProgressViewListener progressViewListener = this.progressViewListener;
        Intrinsics.checkNotNull(progressViewListener);
        progressViewListener.onAnimationEnd(this);
    }
}
