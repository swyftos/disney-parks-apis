package com.newrelic.agent.android.sessionReplay;

import android.app.Application;
import android.os.Handler;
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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
    private final List<TouchTracker> touchTrackers = new ArrayList();
    private final ArrayList<SessionReplayFrame> rawFrames = new ArrayList<>();
    private final List<RRWebEvent> rrWebEvents = new ArrayList();

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationForegrounded(ApplicationStateEvent applicationStateEvent) {
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStart() {
    }

    public static void initialize(Application application2, Handler handler, AgentConfiguration agentConfiguration) {
        if (application2 == null || handler == null) {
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
                SessionReplay sessionReplay = this.f$0;
                return Long.compare(sessionReplay.getEventTimestamp((RRWebEvent) obj), sessionReplay.getEventTimestamp((RRWebEvent) obj2));
            }
        });
        String json = new Gson().toJson(this.rrWebEvents);
        HashMap map = new HashMap();
        map.put(Constants.SessionReplay.FIRST_TIMESTAMP, Long.valueOf(this.rawFrames.get(0).timestamp));
        map.put(Constants.SessionReplay.LAST_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
        map.put(Constants.SessionReplay.IS_FIRST_CHUNK, Boolean.valueOf(isFirstChunk));
        SessionReplayReporter.reportSessionReplayData(json.getBytes(), map);
        this.rrWebEvents.clear();
        this.rawFrames.clear();
        this.touchTrackers.clear();
        this.fileManager.clearWorkingFileWhileRunningSession();
        isFirstChunk = false;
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
        uiThreadHandler.post(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplay$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplay.$r8$lambda$gwgTxRV0quDmgk9fdAfu8I0yc9U();
            }
        });
        Curtains.getOnRootViewsChangedListeners().add(new OnRootViewsChangedListener() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplay$$ExternalSyntheticLambda2
            public final void onRootViewsChanged(View view, boolean z) {
                SessionReplay.$r8$lambda$QXpnfLau0nsDKhfUHiRLJVEm8ig(view, z);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$gwgTxRV0quDmgk9fdAfu8I0yc9U() {
        View[] viewArr = (View[]) Curtains.getRootViews().toArray(new View[0]);
        viewDrawInterceptor.Intercept(viewArr);
        sessionReplayActivityLifecycleCallbacks.setupTouchInterceptorForWindow(viewArr[0]);
    }

    public static /* synthetic */ void $r8$lambda$QXpnfLau0nsDKhfUHiRLJVEm8ig(View view, boolean z) {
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
        List<RRWebEvent> listProcessFrames = processor.processFrames(new ArrayList(List.of(sessionReplayFrame)));
        this.rrWebEvents.addAll(listProcessFrames);
        SessionReplayFileManager sessionReplayFileManager = this.fileManager;
        if (sessionReplayFileManager != null) {
            sessionReplayFileManager.addFrameToFile(listProcessFrames);
        }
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
