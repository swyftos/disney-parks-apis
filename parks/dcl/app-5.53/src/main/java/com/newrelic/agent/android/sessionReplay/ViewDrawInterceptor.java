package com.newrelic.agent.android.sessionReplay;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ViewDrawInterceptor {
    private static final long CAPTURE_INTERVAL = 1000;
    private static final long DEBOUNCE_DELAY = 1000;
    private AgentConfiguration agentConfiguration;
    private final OnFrameTakenListener listener;
    private final WeakHashMap<View, ViewTreeObserver.OnDrawListener> decorViewListeners = new WeakHashMap<>();
    SessionReplayCapture capture = new SessionReplayCapture();
    private long lastCaptureTime = 0;
    private Debouncer captureDebouncer = new Debouncer(true);

    public ViewDrawInterceptor(OnFrameTakenListener onFrameTakenListener, AgentConfiguration agentConfiguration) {
        this.listener = onFrameTakenListener;
        this.agentConfiguration = agentConfiguration;
    }

    public void Intercept(final View[] viewArr) {
        stopInterceptAndRemove(viewArr);
        ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.newrelic.agent.android.sessionReplay.ViewDrawInterceptor$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                ViewDrawInterceptor.$r8$lambda$Gva3SigmebwuSBWWKhGtT89V9EA(this.f$0, viewArr);
            }
        };
        for (View view : viewArr) {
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

    public static /* synthetic */ void $r8$lambda$Gva3SigmebwuSBWWKhGtT89V9EA(final ViewDrawInterceptor viewDrawInterceptor, final View[] viewArr) {
        viewDrawInterceptor.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        viewDrawInterceptor.captureDebouncer.debounce(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.ViewDrawInterceptor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ViewDrawInterceptor.$r8$lambda$NXq65yRPYmysttoIdwK0yhO8eaE(this.f$0, jCurrentTimeMillis, viewArr);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$NXq65yRPYmysttoIdwK0yhO8eaE(ViewDrawInterceptor viewDrawInterceptor, long j, View[] viewArr) {
        viewDrawInterceptor.lastCaptureTime = j;
        Context applicationContext = viewArr[0].getContext().getApplicationContext();
        float f = applicationContext.getResources().getDisplayMetrics().density;
        Point screenDimensions = viewDrawInterceptor.getScreenDimensions(applicationContext);
        int i = (int) (screenDimensions.x / f);
        int i2 = (int) (screenDimensions.y / f);
        System.currentTimeMillis();
        SessionReplayFrame sessionReplayFrame = new SessionReplayFrame(viewDrawInterceptor.capture.capture(viewArr[viewArr.length - 1], viewDrawInterceptor.agentConfiguration), System.currentTimeMillis(), i, i2);
        System.currentTimeMillis();
        viewDrawInterceptor.listener.onFrameTaken(sessionReplayFrame);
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
}
