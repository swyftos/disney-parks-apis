package com.baidu.mapapi.animation;

import android.view.animation.Interpolator;
import com.baidu.mapsdkplatform.comapi.e.b;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class Animation {
    RepeatMode a;
    int b;
    public b bdAnimation;
    public BmAnimation bmAnimation;
    long c;

    public interface AnimationListener {
        void onAnimationCancel();

        void onAnimationEnd();

        void onAnimationRepeat();

        void onAnimationStart();
    }

    public enum RepeatMode {
        RESTART,
        REVERSE
    }

    protected Animation() {
    }

    public abstract void cancel();

    public long getDuration() {
        return this.c;
    }

    public int getRepeatCount() {
        return this.b;
    }

    public RepeatMode getRepeatMode() {
        return this.a;
    }

    public abstract void setAnimationListener(AnimationListener animationListener);

    public abstract void setDuration(long j);

    public abstract void setInterpolator(Interpolator interpolator);
}
