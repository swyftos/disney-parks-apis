package com.newrelic.agent.android.sessionReplay;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.ComposeView;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.models.RecordedTouchData;
import com.newrelic.agent.android.util.ComposeChecker;
import d3.v;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class SessionReplayActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "SessionReplayActivityLifecycleCallbacks";
    private final float density;
    private final SessionReplayModeManager modeManager;
    private final OnTouchRecordedListener onTouchRecordedListener;
    private int currentTouchId = -1;
    private TouchTracker currentTouchTracker = null;
    SessionReplayConfiguration sessionReplayConfiguration = AgentConfiguration.getInstance().getSessionReplayConfiguration();
    private final ViewTouchHandler viewTouchHandler = new ViewTouchHandler(this.sessionReplayConfiguration);
    private final SemanticsNodeTouchHandler semanticsNodeTouchHandler = new SemanticsNodeTouchHandler(this.sessionReplayConfiguration);

    public SessionReplayActivityLifecycleCallbacks(OnTouchRecordedListener onTouchRecordedListener, Application application, SessionReplayModeManager sessionReplayModeManager) {
        this.onTouchRecordedListener = onTouchRecordedListener;
        this.density = application.getApplicationContext().getResources().getDisplayMetrics().density;
        this.modeManager = sessionReplayModeManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getPixel(float f) {
        return f / this.density;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        super.onActivityPrePaused(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        activity.getClass();
        zk0.a.a().add(new zk0.e() { // from class: com.newrelic.agent.android.sessionReplay.l
            public final void a(View view, boolean z) {
                this.a.setupTouchInterceptorForWindow(view);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public void setupTouchInterceptorForWindow(final View view) {
        final boolean zIsMaskAllUserTouches = this.sessionReplayConfiguration.isMaskAllUserTouches();
        if (Windows.getWindowType(view) == Windows.WindowType.POPUP_WINDOW) {
            return;
        }
        Window phoneWindowForView = Windows.getPhoneWindowForView(view);
        if (phoneWindowForView == null) {
            view.getClass();
            return;
        }
        al0.c.c cVar = al0.c.h;
        if (cVar.c(phoneWindowForView).d().isEmpty()) {
            cVar.c(phoneWindowForView).d().add(new zk0.g() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayActivityLifecycleCallbacks.1
                public zk0.b intercept(MotionEvent motionEvent, Function1<? super MotionEvent, ? extends zk0.b> function1) {
                    onTouchEvent(motionEvent);
                    return (zk0.b) function1.invoke(motionEvent);
                }

                /* JADX WARN: Code duplicated, block: B:18:0x007c  */
                public void onTouchEvent(MotionEvent motionEvent) {
                    int viewStableId;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                    motionEvent.getPointerCoords(0, pointerCoords);
                    if (motionEvent.getActionMasked() != 0) {
                        if (motionEvent.getActionMasked() == 2) {
                            if (SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker != null) {
                                SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker.addMoveTouch(new RecordedTouchData(2, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                                return;
                            }
                            return;
                        }
                        if (motionEvent.getActionMasked() != 1 || SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker == null) {
                            return;
                        }
                        SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker.addEndTouch(new RecordedTouchData(1, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                        System.identityHashCode(SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker);
                        if (SessionReplayActivityLifecycleCallbacks.this.modeManager.getCurrentMode() != SessionReplayMode.OFF) {
                            SessionReplayActivityLifecycleCallbacks.this.onTouchRecordedListener.onTouchRecorded(SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker);
                        }
                        SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = null;
                        SessionReplayActivityLifecycleCallbacks.this.currentTouchId = -1;
                        return;
                    }
                    Object objFindViewAtCoords = SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.findViewAtCoords(view, (int) pointerCoords.x, (int) pointerCoords.y);
                    if (objFindViewAtCoords instanceof View) {
                        View view2 = (View) objFindViewAtCoords;
                        ViewParent parent = view2.getParent();
                        if (parent != null && ComposeChecker.isComposeUsed(view2.getContext()) && ((parent instanceof AndroidComposeView) || (parent instanceof ComposeView))) {
                            Object composeSemanticsNode = SessionReplayActivityLifecycleCallbacks.this.semanticsNodeTouchHandler.getComposeSemanticsNode(view2, (int) pointerCoords.x, (int) pointerCoords.y);
                            if (composeSemanticsNode instanceof v) {
                                viewStableId = SessionReplayActivityLifecycleCallbacks.this.semanticsNodeTouchHandler.getSemanticsNodeStableId((v) composeSemanticsNode);
                            } else {
                                viewStableId = -1;
                            }
                        } else {
                            viewStableId = SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.getViewStableId(SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.getMaskedViewIfNeeded(view2, zIsMaskAllUserTouches));
                        }
                    } else {
                        viewStableId = -1;
                    }
                    if (SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker != null || viewStableId == -1) {
                        return;
                    }
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchId = viewStableId;
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = new TouchTracker(new RecordedTouchData(0, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                }
            });
        }
    }
}
