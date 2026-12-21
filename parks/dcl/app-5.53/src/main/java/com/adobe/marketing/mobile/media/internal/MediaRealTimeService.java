package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaRealTimeService implements MediaHitProcessor {
    private static final String LOG_TAG = "MediaRealTimeService";
    private static final String TICK_TIMER = "MediaRealTimeServiceTickTimer";
    private static final int TICK_TIMER_INTERVAL_MS = 250;
    private final MediaSessionCreatedDispatcher dispatcher;
    private final MediaState mediaState;
    private Timer tickTimer;
    private final Object mutex = new Object();
    private boolean timerActive = false;
    private final Map<String, MediaSession> sessionsMap = new HashMap();

    MediaRealTimeService(MediaState mediaState, MediaSessionCreatedDispatcher mediaSessionCreatedDispatcher) {
        this.mediaState = mediaState;
        this.dispatcher = mediaSessionCreatedDispatcher;
        startTickTimer();
    }

    public void notifyMobileStateChanges() {
        synchronized (this.mutex) {
            try {
                if (this.mediaState.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
                    Log.trace("Media", LOG_TAG, "notifyMobileStateChanges - Privacy switched to opt_out, aborting existing sessions", new Object[0]);
                    abortAllSessions();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void reset() {
        Log.trace("Media", LOG_TAG, "reset - Aborting all existing sessions", new Object[0]);
        abortAllSessions();
    }

    protected void startTickTimer() {
        if (this.timerActive) {
            Log.trace("Media", LOG_TAG, "startTickTimer - TickTimer is already active and running.", new Object[0]);
            return;
        }
        try {
            TimerTask timerTask = new TimerTask() { // from class: com.adobe.marketing.mobile.media.internal.MediaRealTimeService.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    MediaRealTimeService.this.processSession();
                }
            };
            Timer timer = new Timer(TICK_TIMER);
            this.tickTimer = timer;
            timer.scheduleAtFixedRate(timerTask, 0L, 250L);
            this.timerActive = true;
        } catch (Exception e) {
            Log.error("Media", LOG_TAG, "startTickTimer - Error starting timer %s", e.getMessage());
        }
    }

    protected void stopTickTimer() {
        Timer timer = this.tickTimer;
        if (timer != null) {
            timer.cancel();
            this.timerActive = false;
        }
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaHitProcessor
    public String startSession() {
        synchronized (this.mutex) {
            try {
                if (this.mediaState.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
                    Log.trace("Media", LOG_TAG, "startSession - Cannot start session as privacy is opted-out.", new Object[0]);
                    return null;
                }
                String string = UUID.randomUUID().toString();
                this.sessionsMap.put(string, new MediaSession(this.mediaState, this.dispatcher));
                Log.trace("Media", LOG_TAG, "startSession - Session (%s) started successfully.", string);
                return string;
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
                } else {
                    if (!this.sessionsMap.containsKey(str)) {
                        Log.trace("Media", LOG_TAG, "processHit - Session (%s) missing in store.", str);
                        return;
                    }
                    MediaSession mediaSession = this.sessionsMap.get(str);
                    Log.trace("Media", LOG_TAG, "processHit - Session (%s) Queueing hit %s.", str, mediaHit.getEventType());
                    mediaSession.queueHit(mediaHit);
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
                } else if (!this.sessionsMap.containsKey(str)) {
                    Log.trace("Media", LOG_TAG, "endSession - Session (%s) missing in store.", str);
                } else {
                    this.sessionsMap.get(str).end();
                    Log.trace("Media", LOG_TAG, "endSession - Session (%s) ended.", str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processSession() {
        synchronized (this.mutex) {
            try {
                Iterator<Map.Entry<String, MediaSession>> it = this.sessionsMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, MediaSession> next = it.next();
                    MediaSession value = next.getValue();
                    value.process();
                    if (value.finishedProcessing()) {
                        Log.trace("Media", LOG_TAG, "processSession - Session (%s) has finished processing. Removing it from store.", next.getKey());
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void abortAllSessions() {
        Iterator<Map.Entry<String, MediaSession>> it = this.sessionsMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().abort();
        }
    }

    public void destroy() {
        synchronized (this.mutex) {
            stopTickTimer();
        }
    }
}
