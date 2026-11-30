package com.newrelic.agent.android.sessionReplay;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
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

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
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

    public static /* synthetic */ void a(final ViewDrawInterceptor viewDrawInterceptor, final View[] viewArr) {
        viewDrawInterceptor.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        viewDrawInterceptor.captureDebouncer.debounce(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.q
            @Override // java.lang.Runnable
            public final void run() {
                ViewDrawInterceptor.b(this.a, jCurrentTimeMillis, viewArr);
            }
        });
    }

    public static /* synthetic */ void b(ViewDrawInterceptor viewDrawInterceptor, long j, View[] viewArr) {
        View view;
        Context context;
        Context applicationContext;
        viewDrawInterceptor.lastCaptureTime = j;
        if (viewArr == null || viewArr.length == 0 || (view = viewArr[0]) == null || (context = view.getContext()) == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        float f = applicationContext.getResources().getDisplayMetrics().density;
        Point screenDimensions = viewDrawInterceptor.getScreenDimensions(applicationContext);
        int i = (int) (screenDimensions.x / f);
        int i2 = (int) (screenDimensions.y / f);
        System.currentTimeMillis();
        SessionReplayFrame sessionReplayFrame = new SessionReplayFrame(viewDrawInterceptor.capture.capture(viewArr[viewArr.length - 1], viewDrawInterceptor.agentConfiguration), System.currentTimeMillis(), i, i2);
        System.currentTimeMillis();
        viewDrawInterceptor.listener.onFrameTaken(sessionReplayFrame);
    }

    private Point getScreenDimensions(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            return getScreenDimensionsLegacy(context);
        }
        WindowMetrics currentWindowMetrics = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics();
        return new Point(currentWindowMetrics.getBounds().width(), currentWindowMetrics.getBounds().height());
    }

    private Point getScreenDimensionsLegacy(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    private void safeObserverRemoval(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        if (onDrawListener != null && view.getViewTreeObserver().isAlive()) {
            try {
                view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
            } catch (IllegalStateException unused) {
            }
        }
    }

    private void stopInterceptAndRemove(View[] viewArr) {
        for (View view : viewArr) {
            ViewTreeObserver.OnDrawListener onDrawListenerRemove = this.decorViewListeners.remove(view);
            if (onDrawListenerRemove != null) {
                safeObserverRemoval(view, onDrawListenerRemove);
            }
        }
    }

    public void Intercept(final View[] viewArr) {
        for (View view : viewArr) {
            ViewTreeObserver.OnDrawListener onDrawListenerRemove = this.decorViewListeners.remove(view);
            if (onDrawListenerRemove != null) {
                safeObserverRemoval(view, onDrawListenerRemove);
            }
            ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.newrelic.agent.android.sessionReplay.r
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    ViewDrawInterceptor.a(this.a, viewArr);
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                try {
                    viewTreeObserver.addOnDrawListener(onDrawListener);
                    this.decorViewListeners.put(view, onDrawListener);
                } catch (IllegalStateException unused) {
                }
            }
        }
    }

    public void removeIntercept(View[] viewArr) {
        stopInterceptAndRemove(viewArr);
    }

    public void stopIntercept() {
        this.captureDebouncer.cancel();
        for (Map.Entry<View, ViewTreeObserver.OnDrawListener> entry : this.decorViewListeners.entrySet()) {
            safeObserverRemoval(entry.getKey(), entry.getValue());
        }
    }
}
