package d90;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0016\u0010'\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010*\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010+\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&R\u0014\u0010,\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u0010-\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010(¨\u00060"}, d2 = {"Ld90/i;", "", "Landroid/view/View;", "mediaContainerVw", "backgroundVw", "buttonsContainerVw", "chaptersContainerVw", "ctasContainerVw", "Ld90/d;", "swipeCallback", "", "isLandscapeActive", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Ld90/d;Z)V", "Landroid/view/MotionEvent;", "event", "", "h", "(Landroid/view/MotionEvent;)F", "swipeProgress", "", "r", "(F)V", "i", "j", "s", "e", "()V", "o", "k", "(Landroid/view/MotionEvent;)V", "l", "m", "isInLandscape", "n", "(Z)Z", "Landroid/view/View;", "Ld90/d;", "Z", "maxSwipeDownDelta", "F", "swipeDownStartY", "ctasWrapperYTranslation", "isSwipeInProgress", "swipeDownInitialVideoContainerRadius", "currentCornerRadius", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {
    private final View backgroundVw;
    private final View buttonsContainerVw;
    private final View chaptersContainerVw;
    private final View ctasContainerVw;
    private float ctasWrapperYTranslation;
    private float currentCornerRadius;
    private boolean isLandscapeActive;
    private boolean isSwipeInProgress;
    private float maxSwipeDownDelta;
    private final View mediaContainerVw;
    private final d swipeCallback;
    private final float swipeDownInitialVideoContainerRadius;
    private float swipeDownStartY;
    public static final int $stable = 8;

    public i(View view, View view2, View view3, View view4, View view5, d dVar, boolean z) {
        Intrinsics.checkNotNullParameter(view, "mediaContainerVw");
        Intrinsics.checkNotNullParameter(view2, "backgroundVw");
        Intrinsics.checkNotNullParameter(view3, "buttonsContainerVw");
        Intrinsics.checkNotNullParameter(view4, "chaptersContainerVw");
        Intrinsics.checkNotNullParameter(view5, "ctasContainerVw");
        Intrinsics.checkNotNullParameter(dVar, "swipeCallback");
        this.mediaContainerVw = view;
        this.backgroundVw = view2;
        this.buttonsContainerVw = view3;
        this.chaptersContainerVw = view4;
        this.ctasContainerVw = view5;
        this.swipeCallback = dVar;
        this.isLandscapeActive = z;
        this.maxSwipeDownDelta = view.getHeight();
        this.swipeDownStartY = Float.MIN_VALUE;
        float f = b0.f(8, view.getContext());
        this.swipeDownInitialVideoContainerRadius = f;
        this.currentCornerRadius = f;
    }

    private final void e() {
        ObjectAnimator objectAnimatorOfInt;
        View view = this.ctasContainerVw;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        View view2 = this.buttonsContainerVw;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, view2.getAlpha(), 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        Drawable background = this.backgroundVw.getBackground();
        ObjectAnimator objectAnimatorOfFloat3 = null;
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            objectAnimatorOfInt = ObjectAnimator.ofInt(colorDrawable, "alpha", colorDrawable.getAlpha(), 255);
            objectAnimatorOfInt.setDuration(300L);
        } else {
            objectAnimatorOfInt = null;
        }
        Drawable background2 = this.mediaContainerVw.getBackground();
        GradientDrawable gradientDrawable = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
        if (gradientDrawable != null) {
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(gradientDrawable, "cornerRadius", this.currentCornerRadius, this.swipeDownInitialVideoContainerRadius);
            objectAnimatorOfFloat3.setDuration(300L);
        }
        final AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderWith = animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfInt);
        if (objectAnimatorOfFloat3 != null) {
            builderWith.with(objectAnimatorOfFloat3);
        }
        this.mediaContainerVw.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(300L).withStartAction(new Runnable() { // from class: d90.g
            @Override // java.lang.Runnable
            public final void run() {
                i.f(animatorSet);
            }
        }).withEndAction(new Runnable() { // from class: d90.h
            @Override // java.lang.Runnable
            public final void run() {
                i.g(this.a);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(AnimatorSet animatorSet) {
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(i iVar) {
        iVar.swipeCallback.V();
    }

    private final float h(MotionEvent event) {
        return (event.getRawY() - this.swipeDownStartY) / this.maxSwipeDownDelta;
    }

    private final void i(float swipeProgress) {
        int iRoundToInt = MathKt.roundToInt((1.0f - swipeProgress) * 255.0f);
        Drawable background = this.backgroundVw.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            colorDrawable.setAlpha(iRoundToInt);
        }
    }

    private final void j(float swipeProgress) {
        float f = 1.0f - (swipeProgress * 3.3333333f);
        this.buttonsContainerVw.setAlpha(f);
        this.chaptersContainerVw.setAlpha(f);
    }

    private final void o() {
        Drawable background = this.backgroundVw.getBackground();
        final ObjectAnimator objectAnimatorOfInt = null;
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            objectAnimatorOfInt = ObjectAnimator.ofInt(colorDrawable, "alpha", colorDrawable.getAlpha(), 0);
            objectAnimatorOfInt.setDuration(166L);
        }
        this.mediaContainerVw.animate().scaleX(0.5f).scaleY(0.5f).translationY(-300.0f).alpha(0.5f).setDuration(166L).withStartAction(new Runnable() { // from class: d90.e
            @Override // java.lang.Runnable
            public final void run() {
                i.p(objectAnimatorOfInt);
            }
        }).withEndAction(new Runnable() { // from class: d90.f
            @Override // java.lang.Runnable
            public final void run() {
                i.q(this.a);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(ObjectAnimator objectAnimator) {
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(i iVar) {
        iVar.swipeCallback.k0();
    }

    private final void r(float swipeProgress) {
        float f = 1.0f - swipeProgress;
        this.mediaContainerVw.setScaleX(f);
        this.mediaContainerVw.setScaleY(f);
        this.mediaContainerVw.setTranslationY(499.99997f * swipeProgress);
        Drawable background = this.mediaContainerVw.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            float f2 = ((0.3f - swipeProgress) / 0.3f) * this.swipeDownInitialVideoContainerRadius;
            this.currentCornerRadius = f2;
            gradientDrawable.setCornerRadius(f2);
        }
    }

    private final void s(float swipeProgress) {
        this.ctasContainerVw.setTranslationY((swipeProgress * this.ctasWrapperYTranslation) / 0.3f);
    }

    public final void k(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.swipeDownStartY = event.getRawY();
        View view = this.ctasContainerVw;
        this.ctasWrapperYTranslation = (view.getHeight() + this.backgroundVw.getBottom()) - view.getBottom();
    }

    public final void l(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getRawY() > this.swipeDownStartY && !this.isLandscapeActive) {
            float fH = h(event);
            if (fH <= 0.3f) {
                r(fH);
                s(fH);
                i(fH);
                j(fH);
            }
        }
        if (this.isSwipeInProgress) {
            return;
        }
        this.isSwipeInProgress = true;
        this.swipeCallback.i1();
    }

    public final void m(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isLandscapeActive) {
            return;
        }
        if (h(event) <= 0.3f) {
            e();
        } else {
            o();
        }
        this.isSwipeInProgress = false;
    }

    public final boolean n(boolean isInLandscape) {
        this.isLandscapeActive = isInLandscape;
        return isInLandscape;
    }
}
