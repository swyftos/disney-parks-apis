package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.MediaConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaCollectionHitGenerator {
    private static final long DEFAULT_OFFLINE_PING_INTERVAL = 50000;
    private static final long DEFAULT_ONLINE_PING_INTERVAL = 10000;
    private static final long GRANULAR_AD_PING_INTERVAL = 1000;
    private static final String LOG_TAG = "MediaCollectionHitGenerator";
    private final boolean downloadedContent;
    private long interval;
    private boolean isTracking;
    private final Map<String, Object> mediaConfig;
    private final MediaContext mediaContext;
    private final MediaHitProcessor mediaHitProcessor;
    private long previousStateTS;
    private final String refSessionId;
    private long refTS;
    private String sessionID;
    private MediaPlayBackState previousState = MediaPlayBackState.Init;
    private Map<String, Object> lastQOEData = new HashMap();

    MediaCollectionHitGenerator(MediaContext mediaContext, MediaHitProcessor mediaHitProcessor, Map<String, Object> map, long j, String str) {
        this.mediaContext = mediaContext;
        this.mediaHitProcessor = mediaHitProcessor;
        this.mediaConfig = map;
        this.refTS = j;
        this.refSessionId = str;
        this.previousStateTS = j;
        boolean zOptBoolean = DataReader.optBoolean(map, MediaConstants.Config.DOWNLOADED_CONTENT, false);
        this.downloadedContent = zOptBoolean;
        this.interval = zOptBoolean ? DEFAULT_OFFLINE_PING_INTERVAL : DEFAULT_ONLINE_PING_INTERVAL;
        startTrackingSession();
    }

    void processMediaStart() {
        processMediaStart(false);
    }

    void processMediaStart(boolean z) {
        Map<String, Object> mapExtractMediaParams = MediaCollectionHelper.extractMediaParams(this.mediaContext);
        if (z) {
            mapExtractMediaParams.put(MediaCollectionConstants.Media.RESUME.key, Boolean.TRUE);
        }
        mapExtractMediaParams.put(MediaCollectionConstants.Media.DOWNLOADED.key, Boolean.valueOf(this.downloadedContent));
        mapExtractMediaParams.put("sessionid", this.refSessionId);
        String strOptString = DataReader.optString(this.mediaConfig, MediaConstants.Config.CHANNEL, (String) null);
        if (strOptString != null) {
            mapExtractMediaParams.put(MediaCollectionConstants.Media.CHANNEL.key, strOptString);
        }
        generateHit("sessionStart", mapExtractMediaParams, MediaCollectionHelper.extractMediaMetadata(this.mediaContext));
    }

    void processMediaComplete() {
        generateHit("sessionComplete");
        endTrackingSession();
    }

    void processMediaSkip() {
        generateHit("sessionEnd");
        endTrackingSession();
    }

    void processAdBreakStart() {
        generateHit("adBreakStart", MediaCollectionHelper.extractAdBreakParams(this.mediaContext), new HashMap());
    }

    void processAdBreakComplete() {
        generateHit("adBreakComplete");
    }

    void processAdBreakSkip() {
        generateHit("adBreakComplete");
    }

    void processAdStart() {
        if (this.downloadedContent) {
            this.interval = DEFAULT_OFFLINE_PING_INTERVAL;
        } else if (this.mediaContext.getMediaInfo().isGranularAdTrackingEnabled()) {
            this.interval = 1000L;
        } else {
            this.interval = DEFAULT_ONLINE_PING_INTERVAL;
        }
        generateHit("adStart", MediaCollectionHelper.extractAdParams(this.mediaContext), MediaCollectionHelper.extractAdMetadata(this.mediaContext));
    }

    void processAdComplete() {
        this.interval = this.downloadedContent ? DEFAULT_OFFLINE_PING_INTERVAL : DEFAULT_ONLINE_PING_INTERVAL;
        generateHit("adComplete");
    }

    void processAdSkip() {
        this.interval = this.downloadedContent ? DEFAULT_OFFLINE_PING_INTERVAL : DEFAULT_ONLINE_PING_INTERVAL;
        generateHit("adSkip");
    }

    void processChapterStart() {
        generateHit("chapterStart", MediaCollectionHelper.extractChapterParams(this.mediaContext), MediaCollectionHelper.extractChapterMetadata(this.mediaContext));
    }

    void processChapterComplete() {
        generateHit("chapterComplete");
    }

    void processChapterSkip() {
        generateHit("chapterSkip");
    }

    void processSessionAbort() {
        processMediaSkip();
    }

    void processSessionRestart() {
        this.previousState = MediaPlayBackState.Init;
        this.previousStateTS = this.refTS;
        this.lastQOEData.clear();
        this.sessionID = this.mediaHitProcessor.startSession();
        this.isTracking = true;
        processMediaStart(true);
        if (this.mediaContext.isInChapter()) {
            processChapterStart();
        }
        if (this.mediaContext.isInAdBreak()) {
            processAdBreakStart();
        }
        if (this.mediaContext.isInAd()) {
            processAdStart();
        }
        Iterator<StateInfo> it = this.mediaContext.getActiveTrackedStates().iterator();
        while (it.hasNext()) {
            processStateStart(it.next());
        }
        processPlayback(true);
    }

    void processBitrateChange() {
        generateHit("bitrateChange", new HashMap(), new HashMap(), MediaCollectionHelper.extractQoEData(this.mediaContext));
    }

    void processError(String str) {
        HashMap map = new HashMap();
        Map<String, Object> mapExtractQoEData = MediaCollectionHelper.extractQoEData(this.mediaContext);
        mapExtractQoEData.put(MediaCollectionConstants.QoE.ERROR_ID.key, str);
        mapExtractQoEData.put(MediaCollectionConstants.QoE.ERROR_SOURCE.key, MediaCollectionConstants.QoE.ERROR_SOURCE_PLAYER.key);
        generateHit(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, map, new HashMap(), mapExtractQoEData);
    }

    void processPlayback(boolean z) {
        if (this.isTracking) {
            MediaPlayBackState playbackState = getPlaybackState();
            MediaPlayBackState mediaPlayBackState = this.previousState;
            if (mediaPlayBackState != playbackState || z) {
                generateHit(getMediaCollectionEvent(playbackState));
                this.previousState = playbackState;
                this.previousStateTS = this.refTS;
            } else {
                if (mediaPlayBackState != playbackState || this.refTS - this.previousStateTS < this.interval) {
                    return;
                }
                generateHit("ping");
                this.previousStateTS = this.refTS;
            }
        }
    }

    void setRefTS(long j) {
        this.refTS = j;
    }

    void generateHit(String str) {
        generateHit(str, new HashMap(), new HashMap());
    }

    void generateHit(String str, Map<String, Object> map, Map<String, String> map2) {
        Map<String, Object> mapExtractQoEData = MediaCollectionHelper.extractQoEData(this.mediaContext);
        if (!this.lastQOEData.equals(mapExtractQoEData)) {
            generateHit(str, map, map2, mapExtractQoEData);
        } else {
            generateHit(str, map, map2, new HashMap());
        }
    }

    void generateHit(String str, Map<String, Object> map, Map<String, String> map2, Map<String, Object> map3) {
        if (!map3.isEmpty()) {
            this.lastQOEData = map3;
        }
        if (!this.isTracking) {
            Log.debug("Media", LOG_TAG, "generateHit - Dropping hit as we have internally stopped tracking", new Object[0]);
        } else {
            this.mediaHitProcessor.processHit(this.sessionID, new MediaHit(str, map, map2, map3, this.mediaContext.getPlayhead(), this.refTS));
        }
    }

    void processStateStart(StateInfo stateInfo) {
        HashMap map = new HashMap();
        map.put(MediaCollectionConstants.State.STATE_NAME.key, stateInfo.getStateName());
        generateHit("stateStart", map, new HashMap(), new HashMap());
    }

    void processStateEnd(StateInfo stateInfo) {
        HashMap map = new HashMap();
        map.put(MediaCollectionConstants.State.STATE_NAME.key, stateInfo.getStateName());
        generateHit("stateEnd", map, new HashMap(), new HashMap());
    }

    void startTrackingSession() {
        String strStartSession = this.mediaHitProcessor.startSession();
        this.sessionID = strStartSession;
        this.isTracking = strStartSession != null;
        if (strStartSession == null) {
            Log.debug("Media", LOG_TAG, "Unable to create a tracking session.", new Object[0]);
        } else {
            Log.debug("Media", LOG_TAG, "Started a new session with id (%s).", strStartSession);
        }
    }

    void endTrackingSession() {
        if (this.isTracking) {
            Log.debug("Media", LOG_TAG, "Ending the session with id (%s).", this.sessionID);
            this.mediaHitProcessor.endSession(this.sessionID);
            this.isTracking = false;
        }
    }

    MediaPlayBackState getPlaybackState() {
        MediaContext mediaContext = this.mediaContext;
        MediaPlayBackState mediaPlayBackState = MediaPlayBackState.Buffer;
        if (mediaContext.isInState(mediaPlayBackState)) {
            return mediaPlayBackState;
        }
        MediaContext mediaContext2 = this.mediaContext;
        MediaPlayBackState mediaPlayBackState2 = MediaPlayBackState.Seek;
        if (mediaContext2.isInState(mediaPlayBackState2)) {
            return mediaPlayBackState2;
        }
        MediaContext mediaContext3 = this.mediaContext;
        MediaPlayBackState mediaPlayBackState3 = MediaPlayBackState.Play;
        if (mediaContext3.isInState(mediaPlayBackState3)) {
            return mediaPlayBackState3;
        }
        MediaContext mediaContext4 = this.mediaContext;
        MediaPlayBackState mediaPlayBackState4 = MediaPlayBackState.Pause;
        if (mediaContext4.isInState(mediaPlayBackState4)) {
            return mediaPlayBackState4;
        }
        MediaContext mediaContext5 = this.mediaContext;
        MediaPlayBackState mediaPlayBackState5 = MediaPlayBackState.Stall;
        return mediaContext5.isInState(mediaPlayBackState5) ? mediaPlayBackState5 : MediaPlayBackState.Init;
    }

    String getMediaCollectionEvent(MediaPlayBackState mediaPlayBackState) {
        if (mediaPlayBackState == MediaPlayBackState.Buffer) {
            return "bufferStart";
        }
        if (mediaPlayBackState == MediaPlayBackState.Seek) {
            return "pauseStart";
        }
        if (mediaPlayBackState == MediaPlayBackState.Play) {
            return "play";
        }
        if (mediaPlayBackState == MediaPlayBackState.Pause) {
            return "pauseStart";
        }
        if (mediaPlayBackState == MediaPlayBackState.Stall) {
            return "play";
        }
        if (mediaPlayBackState == MediaPlayBackState.Init) {
            return "ping";
        }
        return "";
    }
}
