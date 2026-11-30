package androidx.core.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class ViewPropertyAnimatorCompat {
    private final WeakReference<View> mView;

    static class Api21Impl {
        private Api21Impl() {
        }

        static ViewPropertyAnimator translationZBy(ViewPropertyAnimator r0, float r1) {
            return r0.translationZBy(r1);
        }

        static ViewPropertyAnimator translationZ(ViewPropertyAnimator r0, float r1) {
            return r0.translationZ(r1);
        }

        static ViewPropertyAnimator z(ViewPropertyAnimator r0, float r1) {
            return r0.z(r1);
        }

        static ViewPropertyAnimator zBy(ViewPropertyAnimator r0, float r1) {
            return r0.zBy(r1);
        }
    }

    ViewPropertyAnimatorCompat(View r2) {
        this.mView = new WeakReference(r2);
    }

    public ViewPropertyAnimatorCompat setDuration(long r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().setDuration(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat alpha(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().alpha(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat alphaBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().alphaBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat translationX(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().translationX(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat translationY(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().translationY(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat withEndAction(Runnable r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().withEndAction(r2);
    L5:
        return this;
    }

    public long getDuration() {
        View r2 = this.mView.get();
        if (r2 != null) goto L5;
        return 0;
    L5:
        return r2.animate().getDuration();
    }

    public ViewPropertyAnimatorCompat setInterpolator(Interpolator r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().setInterpolator(r2);
    L5:
        return this;
    }

    public Interpolator getInterpolator() {
        View r0 = this.mView.get();
        if (r0 != null) goto L5;
        return null;
    L5:
        return (Interpolator) r0.animate().getInterpolator();
    }

    public ViewPropertyAnimatorCompat setStartDelay(long r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().setStartDelay(r2);
    L5:
        return this;
    }

    public long getStartDelay() {
        View r2 = this.mView.get();
        if (r2 != null) goto L5;
        return 0;
    L5:
        return r2.animate().getStartDelay();
    }

    public ViewPropertyAnimatorCompat rotation(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().rotation(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat rotationBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().rotationBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat rotationX(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().rotationX(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat rotationXBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().rotationXBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat rotationY(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().rotationY(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat rotationYBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().rotationYBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat scaleX(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().scaleX(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat scaleXBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().scaleXBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat scaleY(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().scaleY(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat scaleYBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().scaleYBy(r2);
    L5:
        return this;
    }

    public void cancel() {
        View r0 = this.mView.get();
        if (r0 == null) goto L6;
        r0.animate().cancel();
        return;
    }

    public ViewPropertyAnimatorCompat x(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().x(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat xBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().xBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat y(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().y(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat yBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().yBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat translationXBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().translationXBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat translationYBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().translationYBy(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat translationZBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        Api21Impl.translationZBy(r0.animate(), r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat translationZ(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        Api21Impl.translationZ(r0.animate(), r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat z(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        Api21Impl.z(r0.animate(), r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat zBy(float r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        Api21Impl.zBy(r0.animate(), r2);
    L5:
        return this;
    }

    public void start() {
        View r0 = this.mView.get();
        if (r0 == null) goto L6;
        r0.animate().start();
        return;
    }

    public ViewPropertyAnimatorCompat withLayer() {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().withLayer();
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat withStartAction(Runnable r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        r0.animate().withStartAction(r2);
    L5:
        return this;
    }

    public ViewPropertyAnimatorCompat setListener(ViewPropertyAnimatorListener r2) {
        View r0 = this.mView.get();
        if (r0 == null) goto L5;
        setListenerInternal(r0, r2);
    L5:
        return this;
    }

    private void setListenerInternal(final View r3, final ViewPropertyAnimatorListener r4) {
        if (r4 == null) goto L5;
        r3.animate().setListener(new AnonymousClass1(this, r4, r3));
        return;
    L5:
        r3.animate().setListener(null);
    }

    public ViewPropertyAnimatorCompat setUpdateListener(final ViewPropertyAnimatorUpdateListener r3) {
        final View r0 = this.mView.get();
        if (r0 == null) goto L8;
        if (r3 == null) goto L6;
        ValueAnimator.AnimatorUpdateListener r1 = new ViewPropertyAnimatorCompat$$ExternalSyntheticLambda0(r3, r0);
    L7:
        r0.animate().setUpdateListener(r1);
        goto L8
    L6:
        r1 = null;
    L8:
        return this;
    }

    static /* synthetic */ void lambda$setUpdateListener$0(ViewPropertyAnimatorUpdateListener r0, View r1, ValueAnimator r2) {
        r0.onAnimationUpdate(r1);
    }
}
