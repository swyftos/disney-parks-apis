package com.newrelic.agent.android.sessionReplay;

import android.app.Application;
import android.os.Handler;
import android.view.View;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.analytics.EventListener;
import com.newrelic.agent.android.analytics.EventManager;
import com.newrelic.agent.android.analytics.EventManagerImpl;
import com.newrelic.agent.android.background.ApplicationStateEvent;
import com.newrelic.agent.android.background.ApplicationStateListener;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener;
import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class SessionReplay implements OnFrameTakenListener, HarvestLifecycleAware, OnTouchRecordedListener, ApplicationStateListener, EventListener {
    private static final long SLIDING_WINDOW_MS = 15000;
    private static AgentConfiguration agentConfiguration;
    private static Application application;
    private static SessionReplayModeManager modeManager;
    private static SessionReplayProcessor processor;
    private static SessionReplayActivityLifecycleCallbacks sessionReplayActivityLifecycleCallbacks;
    private static ScheduledExecutorService slidingWindowExecutor;
    private static ScheduledFuture<?> slidingWindowTask;
    private static Handler uiThreadHandler;
    private static ViewDrawInterceptor viewDrawInterceptor;
    private SessionReplayFileManager fileManager;
    private final List<List<RRWebEvent>> frameBufferDuringHarvest = Collections.synchronizedList(new ArrayList());
    private final List<TouchTracker> touchBufferDuringHarvest = Collections.synchronizedList(new ArrayList());
    private static final SessionReplay instance = new SessionReplay();
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    private static boolean isFirstChunk = true;
    private static final AtomicBoolean takeFullSnapshot = new AtomicBoolean(true);
    private static final AtomicBoolean isHarvesting = new AtomicBoolean(false);

    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "SessionReplaySlidingWindow");
        thread.setDaemon(true);
        return thread;
    }

    public static /* synthetic */ void b() {
        View[] viewArr = (View[]) zk0.a.b().toArray(new View[0]);
        if (viewArr.length == 0) {
            return;
        }
        viewDrawInterceptor.Intercept(viewArr);
        sessionReplayActivityLifecycleCallbacks.setupTouchInterceptorForWindow(viewArr[0]);
    }

    public static void deInitialize() {
        if (application == null) {
            return;
        }
        unregisterCallbacks();
        Harvest.removeHarvestListener(instance);
        stopRecording();
        SessionReplayFileManager.shutdown();
        log.debug("Session replay deinitialized");
    }

    public static /* synthetic */ void e(View view, boolean z) {
        if (z) {
            viewDrawInterceptor.Intercept(new View[]{view});
        } else {
            viewDrawInterceptor.removeIntercept(new View[]{view});
        }
    }

    public static SessionReplayMode getCurrentMode() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null) {
            return null;
        }
        return sessionReplayModeManager.getCurrentMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleSlidingWindowTick() {
        try {
            log.debug("SessionReplay: Sliding window tick - forcing full snapshot and pruning old data");
            setTakeFullSnapshot(true);
            SessionReplayFileManager.pruneEventsOlderThan(SLIDING_WINDOW_MS);
        } catch (Exception e) {
            log.error("Error during sliding window tick", e);
        }
    }

    public static void initSessionReplay(SessionReplayMode sessionReplayMode) {
        SessionReplay sessionReplay = instance;
        viewDrawInterceptor = new ViewDrawInterceptor(sessionReplay, agentConfiguration);
        processor = new SessionReplayProcessor();
        sessionReplay.fileManager = new SessionReplayFileManager(processor);
        SessionReplayFileManager.initialize(application);
        if (sessionReplayMode == SessionReplayMode.ERROR) {
            EventManager eventManager = AnalyticsControllerImpl.getInstance().getEventManager();
            EventListener listener = ((EventManagerImpl) eventManager).getListener();
            if (listener instanceof CompositeEventListener) {
                ((CompositeEventListener) listener).setSessionReplayListener(sessionReplay);
            } else {
                CompositeEventListener compositeEventListener = new CompositeEventListener(sessionReplay);
                if (listener != eventManager) {
                    compositeEventListener.setUserListener(listener);
                }
                eventManager.setEventListener(compositeEventListener);
            }
        }
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_INIT);
        startRecording(sessionReplayMode);
        isFirstChunk = true;
        Objects.toString(sessionReplayMode);
    }

    public static void initialize(Application application2, Handler handler, AgentConfiguration agentConfiguration2, SessionReplayMode sessionReplayMode) {
        if (application2 == null || handler == null || sessionReplayMode == null) {
            return;
        }
        application = application2;
        uiThreadHandler = handler;
        agentConfiguration = agentConfiguration2;
        SessionReplayModeManager sessionReplayModeManager = SessionReplayModeManager.getInstance(agentConfiguration2.getSessionReplayConfiguration());
        modeManager = sessionReplayModeManager;
        sessionReplayModeManager.transitionTo(sessionReplayMode, "Initialization");
        sessionReplayActivityLifecycleCallbacks = new SessionReplayActivityLifecycleCallbacks(instance, application2, modeManager);
        registerCallbacks();
    }

    public static boolean isReplayRecording() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null && sessionReplayModeManager.getCurrentMode() == SessionReplayMode.OFF) {
            return false;
        }
        return modeManager.isRecording();
    }

    public static void onError() {
        log.debug("SessionReplay: Error detected, checking if mode switch needed");
        switchModeOnError();
    }

    public static boolean pauseReplay() {
        if (!modeManager.transitionTo(SessionReplayMode.OFF, "APIPauseReplay")) {
            return false;
        }
        stopSlidingWindowTimer();
        stopRecording();
        return true;
    }

    private static void registerCallbacks() {
        application.registerActivityLifecycleCallbacks(sessionReplayActivityLifecycleCallbacks);
    }

    public static void setTakeFullSnapshot(boolean z) {
        takeFullSnapshot.set(z);
        log.debug("SessionReplay: takeFullSnapshot set to " + z);
    }

    public static boolean shouldTakeFullSnapshot() {
        return takeFullSnapshot.get();
    }

    public static void startRecording(SessionReplayMode sessionReplayMode) {
        log.debug("Starting SessionReplay recording with mode: " + sessionReplayMode);
        Harvest.addHarvestListener(instance);
        takeFullSnapshot.set(true);
        if (sessionReplayMode == SessionReplayMode.ERROR) {
            startSlidingWindowTimer();
        }
        uiThreadHandler.post(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.i
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplay.b();
            }
        });
        zk0.a.a().add(new zk0.e() { // from class: com.newrelic.agent.android.sessionReplay.j
            public final void a(View view, boolean z) {
                SessionReplay.e(view, z);
            }
        });
    }

    private static void startSlidingWindowTimer() {
        if (slidingWindowExecutor == null) {
            slidingWindowExecutor = Executors.newScheduledThreadPool(1, new ThreadFactory() { // from class: com.newrelic.agent.android.sessionReplay.g
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return SessionReplay.a(runnable);
                }
            });
        }
        ScheduledFuture<?> scheduledFuture = slidingWindowTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        slidingWindowTask = slidingWindowExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.h
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplay.handleSlidingWindowTick();
            }
        }, SLIDING_WINDOW_MS, SLIDING_WINDOW_MS, TimeUnit.MILLISECONDS);
        log.debug("SessionReplay: Sliding window timer started (15 second intervals)");
    }

    public static void stopRecording() {
        if (viewDrawInterceptor != null) {
            uiThreadHandler.post(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.k
                @Override // java.lang.Runnable
                public final void run() {
                    SessionReplay.viewDrawInterceptor.stopIntercept();
                }
            });
        }
        zk0.a.a().clear();
    }

    private static void stopSlidingWindowTimer() {
        ScheduledFuture<?> scheduledFuture = slidingWindowTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            slidingWindowTask = null;
            log.debug("SessionReplay: Sliding window timer stopped");
        }
    }

    public static boolean switchModeOnError() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null || sessionReplayModeManager.getCurrentMode() != SessionReplayMode.ERROR || !modeManager.transitionTo(SessionReplayMode.FULL, "ErrorDetected")) {
            return false;
        }
        stopSlidingWindowTimer();
        setTakeFullSnapshot(true);
        return true;
    }

    public static boolean transitionToMode(SessionReplayMode sessionReplayMode, String str) {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null) {
            log.warn("SessionReplay: transitionToMode called but SessionReplay not initialized");
            return false;
        }
        if (sessionReplayModeManager.getCurrentMode() == SessionReplayMode.ERROR && sessionReplayMode == SessionReplayMode.FULL) {
            stopSlidingWindowTimer();
            setTakeFullSnapshot(true);
        }
        return modeManager.transitionTo(sessionReplayMode, str);
    }

    private static void unregisterCallbacks() {
        application.unregisterActivityLifecycleCallbacks(sessionReplayActivityLifecycleCallbacks);
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationBackgrounded(ApplicationStateEvent applicationStateEvent) {
        log.debug("Deleting session replay working file on application backgrounded");
        SessionReplayFileManager sessionReplayFileManager = this.fileManager;
        if (sessionReplayFileManager != null) {
            sessionReplayFileManager.clearWorkingFile();
        }
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationForegrounded(ApplicationStateEvent applicationStateEvent) {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventAdded(AnalyticsEvent analyticsEvent) {
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventEvicted(AnalyticsEvent analyticsEvent) {
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventFlush() {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventOverflow(AnalyticsEvent analyticsEvent) {
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueSizeExceeded(int i) {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueTimeExceeded(int i) {
    }

    @Override // com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener
    public void onFrameTaken(SessionReplayFrame sessionReplayFrame) {
        SessionReplayProcessor sessionReplayProcessor = processor;
        ArrayList arrayList = new ArrayList(q4.f.a(sessionReplayFrame));
        AtomicBoolean atomicBoolean = takeFullSnapshot;
        List<RRWebEvent> listProcessFrames = sessionReplayProcessor.processFrames(arrayList, atomicBoolean.get());
        if (isHarvesting.get()) {
            log.debug("Frame received during harvest, buffering for later write");
            this.frameBufferDuringHarvest.add(listProcessFrames);
        } else {
            SessionReplayFileManager sessionReplayFileManager = this.fileManager;
            if (sessionReplayFileManager != null) {
                sessionReplayFileManager.addFrameToFile(listProcessFrames);
            }
        }
        atomicBoolean.set(false);
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null || sessionReplayModeManager.getCurrentMode() == SessionReplayMode.ERROR) {
            log.debug("SessionReplay: Skipping harvest - in Error mode (buffered data not ready)");
            return;
        }
        AgentLog agentLog = log;
        agentLog.debug("Harvest started, reading frames and touch data from file as JSON array");
        JsonArray eventsAsJsonArray = SessionReplayFileManager.readEventsAsJsonArray();
        if (eventsAsJsonArray.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (!eventsAsJsonArray.isEmpty()) {
                JsonObject asJsonObject = eventsAsJsonArray.get(0).getAsJsonObject();
                if (asJsonObject.has(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE)) {
                    long asLong = asJsonObject.get(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE).getAsLong();
                    if (asLong > 0) {
                        jCurrentTimeMillis = asLong;
                    }
                }
            }
            agentLog.debug("Using first event timestamp from file: " + jCurrentTimeMillis);
        } catch (Exception unused) {
            log.warn("Failed to extract first event timestamp");
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            if (!eventsAsJsonArray.isEmpty()) {
                JsonObject asJsonObject2 = eventsAsJsonArray.get(eventsAsJsonArray.size() - 1).getAsJsonObject();
                if (asJsonObject2.has(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE)) {
                    long asLong2 = asJsonObject2.get(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE).getAsLong();
                    if (asLong2 > 0) {
                        jCurrentTimeMillis2 = asLong2;
                    }
                }
            }
            log.debug("Using last event timestamp from file: " + jCurrentTimeMillis2);
        } catch (Exception unused2) {
            log.warn("Failed to extract last event timestamp, using current time");
        }
        map.put(Constants.SessionReplay.FIRST_TIMESTAMP, Long.valueOf(jCurrentTimeMillis));
        map.put(Constants.SessionReplay.LAST_TIMESTAMP, Long.valueOf(jCurrentTimeMillis2));
        map.put(Constants.SessionReplay.IS_FIRST_CHUNK, Boolean.valueOf(isFirstChunk));
        SessionReplayReporter.reportSessionReplayData(new Gson().toJson((JsonElement) eventsAsJsonArray).getBytes(), map);
        this.fileManager.clearWorkingFileWhileRunningSession();
        isFirstChunk = false;
        takeFullSnapshot.set(true);
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestComplete() {
        isHarvesting.set(false);
        AgentLog agentLog = log;
        agentLog.debug("SessionReplay: Harvest completed, resuming frame and touch writes");
        if (!this.frameBufferDuringHarvest.isEmpty()) {
            agentLog.debug("Flushing " + this.frameBufferDuringHarvest.size() + " buffered frames to file after harvest");
            for (List<RRWebEvent> list : this.frameBufferDuringHarvest) {
                SessionReplayFileManager sessionReplayFileManager = this.fileManager;
                if (sessionReplayFileManager != null) {
                    sessionReplayFileManager.addFrameToFile(list);
                }
            }
            this.frameBufferDuringHarvest.clear();
        }
        if (this.touchBufferDuringHarvest.isEmpty()) {
            return;
        }
        log.debug("Flushing " + this.touchBufferDuringHarvest.size() + " buffered touch data to file after harvest");
        for (TouchTracker touchTracker : this.touchBufferDuringHarvest) {
            SessionReplayFileManager sessionReplayFileManager2 = this.fileManager;
            if (sessionReplayFileManager2 != null) {
                sessionReplayFileManager2.addTouchToFile(touchTracker);
            }
        }
        this.touchBufferDuringHarvest.clear();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStart() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null || sessionReplayModeManager.getCurrentMode() != SessionReplayMode.FULL) {
            return;
        }
        isHarvesting.set(true);
        log.debug("SessionReplay: Harvest started, pausing frame writes");
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onShutdown() {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onStart(EventManager eventManager) {
    }

    @Override // com.newrelic.agent.android.sessionReplay.OnTouchRecordedListener
    public void onTouchRecorded(TouchTracker touchTracker) {
        if (isHarvesting.get()) {
            log.debug("Touch data received during harvest, buffering for later write");
            this.touchBufferDuringHarvest.add(touchTracker);
        } else {
            SessionReplayFileManager sessionReplayFileManager = this.fileManager;
            if (sessionReplayFileManager != null) {
                sessionReplayFileManager.addTouchToFile(touchTracker);
            }
        }
    }
}
