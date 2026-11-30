package androidx.core.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
public final class ScrollerCompat {
    OverScroller mScroller;

    @Deprecated
    public static ScrollerCompat create(Context r1) {
        return create(r1, null);
    }

    @Deprecated
    public static ScrollerCompat create(Context r1, Interpolator r2) {
        return new ScrollerCompat(r1, r2);
    }

    ScrollerCompat(Context r2, Interpolator r3) {
        if (r3 == null) goto L5;
        OverScroller r0 = new OverScroller(r2, r3);
    L6:
        this.mScroller = r0;
        return;
    L5:
        r0 = new OverScroller(r2);
        goto L6
    }

    @Deprecated
    public boolean isFinished() {
        return this.mScroller.isFinished();
    }

    @Deprecated
    public int getCurrX() {
        return this.mScroller.getCurrX();
    }

    @Deprecated
    public int getCurrY() {
        return this.mScroller.getCurrY();
    }

    @Deprecated
    public int getFinalX() {
        return this.mScroller.getFinalX();
    }

    @Deprecated
    public int getFinalY() {
        return this.mScroller.getFinalY();
    }

    @Deprecated
    public float getCurrVelocity() {
        return this.mScroller.getCurrVelocity();
    }

    @Deprecated
    public boolean computeScrollOffset() {
        return this.mScroller.computeScrollOffset();
    }

    @Deprecated
    public void startScroll(int r1, int r2, int r3, int r4) {
        this.mScroller.startScroll(r1, r2, r3, r4);
    }

    @Deprecated
    public void startScroll(int r1, int r2, int r3, int r4, int r5) {
        this.mScroller.startScroll(r1, r2, r3, r4, r5);
    }

    @Deprecated
    public void fling(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8) {
        this.mScroller.fling(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    @Deprecated
    public void fling(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10) {
        this.mScroller.fling(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    @Deprecated
    public boolean springBack(int r1, int r2, int r3, int r4, int r5, int r6) {
        return this.mScroller.springBack(r1, r2, r3, r4, r5, r6);
    }

    @Deprecated
    public void abortAnimation() {
        this.mScroller.abortAnimation();
    }

    @Deprecated
    public void notifyHorizontalEdgeReached(int r1, int r2, int r3) {
        this.mScroller.notifyHorizontalEdgeReached(r1, r2, r3);
    }

    @Deprecated
    public void notifyVerticalEdgeReached(int r1, int r2, int r3) {
        this.mScroller.notifyVerticalEdgeReached(r1, r2, r3);
    }

    @Deprecated
    public boolean isOverScrolled() {
        return this.mScroller.isOverScrolled();
    }
}
