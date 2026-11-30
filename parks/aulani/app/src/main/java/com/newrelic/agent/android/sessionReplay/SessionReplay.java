package com.newrelic.agent.android.sessionReplay;

import android.app.Application;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.background.ApplicationStateEvent;
import com.newrelic.agent.android.background.ApplicationStateListener;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebIncrementalEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebFullSnapshotEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebMetaEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouch;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.com.google.gson.Gson;
import curtains.Curtains;
import curtains.OnRootViewsChangedListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class SessionReplay implements OnFrameTakenListener, HarvestLifecycleAware, OnTouchRecordedListener, ApplicationStateListener {
    private static Application application;
    private static SessionReplayProcessor processor;
    private static SessionReplayActivityLifecycleCallbacks sessionReplayActivityLifecycleCallbacks;
    private static Handler uiThreadHandler;
    private static ViewDrawInterceptor viewDrawInterceptor;
    private SessionReplayFileManager fileManager;
    private static final SessionReplay instance = new SessionReplay();
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    private static boolean isFirstChunk = true;
    private static final AtomicBoolean takeFullSnapshot = new AtomicBoolean(true);
    private final List<TouchTracker> touchTrackers = new ArrayList();
    private final List<SessionReplayFrame> rawFrames = Collections.synchronizedList(new ArrayList());
    private final List<RRWebEvent> rrWebEvents = Collections.synchronizedList(new ArrayList());

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationForegrounded(ApplicationStateEvent applicationStateEvent) {
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStart() {
    }

    public static void setTakeFullSnapshot(boolean z) {
        takeFullSnapshot.set(z);
        log.debug("SessionReplay: takeFullSnapshot set to " + z);
    }

    public static boolean shouldTakeFullSnapshot() {
        return takeFullSnapshot.get();
    }

    public static void initialize(Application application2, Handler handler, AgentConfiguration agentConfiguration) {
        if (application2 == null) {
            Log.e("SessionReplay", "Cannot initialize with null application");
            return;
        }
        if (handler == null) {
            Log.e("SessionReplay", "Cannot initialize with null UI thread handler");
            return;
        }
        application = application2;
        uiThreadHandler = handler;
        SessionReplay sessionReplay = instance;
        sessionReplayActivityLifecycleCallbacks = new SessionReplayActivityLifecycleCallbacks(sessionReplay, application2);
        viewDrawInterceptor = new ViewDrawInterceptor(sessionReplay, agentConfiguration);
        processor = new SessionReplayProcessor();
        sessionReplay.fileManager = new SessionReplayFileManager(processor);
        SessionReplayFileManager.initialize(application2);
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_INIT);
        registerCallbacks();
        startRecording();
        isFirstChunk = true;
        Log.d("SessionReplay", "Session replay initialized successfully");
    }

    public static void deInitialize() {
        if (application == null) {
            return;
        }
        unregisterCallbacks();
        stopRecording();
        SessionReplay sessionReplay = instance;
        sessionReplay.rawFrames.clear();
        sessionReplay.rrWebEvents.clear();
        sessionReplay.touchTrackers.clear();
        SessionReplayFileManager.shutdown();
        log.debug("Session replay deinitialized");
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        log.debug("Harvest started, processing frames and touch data");
        if (this.rawFrames.isEmpty() && this.touchTrackers.isEmpty()) {
            Log.d("SessionReplay", "No frames or touch data to process.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<TouchTracker> it = this.touchTrackers.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().processTouchData());
        }
        this.rrWebEvents.addAll(arrayList);
        this.rrWebEvents.sort(new Comparator() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplay$$ExternalSyntheticLambda3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.f$0.m626x7ced6144((RRWebEvent) obj, (RRWebEvent) obj2);
            }
        });
        String json = new Gson().toJson(this.rrWebEvents);
        HashMap map = new HashMap();
        if (!this.rawFrames.isEmpty()) {
            map.put(Constants.SessionReplay.FIRST_TIMESTAMP, Long.valueOf(this.rawFrames.get(0).timestamp));
        } else {
            map.put(Constants.SessionReplay.FIRST_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
            Log.w("SessionReplay", "No frames available, using current time as FIRST_TIMESTAMP");
        }
        map.put(Constants.SessionReplay.LAST_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
        map.put(Constants.SessionReplay.IS_FIRST_CHUNK, Boolean.valueOf(isFirstChunk));
        SessionReplayReporter.reportSessionReplayData(json.getBytes(), map);
        this.rrWebEvents.clear();
        this.rawFrames.clear();
        this.touchTrackers.clear();
        this.fileManager.clearWorkingFileWhileRunningSession();
        isFirstChunk = false;
        takeFullSnapshot.set(true);
    }

    /* JADX INFO: renamed from: lambda$onHarvest$0$com-newrelic-agent-android-sessionReplay-SessionReplay, reason: not valid java name */
    /* synthetic */ int m626x7ced6144(RRWebEvent rRWebEvent, RRWebEvent rRWebEvent2) {
        return Long.compare(getEventTimestamp(rRWebEvent), getEventTimestamp(rRWebEvent2));
    }

    private long getEventTimestamp(RRWebEvent rRWebEvent) {
        if (rRWebEvent instanceof RRWebFullSnapshotEvent) {
            return ((RRWebFullSnapshotEvent) rRWebEvent).timestamp;
        }
        if (rRWebEvent instanceof RRWebMetaEvent) {
            return ((RRWebMetaEvent) rRWebEvent).timestamp;
        }
        if (rRWebEvent instanceof RRWebTouch) {
            return ((RRWebTouch) rRWebEvent).timestamp;
        }
        if (rRWebEvent instanceof RRWebIncrementalEvent) {
            return ((RRWebIncrementalEvent) rRWebEvent).timestamp;
        }
        return 0L;
    }

    private static void registerCallbacks() {
        application.registerActivityLifecycleCallbacks(sessionReplayActivityLifecycleCallbacks);
    }

    private static void unregisterCallbacks() {
        application.unregisterActivityLifecycleCallbacks(sessionReplayActivityLifecycleCallbacks);
    }

    public static void startRecording() {
        Harvest.addHarvestListener(instance);
        takeFullSnapshot.set(true);
        uiThreadHandler.post(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplay$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplay.lambda$startRecording$1();
            }
        });
        Curtains.getOnRootViewsChangedListeners().add(new OnRootViewsChangedListener() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplay$$ExternalSyntheticLambda2
            public final void onRootViewsChanged(View view, boolean z) {
                SessionReplay.lambda$startRecording$2(view, z);
            }
        });
    }

    static /* synthetic */ void lambda$startRecording$1() {
        View[] viewArr = (View[]) Curtains.getRootViews().toArray(new View[0]);
        if (viewArr == null || viewArr.length == 0) {
            Log.w("SessionReplay", "No root views available, skipping initial recording setup");
        } else {
            viewDrawInterceptor.Intercept(viewArr);
            sessionReplayActivityLifecycleCallbacks.setupTouchInterceptorForWindow(viewArr[0]);
        }
    }

    static /* synthetic */ void lambda$startRecording$2(View view, boolean z) {
        if (z) {
            viewDrawInterceptor.Intercept(new View[]{view});
        } else {
            viewDrawInterceptor.removeIntercept(new View[]{view});
        }
    }

    public static void stopRecording() {
        Harvest.removeHarvestListener(instance);
        uiThreadHandler.post(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplay$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplay.viewDrawInterceptor.stopIntercept();
            }
        });
    }

    @Override // com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener
    public void onFrameTaken(SessionReplayFrame sessionReplayFrame) {
        this.rawFrames.add(sessionReplayFrame);
        SessionReplayProcessor sessionReplayProcessor = processor;
        ArrayList arrayList = new ArrayList(List.of(sessionReplayFrame));
        AtomicBoolean atomicBoolean = takeFullSnapshot;
        List<RRWebEvent> listProcessFrames = sessionReplayProcessor.processFrames(arrayList, atomicBoolean.get());
        this.rrWebEvents.addAll(listProcessFrames);
        SessionReplayFileManager sessionReplayFileManager = this.fileManager;
        if (sessionReplayFileManager != null) {
            sessionReplayFileManager.addFrameToFile(listProcessFrames);
        }
        atomicBoolean.set(false);
    }

    @Override // com.newrelic.agent.android.sessionReplay.OnTouchRecordedListener
    public void onTouchRecorded(TouchTracker touchTracker) {
        this.touchTrackers.add(touchTracker);
        SessionReplayFileManager sessionReplayFileManager = this.fileManager;
        if (sessionReplayFileManager != null) {
            sessionReplayFileManager.addTouchToFile(touchTracker);
        }
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationBackgrounded(ApplicationStateEvent applicationStateEvent) {
        log.debug("Deleting session replay working file on application backgrounded");
        SessionReplayFileManager sessionReplayFileManager = this.fileManager;
        if (sessionReplayFileManager != null) {
            sessionReplayFileManager.clearWorkingFile();
        }
    }
}
