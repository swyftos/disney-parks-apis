package jp.tokyodisneyresort.portalapp.utils;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NoPauseAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u000bJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\tJ\u0017\u0010%\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u000bJ\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R \u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/d0;", "Landroid/animation/Animator;", "animator", "<init>", "(Landroid/animation/Animator;)V", "Landroid/animation/Animator$AnimatorListener;", "listener", "Lza/G;", "addListener", "(Landroid/animation/Animator$AnimatorListener;)V", "cancel", "()V", "end", "", "getDuration", "()J", "Landroid/animation/TimeInterpolator;", "getInterpolator", "()Landroid/animation/TimeInterpolator;", "timeInterpolator", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "Ljava/util/ArrayList;", "getListeners", "()Ljava/util/ArrayList;", "getStartDelay", "delayMS", "setStartDelay", "(J)V", "", "isPaused", "()Z", "isRunning", "isStarted", "removeAllListeners", "removeListener", "durationMS", "setDuration", "(J)Landroid/animation/Animator;", "", "target", "setTarget", "(Ljava/lang/Object;)V", "setupEndValues", "setupStartValues", "start", "a", "Landroid/animation/Animator;", "LS/a;", "b", "LS/a;", "listeners", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
@TargetApi(21)
public final class C1276d0 extends Animator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Animator animator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final S.a<Animator.AnimatorListener, Animator.AnimatorListener> listeners;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.d0$a */
    /* JADX INFO: compiled from: NoPauseAnimator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/d0$a;", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "mAnimator", "mListener", "<init>", "(Landroid/animation/Animator;Landroid/animation/Animator$AnimatorListener;)V", "animator", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "a", "Landroid/animation/Animator;", "b", "Landroid/animation/Animator$AnimatorListener;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Animator mAnimator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Animator.AnimatorListener mListener;

        public a(Animator mAnimator, Animator.AnimatorListener mListener) {
            C1346t.f(mAnimator, "mAnimator");
            C1346t.f(mListener, "mListener");
            this.mAnimator = mAnimator;
            this.mListener = mListener;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C1346t.f(animator, "animator");
            this.mListener.onAnimationCancel(this.mAnimator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1346t.f(animator, "animator");
            this.mListener.onAnimationEnd(this.mAnimator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            C1346t.f(animator, "animator");
            this.mListener.onAnimationRepeat(this.mAnimator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1346t.f(animator, "animator");
            this.mListener.onAnimationStart(this.mAnimator);
        }
    }

    public C1276d0(Animator animator) {
        C1346t.f(animator, "animator");
        this.animator = animator;
        this.listeners = new S.a<>();
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener listener) {
        C1346t.f(listener, "listener");
        a aVar = new a(this, listener);
        if (this.listeners.containsKey(listener)) {
            return;
        }
        this.listeners.put(listener, aVar);
        this.animator.addListener(aVar);
    }

    @Override // android.animation.Animator
    public void cancel() {
        this.animator.cancel();
    }

    @Override // android.animation.Animator
    public void end() {
        this.animator.end();
    }

    @Override // android.animation.Animator
    public long getDuration() {
        return this.animator.getDuration();
    }

    @Override // android.animation.Animator
    public TimeInterpolator getInterpolator() {
        TimeInterpolator interpolator = this.animator.getInterpolator();
        C1346t.e(interpolator, "getInterpolator(...)");
        return interpolator;
    }

    @Override // android.animation.Animator
    public ArrayList<Animator.AnimatorListener> getListeners() {
        return new ArrayList<>(this.listeners.keySet());
    }

    @Override // android.animation.Animator
    public long getStartDelay() {
        return this.animator.getStartDelay();
    }

    @Override // android.animation.Animator
    public boolean isPaused() {
        return this.animator.isPaused();
    }

    @Override // android.animation.Animator
    public boolean isRunning() {
        return this.animator.isRunning();
    }

    @Override // android.animation.Animator
    public boolean isStarted() {
        return this.animator.isStarted();
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        super.removeAllListeners();
        this.listeners.clear();
        this.animator.removeAllListeners();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener listener) {
        C1346t.f(listener, "listener");
        Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) this.listeners.get(listener);
        if (animatorListener != null) {
            this.listeners.remove(listener);
            this.animator.removeListener(animatorListener);
        }
    }

    @Override // android.animation.Animator
    public Animator setDuration(long durationMS) {
        this.animator.setDuration(durationMS);
        return this;
    }

    @Override // android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        C1346t.f(timeInterpolator, "timeInterpolator");
        this.animator.setInterpolator(timeInterpolator);
    }

    @Override // android.animation.Animator
    public void setStartDelay(long delayMS) {
        this.animator.setStartDelay(delayMS);
    }

    @Override // android.animation.Animator
    public void setTarget(Object target) {
        this.animator.setTarget(target);
    }

    @Override // android.animation.Animator
    public void setupEndValues() {
        this.animator.setupEndValues();
    }

    @Override // android.animation.Animator
    public void setupStartValues() {
        this.animator.setupStartValues();
    }

    @Override // android.animation.Animator
    public void start() {
        this.animator.start();
    }
}
