package X4;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: MotionTiming.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f13156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f13157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f13158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13160e;

    public i(long j10, long j11) {
        this.f13158c = null;
        this.f13159d = 0;
        this.f13160e = 1;
        this.f13156a = j10;
        this.f13157b = j11;
    }

    static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), f(valueAnimator));
        iVar.f13159d = valueAnimator.getRepeatCount();
        iVar.f13160e = valueAnimator.getRepeatMode();
        return iVar;
    }

    private static TimeInterpolator f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return a.f13142b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return a.f13143c;
        }
        return interpolator instanceof DecelerateInterpolator ? a.f13144d : interpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(g());
            valueAnimator.setRepeatMode(h());
        }
    }

    public long c() {
        return this.f13156a;
    }

    public long d() {
        return this.f13157b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f13158c;
        return timeInterpolator != null ? timeInterpolator : a.f13142b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (c() == iVar.c() && d() == iVar.d() && g() == iVar.g() && h() == iVar.h()) {
            return e().getClass().equals(iVar.e().getClass());
        }
        return false;
    }

    public int g() {
        return this.f13159d;
    }

    public int h() {
        return this.f13160e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + g()) * 31) + h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + g() + " repeatMode: " + h() + "}\n";
    }

    public i(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f13159d = 0;
        this.f13160e = 1;
        this.f13156a = j10;
        this.f13157b = j11;
        this.f13158c = timeInterpolator;
    }
}
