package com.newrelic.agent.android.sessionReplay;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ViewDrawInterceptor {
    private static final long CAPTURE_INTERVAL = 1000;
    private static final long DEBOUNCE_DELAY = 1000;
    private final AgentConfiguration agentConfiguration;
    SessionReplayCapture capture;
    private final OnFrameTakenListener listener;
    private final Map<View, ViewTreeObserver.OnDrawListener> decorViewListeners = Collections.synchronizedMap(new WeakHashMap());
    private long lastCaptureTime = 0;
    private final Debouncer captureDebouncer = new Debouncer(true);

    public ViewDrawInterceptor(OnFrameTakenListener onFrameTakenListener, AgentConfiguration agentConfiguration) {
        this.listener = onFrameTakenListener;
        this.agentConfiguration = agentConfiguration;
        this.capture = new SessionReplayCapture(agentConfiguration);
    }

    public void Intercept(final View[] viewArr) {
        stopInterceptAndRemove(viewArr);
        ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.newrelic.agent.android.sessionReplay.ViewDrawInterceptor$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                this.f$0.m631xbed29f4a(viewArr);
            }
        };
        for (View view : viewArr) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                try {
                    viewTreeObserver.addOnDrawListener(onDrawListener);
                    this.decorViewListeners.put(view, onDrawListener);
                } catch (IllegalStateException unused) {
                    Log.e("ViewDrawInterceptor", "Unable to add onDrawListener!");
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$Intercept$1$com-newrelic-agent-android-sessionReplay-ViewDrawInterceptor, reason: not valid java name */
    /* synthetic */ void m631xbed29f4a(final View[] viewArr) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("ViewDrawInterceptor", "onDraw() called at " + jCurrentTimeMillis + " lastCaptureTime: " + this.lastCaptureTime + " interval: 1000");
        this.captureDebouncer.debounce(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.ViewDrawInterceptor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m630x2a942fab(jCurrentTimeMillis, viewArr);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$Intercept$0$com-newrelic-agent-android-sessionReplay-ViewDrawInterceptor, reason: not valid java name */
    /* synthetic */ void m630x2a942fab(long j, View[] viewArr) {
        this.lastCaptureTime = j;
        Log.d("ViewDrawInterceptor", "Capturing frame");
        if (viewArr == null || viewArr.length == 0) {
            Log.w("ViewDrawInterceptor", "decorViews is null or empty, skipping frame capture");
            return;
        }
        View view = viewArr[0];
        if (view == null) {
            Log.w("ViewDrawInterceptor", "First decor view is null, skipping frame capture");
            return;
        }
        Context context = view.getContext();
        if (context == null) {
            Log.w("ViewDrawInterceptor", "View context is null (view may be detached), skipping frame capture");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            Log.w("ViewDrawInterceptor", "Application context is null, skipping frame capture");
            return;
        }
        float f = applicationContext.getResources().getDisplayMetrics().density;
        Point screenDimensions = getScreenDimensions(applicationContext);
        int i = (int) (screenDimensions.x / f);
        int i2 = (int) (screenDimensions.y / f);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SessionReplayFrame sessionReplayFrame = new SessionReplayFrame(this.capture.capture(viewArr[viewArr.length - 1], this.agentConfiguration), System.currentTimeMillis(), i, i2);
        Log.d("ViewDrawInterceptor", "Frame creation took: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        this.listener.onFrameTaken(sessionReplayFrame);
    }

    public void stopIntercept() {
        this.captureDebouncer.cancel();
        for (Map.Entry<View, ViewTreeObserver.OnDrawListener> entry : this.decorViewListeners.entrySet()) {
            safeObserverRemoval(entry.getKey(), entry.getValue());
        }
    }

    private void stopInterceptAndRemove(View[] viewArr) {
        for (View view : viewArr) {
            safeObserverRemoval(view, this.decorViewListeners.get(view));
        }
        this.decorViewListeners.clear();
    }

    private void safeObserverRemoval(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        if (view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
            } catch (IllegalStateException unused) {
                Log.e("ViewDrawInterceptor", "Unable to remove onDrawListener!");
            }
        }
    }

    public void removeIntercept(View[] viewArr) {
        stopInterceptAndRemove(viewArr);
    }

    private Point getScreenDimensions(Context context) {
        WindowMetrics currentWindowMetrics = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics();
        return new Point(currentWindowMetrics.getBounds().width(), currentWindowMetrics.getBounds().height());
    }

    private Point getScreenDimensionsLegacy(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }
}
