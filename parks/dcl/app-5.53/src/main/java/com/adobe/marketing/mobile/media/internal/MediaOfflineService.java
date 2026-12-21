package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaOfflineService implements MediaHitProcessor {
    private static final String FLUSH_TIMER = "MediaOfflineServiceFlushTimer";
    private static final int FLUSH_TIMER_INTERVAL_MS = 60000;
    private static final int HTTP_MULTIPLE_CHOICES = 300;
    private static final int HTTP_OK = 200;
    private static final int HTTP_TIMEOUT_SEC = 5;
    private static final String LOG_TAG = "MediaOfflineService";
    private String currentReportingSession;
    private final MediaSessionCreatedDispatcher dispatcher;
    private Timer flushTimer;
    private boolean isReportingSession;
    private final MediaDBService mediaDBService;
    private final MediaState mediaState;
    private final MediaSessionIDManager mediasessionIDManager;
    private final Object mutex;

    MediaOfflineService(MediaState mediaState, MediaSessionCreatedDispatcher mediaSessionCreatedDispatcher) {
        this(new MediaDBServiceImpl(), mediaState, mediaSessionCreatedDispatcher, true);
    }

    MediaOfflineService(MediaDBService mediaDBService, MediaState mediaState, MediaSessionCreatedDispatcher mediaSessionCreatedDispatcher, boolean z) {
        this.mediaDBService = mediaDBService;
        this.mediaState = mediaState;
        this.dispatcher = mediaSessionCreatedDispatcher;
        this.mediasessionIDManager = new MediaSessionIDManager(mediaDBService.getSessionIDs());
        this.isReportingSession = false;
        this.currentReportingSession = null;
        this.mutex = new Object();
        if (z) {
            startFlushTimer();
        }
    }

    void destroy() {
        stopFlushTimer();
    }

    void startFlushTimer() {
        synchronized (this.mutex) {
            try {
                TimerTask timerTask = new TimerTask() { // from class: com.adobe.marketing.mobile.media.internal.MediaOfflineService.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        MediaOfflineService.this.reportCompletedSessions();
                    }
                };
                Timer timer = new Timer(FLUSH_TIMER);
                this.flushTimer = timer;
                timer.scheduleAtFixedRate(timerTask, 0L, 60000L);
            } catch (Exception e) {
                Log.error("Media", LOG_TAG, "startFlushTimer - Error starting timer %s", e.getMessage());
            }
        }
    }

    void stopFlushTimer() {
        synchronized (this.mutex) {
            try {
                Timer timer = this.flushTimer;
                if (timer != null) {
                    timer.cancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyMobileStateChanges() {
        synchronized (this.mutex) {
            try {
                if (this.mediaState.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
                    Log.trace("Media", LOG_TAG, "notifyMobileStateChanges - Privacy set to opt_out, clearing persisted media sessions", new Object[0]);
                    abortAllSessions();
                } else {
                    reportCompletedSessionsAsync();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void abortAllSessions() {
        this.mediasessionIDManager.clear();
        this.mediaDBService.deleteAllHits();
        this.isReportingSession = false;
    }

    public void reset() {
        Log.trace("Media", LOG_TAG, "reset - Aborting persisted media sessions", new Object[0]);
        synchronized (this.mutex) {
            abortAllSessions();
        }
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaHitProcessor
    public String startSession() {
        synchronized (this.mutex) {
            try {
                if (this.mediaState.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
                    return null;
                }
                String strStartActiveSession = this.mediasessionIDManager.startActiveSession();
                Log.trace("Media", LOG_TAG, "startSession - Session (%s) started successfully.", strStartActiveSession);
                return strStartActiveSession;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaHitProcessor
    public void processHit(String str, MediaHit mediaHit) {
        synchronized (this.mutex) {
            try {
                if (str == null) {
                    Log.trace("Media", LOG_TAG, "processHit - Session id is null", new Object[0]);
                    return;
                }
                if (mediaHit == null) {
                    Log.trace("Media", LOG_TAG, "processHit - Session (%s) hit is null.", str);
                    return;
                }
                if (this.mediasessionIDManager.isSessionActive(str)) {
                    Log.trace("Media", LOG_TAG, "processHit - Session (%s) Queueing hit %s.", str, mediaHit.getEventType());
                    this.mediaDBService.persistHit(str, mediaHit);
                } else {
                    Log.trace("Media", LOG_TAG, "processHit - Session (%s) missing in store.", str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaHitProcessor
    public void endSession(String str) {
        synchronized (this.mutex) {
            try {
                if (str == null) {
                    Log.trace("Media", LOG_TAG, "endSession - Session id is null", new Object[0]);
                    return;
                }
                if (this.mediasessionIDManager.isSessionActive(str)) {
                    this.mediasessionIDManager.updateSessionState(str, MediaSessionIDManager.MediaSessionState.Complete);
                    Log.trace("Media", LOG_TAG, "endSession - Session (%s) ended.", str);
                    reportCompletedSessionsAsync();
                } else {
                    Log.trace("Media", LOG_TAG, "endSession - Session (%s) missing in store.", str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void addTask(TimerTask timerTask) {
        try {
            this.flushTimer.schedule(timerTask, 0L);
        } catch (Exception e) {
            Log.warning("Media", LOG_TAG, "addTask - Failed with exception " + e.getMessage(), new Object[0]);
        }
    }

    synchronized void reportCompletedSessionsAsync() {
        addTask(new TimerTask() { // from class: com.adobe.marketing.mobile.media.internal.MediaOfflineService.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                MediaOfflineService.this.reportCompletedSessions();
            }
        });
    }

    boolean reportCompletedSessions() {
        synchronized (this.mutex) {
            try {
                if (this.isReportingSession) {
                    Log.trace("Media", LOG_TAG, "ReportCompletedSessions - Exiting as we are currently sending session report.", new Object[0]);
                    return false;
                }
                String sessionToReport = this.mediasessionIDManager.getSessionToReport();
                if (sessionToReport == null) {
                    Log.trace("Media", LOG_TAG, "ReportCompletedSessions - Exiting as we have no pending sessions to report.", new Object[0]);
                    return false;
                }
                if (!MediaReportHelper.isReadyToSendHit(ServiceProvider.getInstance().getDeviceInfoService(), this.mediaState)) {
                    return false;
                }
                Log.trace("Media", LOG_TAG, "ReportCompletedSessions - Reporting Session %s.", sessionToReport);
                List<MediaHit> hits = this.mediaDBService.getHits(sessionToReport);
                String trackingURL = MediaReportHelper.getTrackingURL(this.mediaState.getMediaCollectionServer());
                String strGenerateDownloadReport = MediaReportHelper.generateDownloadReport(this.mediaState, hits);
                if (strGenerateDownloadReport != null && strGenerateDownloadReport.length() != 0) {
                    if (trackingURL != null && trackingURL.length() != 0) {
                        this.isReportingSession = true;
                        this.currentReportingSession = sessionToReport;
                        HashMap map = new HashMap();
                        map.put("Content-Type", NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION);
                        ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(trackingURL, HttpMethod.POST, strGenerateDownloadReport.getBytes(), map, 5, 5), new NetworkCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaOfflineService$$ExternalSyntheticLambda0
                            @Override // com.adobe.marketing.mobile.services.NetworkCallback
                            public final void call(HttpConnecting httpConnecting) {
                                MediaOfflineService.$r8$lambda$hf7DAW_C5Rj1ID5jaGyHgT6EuTE(this.f$0, httpConnecting);
                            }
                        });
                        return true;
                    }
                    Log.warning("Media", LOG_TAG, "ReportCompletedSessions - Could not generate url for reporting downloaded content report for session %s", sessionToReport);
                    return false;
                }
                Log.warning("Media", LOG_TAG, "ReportCompletedSessions - Could not generate downloaded content report from persisted hits for session %s. Clearing persisted pings.", sessionToReport);
                this.mediasessionIDManager.updateSessionState(sessionToReport, MediaSessionIDManager.MediaSessionState.Invalid);
                if (this.mediasessionIDManager.shouldClearSession(sessionToReport)) {
                    this.mediaDBService.deleteHits(sessionToReport);
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$hf7DAW_C5Rj1ID5jaGyHgT6EuTE(MediaOfflineService mediaOfflineService, HttpConnecting httpConnecting) {
        boolean z;
        MediaSessionIDManager.MediaSessionState mediaSessionState;
        synchronized (mediaOfflineService.mutex) {
            try {
                if (httpConnecting == null) {
                    Log.debug("Media", LOG_TAG, "ReportCompletedSessions - Http request error, connection was null", new Object[0]);
                    z = false;
                } else {
                    int responseCode = httpConnecting.getResponseCode();
                    Log.trace("Media", LOG_TAG, "ReportCompletedSessions - Http request completed for session %s with status code %s.", mediaOfflineService.currentReportingSession, Integer.valueOf(responseCode));
                    z = responseCode >= 200 && responseCode < 300;
                    if (z) {
                        mediaSessionState = MediaSessionIDManager.MediaSessionState.Reported;
                    } else {
                        mediaSessionState = MediaSessionIDManager.MediaSessionState.Failed;
                    }
                    mediaOfflineService.mediasessionIDManager.updateSessionState(mediaOfflineService.currentReportingSession, mediaSessionState);
                    if (mediaOfflineService.mediasessionIDManager.shouldClearSession(mediaOfflineService.currentReportingSession)) {
                        Log.trace("Media", LOG_TAG, "ReportCompletedSessions - Clearing persisted pings for session %s.", mediaOfflineService.currentReportingSession);
                        mediaOfflineService.mediaDBService.deleteHits(mediaOfflineService.currentReportingSession);
                    }
                }
                mediaOfflineService.isReportingSession = false;
                mediaOfflineService.currentReportingSession = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (httpConnecting != null) {
            httpConnecting.close();
        }
        if (z) {
            mediaOfflineService.reportCompletedSessionsAsync();
        }
    }
}
