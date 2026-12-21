package com.newrelic.agent.android.sessionReplay;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.models.RecordedTouchData;
import curtains.Curtains;
import curtains.DispatchState;
import curtains.OnRootViewsChangedListener;
import curtains.TouchEventInterceptor;
import curtains.internal.WindowCallbackWrapper;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "SessionReplayActivityLifecycleCallbacks";
    private final float density;
    private final OnTouchRecordedListener onTouchRecordedListener;
    private int currentTouchId = -1;
    private TouchTracker currentTouchTracker = null;
    SessionReplayConfiguration sessionReplayConfiguration = AgentConfiguration.getInstance().getSessionReplayConfiguration();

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
        activity.getClass();
        Curtains.getOnRootViewsChangedListeners().add(new OnRootViewsChangedListener() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayActivityLifecycleCallbacks$$ExternalSyntheticLambda0
            public final void onRootViewsChanged(View view, boolean z) {
                this.f$0.setupTouchInterceptorForWindow(view);
            }
        });
    }

    public void setupTouchInterceptorForWindow(final View view) {
        final boolean zIsMaskAllUserTouches = this.sessionReplayConfiguration.isMaskAllUserTouches();
        if (Windows.getWindowType(view) == Windows.WindowType.POPUP_WINDOW) {
            return;
        }
        Window phoneWindowForView = Windows.getPhoneWindowForView(view);
        if (phoneWindowForView == null) {
            view.getClass();
        } else {
            WindowCallbackWrapper.Companion.getListeners(phoneWindowForView).getTouchEventInterceptors().add(new TouchEventInterceptor() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayActivityLifecycleCallbacks.1
                public DispatchState intercept(MotionEvent motionEvent, Function1<? super MotionEvent, ? extends DispatchState> function1) {
                    onTouchEvent(motionEvent);
                    return (DispatchState) function1.invoke(motionEvent);
                }

                public void onTouchEvent(MotionEvent motionEvent) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                    motionEvent.getPointerCoords(0, pointerCoords);
                    if (motionEvent.getActionMasked() == 0) {
                        int stableId = SessionReplayActivityLifecycleCallbacks.this.getStableId(SessionReplayActivityLifecycleCallbacks.this.getMaskedViewIfNeeded(SessionReplayActivityLifecycleCallbacks.this.findViewAtCoords(view, (int) pointerCoords.x, (int) pointerCoords.y), zIsMaskAllUserTouches));
                        if (SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker != null || stableId == -1) {
                            return;
                        }
                        SessionReplayActivityLifecycleCallbacks.this.currentTouchId = stableId;
                        RecordedTouchData recordedTouchData = new RecordedTouchData(0, SessionReplayActivityLifecycleCallbacks.this.currentTouchId, SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.x), SessionReplayActivityLifecycleCallbacks.this.getPixel(pointerCoords.y), jCurrentTimeMillis);
                        SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = new TouchTracker(recordedTouchData);
                        return;
                    }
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
                    SessionReplayActivityLifecycleCallbacks.this.onTouchRecordedListener.onTouchRecorded(SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker);
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchTracker = null;
                    SessionReplayActivityLifecycleCallbacks.this.currentTouchId = -1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getStableId(View view) {
        if (view == null) {
            return -1;
        }
        Integer numValueOf = (Integer) view.getTag(-876067254);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            view.setTag(-876067254, numValueOf);
        }
        return numValueOf.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View findViewAtCoords(View view, int i, int i2) {
        if (view == null || !isViewContainsPoint(view, i, i2)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewFindViewAtCoords = findViewAtCoords(viewGroup.getChildAt(childCount), i, i2);
                if (viewFindViewAtCoords != null) {
                    return viewFindViewAtCoords;
                }
            }
        }
        return view;
    }

    private boolean isViewContainsPoint(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i >= i3 && i <= view.getWidth() + i3 && i2 >= i4 && i2 <= view.getHeight() + i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getPixel(float f) {
        return f / this.density;
    }

    protected View getMaskedViewIfNeeded(View view, boolean z) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag();
        Object tag2 = view.getTag(R.id.newrelic_privacy);
        boolean z2 = true;
        boolean z3 = "nr-unmask".equals(tag) || "nr-unmask".equals(tag2) || (view.getTag() != null && this.sessionReplayConfiguration.shouldUnmaskViewTag(view.getTag().toString())) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), view);
        if (!"nr-mask".equals(tag) && !"nr-mask".equals(tag2) && ((view.getTag() == null || !this.sessionReplayConfiguration.shouldMaskViewTag(view.getTag().toString())) && !checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), view))) {
            z2 = false;
        }
        if ((!z || z3) && (z || !z2)) {
            return view;
        }
        return null;
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, View view) {
        for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }
}
