package com.newrelic.agent.android.sessionReplay;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.semantics.SemanticsNode;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.models.RecordedTouchData;
import com.newrelic.agent.android.util.ComposeChecker;
import curtains.Curtains;
import curtains.DispatchState;
import curtains.OnRootViewsChangedListener;
import curtains.OnTouchEventListener;
import curtains.internal.WindowCallbackWrapper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class SessionReplayActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "SessionReplayActivityLifecycleCallbacks";
    private final float density;
    private final OnTouchRecordedListener onTouchRecordedListener;
    private int currentTouchId = -1;
    private TouchTracker currentTouchTracker = null;
    SessionReplayConfiguration sessionReplayConfiguration = AgentConfiguration.getInstance().getSessionReplayConfiguration();
    private final ViewTouchHandler viewTouchHandler = new ViewTouchHandler(this.sessionReplayConfiguration);
    private final SemanticsNodeTouchHandler semanticsNodeTouchHandler = new SemanticsNodeTouchHandler(this.sessionReplayConfiguration);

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
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public SessionReplayActivityLifecycleCallbacks(OnTouchRecordedListener onTouchRecordedListener, Application application) {
        this.onTouchRecordedListener = onTouchRecordedListener;
        this.density = application.getApplicationContext().getResources().getDisplayMetrics().density;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        super.onActivityPrePaused(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Log.d(TAG, "onActivityResumed: " + activity.getClass().getSimpleName());
        Curtains.getOnRootViewsChangedListeners().add(new OnRootViewsChangedListener() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayActivityLifecycleCallbacks$$ExternalSyntheticLambda0
            public final void onRootViewsChanged(View view, boolean z) {
                this.f$0.m627x4b58a398(view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onActivityResumed$0$com-newrelic-agent-android-sessionReplay-SessionReplayActivityLifecycleCallbacks, reason: not valid java name */
    /* synthetic */ void m627x4b58a398(View view, boolean z) {
        setupTouchInterceptorForWindow(view);
    }

    public void setupTouchInterceptorForWindow(final View view) {
        final boolean zIsMaskAllUserTouches = this.sessionReplayConfiguration.isMaskAllUserTouches();
        Log.d(TAG, "Root View Changed in Listener");
        if (Windows.getWindowType(view) == Windows.WindowType.POPUP_WINDOW) {
            return;
        }
        Window phoneWindowForView = Windows.getPhoneWindowForView(view);
        if (phoneWindowForView == null) {
            Log.d(TAG, "Window is null for view: " + view.getClass().getSimpleName());
        } else {
            WindowCallbackWrapper.Companion.getListeners(phoneWindowForView).getTouchEventInterceptors().add(new OnTouchEventListener() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayActivityLifecycleCallbacks.1
                public DispatchState intercept(MotionEvent motionEvent, Function1<? super MotionEvent, ? extends DispatchState> function1) {
                    onTouchEvent(motionEvent);
                    return (DispatchState) function1.invoke(motionEvent);
                }

                /* JADX WARN: Code duplicated, block: B:18:0x007e  */
                public void onTouchEvent(MotionEvent motionEvent) {
                    int viewStableId;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                    motionEvent.getPointerCoords(0, pointerCoords);
                    if (motionEvent.getActionMasked() == 0) {
                        Object objFindViewAtCoords = SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.findViewAtCoords(view, (int) pointerCoords.x, (int) pointerCoords.y);
                        if (objFindViewAtCoords instanceof View) {
                            View view2 = (View) objFindViewAtCoords;
                            ViewParent parent = view2.getParent();
                            if (parent == null || !ComposeChecker.isComposeUsed(view2.getContext()) || (!(parent instanceof AndroidComposeView) && !(parent instanceof ComposeView))) {
                                viewStableId = SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.getViewStableId(SessionReplayActivityLifecycleCallbacks.this.viewTouchHandler.getMaskedViewIfNeeded(view2, zIsMaskAllUserTouches));
                            } else {
                                Object composeSemanticsNode = SessionReplayActivityLifecycleCallbacks.this.semanticsNodeTouchHandler.getComposeSemanticsNode(view2, (int) pointerCoords.x, (int) pointerCoords.y);
                                if (composeSemanticsNode instanceof SemanticsNode) {
                                    viewStableId = SessionReplayActivityLifecycleCallbacks.this.semanticsNodeTouchHandler.getSemanticsNodeStableId((SemanticsNode) composeSemanticsNode);
                                } else {
                                    viewStableId = -1;
                                }
                            }
                        } else {
                            viewStableId = -1;
                        }
                        if (SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker != null || viewStableId == -1) {
                            if (viewStableId == -1) {
                                Log.d(SessionReplayActivityLifecycleCallbacks.TAG, "TOUCH LOST: Unable to find originating View.");
                                return;
                            }
                            return;
                        } else {
                            Log.d(SessionReplayActivityLifecycleCallbacks.TAG, "Adding Start Event");
                            SessionReplayActivityLifecycleCallbacks.this.currentTouchId = viewStableId;
                            SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = new TouchTracker(new RecordedTouchData(0, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                            return;
                        }
                    }
                    if (motionEvent.getActionMasked() == 2) {
                        if (SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker != null) {
                            Log.d(SessionReplayActivityLifecycleCallbacks.TAG, "Adding Move Event");
                            SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker.addMoveTouch(new RecordedTouchData(2, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                            return;
                        }
                        return;
                    }
                    if (motionEvent.getActionMasked() != 1 || SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker == null) {
                        return;
                    }
                    Log.d(SessionReplayActivityLifecycleCallbacks.TAG, "Adding End Event");
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker.addEndTouch(new RecordedTouchData(1, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis));
                    SessionReplayActivityLifecycleCallbacks.this.onTouchRecordedListener.onTouchRecorded(SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker);
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = null;
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchId = -1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getPixel(float f) {
        return f / this.density;
    }
}
