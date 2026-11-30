package com.looksery.sdk;

import android.os.SystemClock;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class FpsLogger {
    private int mFramesDrawn = 0;
    private long mLastDrawTime = 0;
    private Set<OnFpsChanged> mListeners = Collections.newSetFromMap(new ConcurrentHashMap());

    public interface OnFpsChanged {
        void onFpsChanged(double d);
    }

    public void addFpsChangedListener(OnFpsChanged onFpsChanged) {
        if (onFpsChanged != null) {
            this.mListeners.add(onFpsChanged);
        }
    }

    public synchronized void onNewFrame() {
        int i = this.mFramesDrawn + 1;
        this.mFramesDrawn = i;
        if (i >= 10) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            double d = (((double) this.mFramesDrawn) * 1000.0d) / (jElapsedRealtime - this.mLastDrawTime);
            this.mLastDrawTime = jElapsedRealtime;
            this.mFramesDrawn = 0;
            Iterator<OnFpsChanged> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().onFpsChanged(d);
            }
        }
    }

    public void removeFpsChangedListener(OnFpsChanged onFpsChanged) {
        if (onFpsChanged != null) {
            this.mListeners.remove(onFpsChanged);
        }
    }
}
