package androidx.core.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class AnimationHandler {
    private static final ThreadLocal<AnimationCallbackData> sAnimationCallbackData = new ThreadLocal<>();
    public static AnimationHandler sAnimationHandler;
    private static AnimationHandler sTestHandler;
    private final AnimationFrameCallbackProvider mProvider;

    interface AnimationFrameCallback {
        boolean doAnimationFrame(long j);
    }

    interface AnimationFrameCallbackProvider {
        void onNewCallbackAdded(AnimationFrameCallback animationFrameCallback);

        void postFrameCallback();
    }

    void onAnimationFrame(long j) {
        doAnimationFrame(j);
        if (getAnimationCallbacks().size() > 0) {
            this.mProvider.postFrameCallback();
        }
    }

    static class AnimationCallbackData {
        final SimpleArrayMap<AnimationFrameCallback, Long> mDelayedCallbackStartTime = new SimpleArrayMap<>();
        final ArrayList<AnimationFrameCallback> mAnimationCallbacks = new ArrayList<>();
        boolean mListDirty = false;

        AnimationCallbackData() {
        }
    }

    AnimationHandler(AnimationFrameCallbackProvider animationFrameCallbackProvider) {
        if (animationFrameCallbackProvider == null) {
            this.mProvider = new FrameCallbackProvider16();
        } else {
            this.mProvider = animationFrameCallbackProvider;
        }
    }

    public static AnimationHandler getInstance() {
        AnimationHandler animationHandler = sTestHandler;
        if (animationHandler != null) {
            return animationHandler;
        }
        if (sAnimationHandler == null) {
            sAnimationHandler = new AnimationHandler(null);
        }
        return sAnimationHandler;
    }

    private SimpleArrayMap<AnimationFrameCallback, Long> getDelayedCallbackStartTime() {
        ThreadLocal<AnimationCallbackData> threadLocal = sAnimationCallbackData;
        AnimationCallbackData animationCallbackData = threadLocal.get();
        if (animationCallbackData == null) {
            animationCallbackData = new AnimationCallbackData();
            threadLocal.set(animationCallbackData);
        }
        return animationCallbackData.mDelayedCallbackStartTime;
    }

    private ArrayList<AnimationFrameCallback> getAnimationCallbacks() {
        ThreadLocal<AnimationCallbackData> threadLocal = sAnimationCallbackData;
        AnimationCallbackData animationCallbackData = threadLocal.get();
        if (animationCallbackData == null) {
            animationCallbackData = new AnimationCallbackData();
            threadLocal.set(animationCallbackData);
        }
        return animationCallbackData.mAnimationCallbacks;
    }

    private boolean isListDirty() {
        ThreadLocal<AnimationCallbackData> threadLocal = sAnimationCallbackData;
        AnimationCallbackData animationCallbackData = threadLocal.get();
        if (animationCallbackData == null) {
            animationCallbackData = new AnimationCallbackData();
            threadLocal.set(animationCallbackData);
        }
        return animationCallbackData.mListDirty;
    }

    private void setListDirty(boolean z) {
        ThreadLocal<AnimationCallbackData> threadLocal = sAnimationCallbackData;
        AnimationCallbackData animationCallbackData = threadLocal.get();
        if (animationCallbackData == null) {
            animationCallbackData = new AnimationCallbackData();
            threadLocal.set(animationCallbackData);
        }
        animationCallbackData.mListDirty = z;
    }

    void addAnimationFrameCallback(AnimationFrameCallback animationFrameCallback) {
        if (getAnimationCallbacks().size() == 0) {
            this.mProvider.postFrameCallback();
        }
        if (!getAnimationCallbacks().contains(animationFrameCallback)) {
            getAnimationCallbacks().add(animationFrameCallback);
        }
        this.mProvider.onNewCallbackAdded(animationFrameCallback);
    }

    public void removeCallback(AnimationFrameCallback animationFrameCallback) {
        getDelayedCallbackStartTime().remove(animationFrameCallback);
        int iIndexOf = getAnimationCallbacks().indexOf(animationFrameCallback);
        if (iIndexOf >= 0) {
            getAnimationCallbacks().set(iIndexOf, null);
            setListDirty(true);
        }
    }

    void autoCancelBasedOn(ObjectAnimator objectAnimator) {
        for (int size = getAnimationCallbacks().size() - 1; size >= 0; size--) {
            AnimationFrameCallback animationFrameCallback = getAnimationCallbacks().get(size);
            if (animationFrameCallback != null && objectAnimator.shouldAutoCancel(animationFrameCallback)) {
                ((Animator) getAnimationCallbacks().get(size)).cancel();
            }
        }
    }

    private void doAnimationFrame(long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < getAnimationCallbacks().size(); i++) {
            AnimationFrameCallback animationFrameCallback = getAnimationCallbacks().get(i);
            if (animationFrameCallback != null && isCallbackDue(animationFrameCallback, jUptimeMillis)) {
                animationFrameCallback.doAnimationFrame(j);
            }
        }
        cleanUpList();
    }

    private boolean isCallbackDue(AnimationFrameCallback animationFrameCallback, long j) {
        Long l = getDelayedCallbackStartTime().get(animationFrameCallback);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        getDelayedCallbackStartTime().remove(animationFrameCallback);
        return true;
    }

    private void cleanUpList() {
        if (isListDirty()) {
            for (int size = getAnimationCallbacks().size() - 1; size >= 0; size--) {
                if (getAnimationCallbacks().get(size) == null) {
                    getAnimationCallbacks().remove(size);
                }
            }
            setListDirty(false);
        }
    }

    private class FrameCallbackProvider16 implements AnimationFrameCallbackProvider, Choreographer.FrameCallback {
        @Override // androidx.core.animation.AnimationHandler.AnimationFrameCallbackProvider
        public void onNewCallbackAdded(AnimationFrameCallback animationFrameCallback) {
        }

        FrameCallbackProvider16() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            AnimationHandler.this.onAnimationFrame(j / 1000000);
        }

        @Override // androidx.core.animation.AnimationHandler.AnimationFrameCallbackProvider
        public void postFrameCallback() {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
