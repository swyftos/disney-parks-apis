package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaCollectionTracker implements MediaTrackerInterface {
    private static final long CONTENT_START_DURATION = 1000;
    private static final long IDLE_TIMEOUT = 1800000;
    private static final int INVALID_NUMERIC_VALUE = -1;
    private static final int INVALID_TIMESTAMP = -1;
    private static final String KEY_EVENT_TS = "key_eventts";
    private static final String KEY_INFO = "key_info";
    private static final String KEY_METADATA = "key_metadata";
    private static final String KEY_SESSIONID = "key_sessionid";
    private static final String LOG_TAG = "MediaCollectionTracker";
    private static final long SESSION_TIMEOUT_IN_MILLIS = TimeUnit.DAYS.toMillis(1);
    private long contentStartRefTs;
    private boolean contentStarted;
    private MediaHitProcessor hitProcessor;
    private boolean inPrerollInterval;
    private boolean isMediaIdle;
    private boolean isTrackerIdle;
    private MediaContext mediaContext;
    private MediaCollectionHitGenerator mediaHitGenerator;
    private long prerollRefTS;
    private List<PrerollQueuedRule> prerollRulesQueue;
    private final MediaRuleEngine ruleEngine;
    private Map<String, Object> trackerConfig;
    private long mediaIdleStartTS = 0;
    private long sessionRefTs = -1;
    IMediaRuleCallback isInMedia = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda0
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$2Ir4mc9UgR99zHIxOStRgo96R8E(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback isInAdBreak = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda11
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return this.f$0.mediaContext.isInAdBreak();
        }
    };
    IMediaRuleCallback isInAd = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda22
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return this.f$0.mediaContext.isInAd();
        }
    };
    IMediaRuleCallback isInChapter = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda33
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return this.f$0.mediaContext.isInChapter();
        }
    };
    IMediaRuleCallback isInBuffering = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda42
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return this.f$0.mediaContext.isInState(MediaPlayBackState.Buffer);
        }
    };
    IMediaRuleCallback isInSeeking = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda43
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return this.f$0.mediaContext.isInState(MediaPlayBackState.Seek);
        }
    };
    IMediaRuleCallback isValidMediaInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda44
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m368$r8$lambda$Jjv8WFo43kPNgW6nwJF8VjGLxY(mediaRule, map);
        }
    };
    IMediaRuleCallback isValidAdBreakInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda45
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m366$r8$lambda$7WixWA4TCMAz6i_9vQen2RARg4(mediaRule, map);
        }
    };
    IMediaRuleCallback isValidAdInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda46
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$bSq0SAr88zr0_WHt5lMorhysB2w(mediaRule, map);
        }
    };
    IMediaRuleCallback isValidChapterInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda47
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$XLGRF1v_D3dFlhyB1MZ7PaDTg8o(mediaRule, map);
        }
    };
    IMediaRuleCallback isValidQoEInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda1
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$DK017WA_LuwQOaU2XYY8BN3Jg9o(mediaRule, map);
        }
    };
    IMediaRuleCallback isValidStateInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda2
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$b7o8FdB_wwRBdjxYU4Q79TXJpcw(mediaRule, map);
        }
    };
    IMediaRuleCallback isValidErrorInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda3
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m373$r8$lambda$X1XCZJ3qSAiHcEbXMDgjTBjSc(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback isDifferentAdBreakInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda4
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$VDOIZ3pJkhW3844pf2gVIM9hw5g(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback isDifferentAdInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda5
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$uq3EB9pmJoQmBZufLwxP4smezSI(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback isDifferentChapterInfo = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda6
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$M7QuXRrAWHtgCGqozuzehP4WdWA(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback allowPlaybackStateChange = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda7
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$z9S4LQPaVv57mZtr_jwBqe97i6M(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback isInTrackedState = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda8
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$VajoeOIUYEgFM3pyA1nDRHAPb9c(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback allowStateTrack = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda9
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$EuCpOF57ZE4GH0y7FvkWw68XT7s(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdIdleDetection = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda10
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m371$r8$lambda$OpiE8cYnDGc9gk4H_Y9SwasW9I(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdContentStartDetection = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda12
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$29wvN2oKoNU6Qh6jz3il6_jocE4(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdSessionTimeoutDetection = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda13
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$9VUqYPz7xDs9Mu7Plt3Xn0dLSzQ(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdEnterAction = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda14
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m367$r8$lambda$CtwJb5NamPOPhqOe_92hdsLwaY(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdExitAction = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda15
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$u3hPCp_AK12pWTSPtj4K5t8cIWk(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdMediaStart = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda16
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m378$r8$lambda$wdNSpVJFrLSS4NxJDC59uvVNHo(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdMediaComplete = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda17
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$XBhLeT8qPYLTKryO21sVQPjE6p4(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdMediaSkip = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda18
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$Qt9sGaytO9hwEGaBfMqV1ybKCYs(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdAdBreakStart = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda19
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$p1szpLNwU4eoESZ1SBKNg53Oi0M(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdAdBreakComplete = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda20
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$6pbB0p2gvfOiCI6eSPQu_QAYiYY(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdAdBreakSkip = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda21
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m380$r8$lambda$zHDtl0kGbxkWRc9zcEKsmoekBo(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdAdStart = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda23
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m376$r8$lambda$oqX1TJEEyUnGom29UUwJBLszDc(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdAdComplete = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda24
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$m1yhLVR8kPsESYj3j9eqUg0hDMY(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdAdSkip = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda25
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$KBPJf_4mTHuDRi74kTDboO7mLGA(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdChapterStart = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda26
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$Pp9zCpcOtBJOPaz888yxX6M0uHk(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdChapterComplete = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda27
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$WBO2Ck7Uj3REujxPMKPXC4TyeNw(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdChapterSkip = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda28
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m364$r8$lambda$2Vz4sREYMFb4c6TFCbjDJq2Y2k(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdPlay = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda29
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$C_cfbc3a4Ax7pxj0JCAsjETflNk(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdPause = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda30
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$J4QTeYI1ZneiyjeRsREXRxUE_hE(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdBufferStart = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda31
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$8B5pl8qXfjCnkG8lfWE4itkHWjQ(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdBufferComplete = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda32
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m377$r8$lambda$v_6nl0CF7gtwIV9N1tRETwKQMw(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdSeekStart = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda34
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m365$r8$lambda$48jloY9Btj2pshiFewkHBWFqrU(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdSeekComplete = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda35
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m372$r8$lambda$QD7BXyUIu737F8CuS2B48t61o4(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdError = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda36
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$R6XyF0V6tybC4z6LwC49R1eXHFI(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdBitrateChange = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda37
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m379$r8$lambda$yqA4M_3B_TuHEMTTQ4haa4bd7k(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdQoEUpdate = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda38
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$7QZCMxvGzY34Agll3xxxeUOzrCA(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdStateStart = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda39
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m375$r8$lambda$kpzH6ROS5owYPrqAQW0JJ7krl8(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdStateEnd = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda40
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.m370$r8$lambda$NkO1mZ5vTEyg6C2xVUhJkTIIFc(this.f$0, mediaRule, map);
        }
    };
    IMediaRuleCallback cmdPlayheadUpdate = new IMediaRuleCallback() { // from class: com.adobe.marketing.mobile.media.internal.MediaCollectionTracker$$ExternalSyntheticLambda41
        @Override // com.adobe.marketing.mobile.media.internal.IMediaRuleCallback
        public final boolean call(MediaRule mediaRule, Map map) {
            return MediaCollectionTracker.$r8$lambda$j2c63yOcV8Yjub5TaNFwvO8v3u8(this.f$0, mediaRule, map);
        }
    };

    MediaCollectionTracker(MediaHitProcessor mediaHitProcessor, Map<String, Object> map) {
        reset();
        this.hitProcessor = mediaHitProcessor;
        this.trackerConfig = map;
        this.ruleEngine = new MediaRuleEngine();
        this.prerollRulesQueue = new ArrayList();
        setUpMediaRules();
    }

    void reset() {
        this.mediaHitGenerator = null;
        this.mediaContext = null;
        this.isTrackerIdle = false;
        this.isMediaIdle = false;
        this.inPrerollInterval = false;
        this.prerollRulesQueue = null;
        this.contentStarted = false;
        this.contentStartRefTs = -1L;
        this.sessionRefTs = -1L;
    }

    @Override // com.adobe.marketing.mobile.media.internal.MediaTrackerInterface
    public boolean track(Event event) {
        if (event != null && event.getEventData() != null) {
            Map<String, Object> eventData = event.getEventData();
            String strOptString = DataReader.optString(eventData, "event.name", (String) null);
            if (strOptString == null) {
                Log.debug("Media", LOG_TAG, "track - Event name is missing in track event data", new Object[0]);
                return false;
            }
            MediaRuleName mediaRuleNameEventNameToRule = MediaRuleName.eventNameToRule(strOptString);
            if (mediaRuleNameEventNameToRule == MediaRuleName.Invalid) {
                Log.debug("Media", LOG_TAG, "track - Invalid event name passed in track event data", new Object[0]);
                return false;
            }
            HashMap map = new HashMap();
            Object obj = eventData.get("event.timestamp");
            if (obj == null) {
                Log.debug("Media", LOG_TAG, "track - Event timestamp is missing in track event data", new Object[0]);
            } else {
                map.put(KEY_EVENT_TS, obj);
                String strOptString2 = DataReader.optString(eventData, "sessionid", (String) null);
                if (strOptString2 != null) {
                    map.put(KEY_SESSIONID, strOptString2);
                }
                Object obj2 = eventData.get("event.param");
                if (obj2 != null) {
                    map.put(KEY_INFO, obj2);
                }
                Map<String, String> mapOptStringMap = DataReader.optStringMap(eventData, "event.metadata", (Map) null);
                if (mapOptStringMap != null) {
                    map.put(KEY_METADATA, cleanMetadata(mapOptStringMap));
                }
                if (mediaRuleNameEventNameToRule != MediaRuleName.PlayheadUpdate) {
                    Log.trace("Media", LOG_TAG, "track - Processing event - %s", strOptString);
                }
                if (prerollDeferRule(mediaRuleNameEventNameToRule.ordinal(), map)) {
                    return true;
                }
                return processRule(mediaRuleNameEventNameToRule.ordinal(), map);
            }
        }
        return false;
    }

    boolean processRule(int i, Map<String, Object> map) {
        MediaRuleResponse mediaRuleResponseProcessRule = this.ruleEngine.processRule(i, map);
        if (!mediaRuleResponseProcessRule.isValid) {
            Log.warning("Media", LOG_TAG, mediaRuleResponseProcessRule.message, new Object[0]);
        }
        return mediaRuleResponseProcessRule.isValid;
    }

    Map<String, String> getMetadata(Map<String, Object> map) {
        return DataReader.optStringMap(map, KEY_METADATA, (Map) null);
    }

    String getSessionId(Map<String, Object> map) {
        return DataReader.optString(map, KEY_SESSIONID, (String) null);
    }

    double getPlayhead(Map<String, Object> map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        if (mapOptTypedMap == null) {
            return -1.0d;
        }
        return DataReader.optDouble(mapOptTypedMap, "time.playhead", -1.0d);
    }

    boolean isInPrerollInterval() {
        return this.inPrerollInterval;
    }

    boolean isTrackerIdle() {
        return this.isTrackerIdle;
    }

    long getRefTS(Map<String, Object> map) {
        return DataReader.optLong(map, KEY_EVENT_TS, -1L);
    }

    String getError(Map<String, Object> map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        if (mapOptTypedMap == null) {
            return null;
        }
        return DataReader.optString(mapOptTypedMap, "error.id", (String) null);
    }

    public static /* synthetic */ boolean $r8$lambda$2Ir4mc9UgR99zHIxOStRgo96R8E(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        return mediaCollectionTracker.mediaContext != null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Jjv8W-Fo43kPNgW6nwJF8VjGLxY, reason: not valid java name */
    public static /* synthetic */ boolean m368$r8$lambda$Jjv8WFo43kPNgW6nwJF8VjGLxY(MediaRule mediaRule, Map map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        return (mapOptTypedMap == null || MediaInfo.fromObjectMap(mapOptTypedMap) == null) ? false : true;
    }

    /* JADX INFO: renamed from: $r8$lambda$7WixWA-4TCMAz6i_9vQen2RARg4, reason: not valid java name */
    public static /* synthetic */ boolean m366$r8$lambda$7WixWA4TCMAz6i_9vQen2RARg4(MediaRule mediaRule, Map map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        return (mapOptTypedMap == null || AdBreakInfo.fromObjectMap(mapOptTypedMap) == null) ? false : true;
    }

    public static /* synthetic */ boolean $r8$lambda$bSq0SAr88zr0_WHt5lMorhysB2w(MediaRule mediaRule, Map map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        return (mapOptTypedMap == null || AdInfo.fromObjectMap(mapOptTypedMap) == null) ? false : true;
    }

    public static /* synthetic */ boolean $r8$lambda$XLGRF1v_D3dFlhyB1MZ7PaDTg8o(MediaRule mediaRule, Map map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        return (mapOptTypedMap == null || ChapterInfo.fromObjectMap(mapOptTypedMap) == null) ? false : true;
    }

    public static /* synthetic */ boolean $r8$lambda$DK017WA_LuwQOaU2XYY8BN3Jg9o(MediaRule mediaRule, Map map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        return (mapOptTypedMap == null || QoEInfo.fromObjectMap(mapOptTypedMap) == null) ? false : true;
    }

    public static /* synthetic */ boolean $r8$lambda$b7o8FdB_wwRBdjxYU4Q79TXJpcw(MediaRule mediaRule, Map map) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null);
        return (mapOptTypedMap == null || StateInfo.fromObjectMap(mapOptTypedMap) == null) ? false : true;
    }

    /* JADX INFO: renamed from: $r8$lambda$X1XCZJ3qSAi-HcE-bXMDgjTBjSc, reason: not valid java name */
    public static /* synthetic */ boolean m373$r8$lambda$X1XCZJ3qSAiHcEbXMDgjTBjSc(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        String error = mediaCollectionTracker.getError(map);
        return (error == null || error.isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean $r8$lambda$VDOIZ3pJkhW3844pf2gVIM9hw5g(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (mediaCollectionTracker.mediaContext.isInAdBreak()) {
            return !mediaCollectionTracker.mediaContext.getAdBreakInfo().equals(AdBreakInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)));
        }
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$uq3EB9pmJoQmBZufLwxP4smezSI(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (mediaCollectionTracker.mediaContext.isInAd()) {
            return !mediaCollectionTracker.mediaContext.getAdInfo().equals(AdInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)));
        }
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$M7QuXRrAWHtgCGqozuzehP4WdWA(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (mediaCollectionTracker.mediaContext.isInChapter()) {
            return !mediaCollectionTracker.mediaContext.getChapterInfo().equals(ChapterInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)));
        }
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$z9S4LQPaVv57mZtr_jwBqe97i6M(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        return !mediaCollectionTracker.mediaContext.isInAdBreak() || mediaCollectionTracker.mediaContext.isInAd();
    }

    public static /* synthetic */ boolean $r8$lambda$VajoeOIUYEgFM3pyA1nDRHAPb9c(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        return mediaCollectionTracker.mediaContext.isInState(StateInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)));
    }

    public static /* synthetic */ boolean $r8$lambda$EuCpOF57ZE4GH0y7FvkWw68XT7s(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        return mediaCollectionTracker.mediaContext.hasTrackedState(StateInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null))) || !mediaCollectionTracker.mediaContext.hasReachedStateLimit();
    }

    /* JADX INFO: renamed from: $r8$lambda$OpiE8cYnDGc9gk4H_Y9Sw-asW9I, reason: not valid java name */
    public static /* synthetic */ boolean m371$r8$lambda$OpiE8cYnDGc9gk4H_Y9SwasW9I(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (mediaCollectionTracker.mediaContext.isIdle()) {
            long refTS = mediaCollectionTracker.getRefTS(map);
            boolean z = mediaCollectionTracker.isMediaIdle;
            if (z && !mediaCollectionTracker.isTrackerIdle && refTS - mediaCollectionTracker.mediaIdleStartTS >= IDLE_TIMEOUT) {
                mediaCollectionTracker.mediaHitGenerator.processSessionAbort();
                mediaCollectionTracker.isTrackerIdle = true;
                return true;
            }
            if (!z) {
                mediaCollectionTracker.isMediaIdle = true;
                mediaCollectionTracker.mediaIdleStartTS = refTS;
            }
            return true;
        }
        if (mediaCollectionTracker.isTrackerIdle) {
            mediaCollectionTracker.mediaHitGenerator.processSessionRestart();
            mediaCollectionTracker.isTrackerIdle = false;
            mediaCollectionTracker.sessionRefTs = mediaCollectionTracker.getRefTS(map);
            mediaCollectionTracker.contentStarted = false;
            mediaCollectionTracker.contentStartRefTs = -1L;
        }
        mediaCollectionTracker.isMediaIdle = false;
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$29wvN2oKoNU6Qh6jz3il6_jocE4(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (!mediaCollectionTracker.mediaContext.isIdle() && !mediaCollectionTracker.contentStarted) {
            if (mediaCollectionTracker.mediaContext.isInAdBreak()) {
                mediaCollectionTracker.contentStartRefTs = -1L;
                return true;
            }
            if (mediaCollectionTracker.contentStartRefTs == -1) {
                mediaCollectionTracker.contentStartRefTs = mediaCollectionTracker.getRefTS(map);
            }
            if (mediaCollectionTracker.getRefTS(map) - mediaCollectionTracker.contentStartRefTs >= 1000) {
                mediaCollectionTracker.mediaHitGenerator.processPlayback(true);
                mediaCollectionTracker.contentStarted = true;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$9VUqYPz7xDs9Mu7Plt3Xn0dLSzQ(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        long refTS = mediaCollectionTracker.getRefTS(map);
        if (mediaCollectionTracker.isTrackerIdle || refTS - mediaCollectionTracker.sessionRefTs < SESSION_TIMEOUT_IN_MILLIS) {
            return true;
        }
        mediaCollectionTracker.mediaHitGenerator.processSessionAbort();
        mediaCollectionTracker.mediaHitGenerator.processSessionRestart();
        mediaCollectionTracker.sessionRefTs = refTS;
        mediaCollectionTracker.contentStarted = false;
        mediaCollectionTracker.contentStartRefTs = -1L;
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$Ct-wJb5NamPOPhqOe_92hdsLwaY, reason: not valid java name */
    public static /* synthetic */ boolean m367$r8$lambda$CtwJb5NamPOPhqOe_92hdsLwaY(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        long refTS = mediaCollectionTracker.getRefTS(map);
        if (mediaCollectionTracker.mediaHitGenerator == null || mediaCollectionTracker.getRefTS(map) == -1) {
            return true;
        }
        mediaCollectionTracker.mediaHitGenerator.setRefTS(refTS);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$u3hPCp_AK12pWTSPtj4K5t8cIWk(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (mediaCollectionTracker.mediaContext == null) {
            return false;
        }
        int name = mediaRule.getName();
        MediaRuleName mediaRuleName = MediaRuleName.AdStart;
        if (name == mediaRuleName.ordinal() && mediaCollectionTracker.mediaContext.isInState(MediaPlayBackState.Init) && !mediaCollectionTracker.mediaContext.isInState(MediaPlayBackState.Buffer) && !mediaCollectionTracker.mediaContext.isInState(MediaPlayBackState.Seek)) {
            mediaCollectionTracker.mediaContext.enterState(MediaPlayBackState.Play);
        }
        if ((name == MediaRuleName.BufferComplete.ordinal() || name == MediaRuleName.SeekComplete.ordinal()) && mediaCollectionTracker.mediaContext.isInState(MediaPlayBackState.Init)) {
            mediaCollectionTracker.mediaContext.enterState(MediaPlayBackState.Pause);
        }
        mediaCollectionTracker.cmdIdleDetection.call(mediaRule, map);
        mediaCollectionTracker.cmdSessionTimeoutDetection.call(mediaRule, map);
        mediaCollectionTracker.cmdContentStartDetection.call(mediaRule, map);
        mediaCollectionTracker.mediaHitGenerator.processPlayback(mediaRule.getName() == mediaRuleName.ordinal() || mediaRule.getName() == MediaRuleName.AdBreakComplete.ordinal());
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$wdNSpVJFrL-SS4NxJDC59uvVNHo, reason: not valid java name */
    public static /* synthetic */ boolean m378$r8$lambda$wdNSpVJFrLSS4NxJDC59uvVNHo(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        MediaInfo mediaInfoFromObjectMap = MediaInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null));
        long refTS = mediaCollectionTracker.getRefTS(map);
        Map<String, String> metadata = mediaCollectionTracker.getMetadata(map);
        String sessionId = mediaCollectionTracker.getSessionId(map);
        MediaContext mediaContext = new MediaContext(mediaInfoFromObjectMap, metadata);
        mediaCollectionTracker.mediaContext = mediaContext;
        MediaCollectionHitGenerator mediaCollectionHitGenerator = new MediaCollectionHitGenerator(mediaContext, mediaCollectionTracker.hitProcessor, mediaCollectionTracker.trackerConfig, refTS, sessionId);
        mediaCollectionTracker.mediaHitGenerator = mediaCollectionHitGenerator;
        mediaCollectionHitGenerator.processMediaStart();
        mediaCollectionTracker.sessionRefTs = refTS;
        mediaCollectionTracker.inPrerollInterval = mediaInfoFromObjectMap.getPrerollWaitTime() > 0;
        mediaCollectionTracker.prerollRefTS = refTS;
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$XBhLeT8qPYLTKryO21sVQPjE6p4(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaHitGenerator.processMediaComplete();
        mediaCollectionTracker.mediaHitGenerator = null;
        mediaCollectionTracker.mediaContext = null;
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$Qt9sGaytO9hwEGaBfMqV1ybKCYs(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaHitGenerator.processMediaSkip();
        mediaCollectionTracker.mediaHitGenerator = null;
        mediaCollectionTracker.mediaContext = null;
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$p1szpLNwU4eoESZ1SBKNg53Oi0M(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        mediaCollectionTracker.mediaContext.setAdBreakInfo(AdBreakInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)));
        mediaCollectionTracker.mediaHitGenerator.processAdBreakStart();
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$6pbB0p2gvfOiCI6eSPQu_QAYiYY(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaHitGenerator.processAdBreakComplete();
        mediaCollectionTracker.mediaContext.clearAdBreakInfo();
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$z-HDtl0kGbxkWRc9zcEKsmoekBo, reason: not valid java name */
    public static /* synthetic */ boolean m380$r8$lambda$zHDtl0kGbxkWRc9zcEKsmoekBo(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (!mediaCollectionTracker.mediaContext.isInAdBreak()) {
            return true;
        }
        mediaCollectionTracker.mediaHitGenerator.processAdBreakSkip();
        mediaCollectionTracker.mediaContext.clearAdBreakInfo();
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$oqX1TJEEyUnGom-29UUwJBLszDc, reason: not valid java name */
    public static /* synthetic */ boolean m376$r8$lambda$oqX1TJEEyUnGom29UUwJBLszDc(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        mediaCollectionTracker.mediaContext.setAdInfo(AdInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)), mediaCollectionTracker.getMetadata(map));
        mediaCollectionTracker.mediaHitGenerator.processAdStart();
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$m1yhLVR8kPsESYj3j9eqUg0hDMY(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaHitGenerator.processAdComplete();
        mediaCollectionTracker.mediaContext.clearAdInfo();
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$KBPJf_4mTHuDRi74kTDboO7mLGA(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (!mediaCollectionTracker.mediaContext.isInAd()) {
            return true;
        }
        mediaCollectionTracker.mediaHitGenerator.processAdSkip();
        mediaCollectionTracker.mediaContext.clearAdInfo();
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$Pp9zCpcOtBJOPaz888yxX6M0uHk(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        mediaCollectionTracker.mediaContext.setChapterInfo(ChapterInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)), mediaCollectionTracker.getMetadata(map));
        mediaCollectionTracker.mediaHitGenerator.processChapterStart();
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$WBO2Ck7Uj3REujxPMKPXC4TyeNw(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaHitGenerator.processChapterComplete();
        mediaCollectionTracker.mediaContext.clearChapterInfo();
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$2Vz4sREYMFb4c6T-FCbjDJq2Y2k, reason: not valid java name */
    public static /* synthetic */ boolean m364$r8$lambda$2Vz4sREYMFb4c6TFCbjDJq2Y2k(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        if (!mediaCollectionTracker.mediaContext.isInChapter()) {
            return true;
        }
        mediaCollectionTracker.mediaHitGenerator.processChapterSkip();
        mediaCollectionTracker.mediaContext.clearChapterInfo();
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$C_cfbc3a4Ax7pxj0JCAsjETflNk(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaContext.enterState(MediaPlayBackState.Play);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$J4QTeYI1ZneiyjeRsREXRxUE_hE(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaContext.enterState(MediaPlayBackState.Pause);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$8B5pl8qXfjCnkG8lfWE4itkHWjQ(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaContext.enterState(MediaPlayBackState.Buffer);
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$v_6nl0CF7gtwIV9N1tRETwKQM-w, reason: not valid java name */
    public static /* synthetic */ boolean m377$r8$lambda$v_6nl0CF7gtwIV9N1tRETwKQMw(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        MediaContext mediaContext = mediaCollectionTracker.mediaContext;
        MediaPlayBackState mediaPlayBackState = MediaPlayBackState.Buffer;
        if (!mediaContext.isInState(mediaPlayBackState)) {
            return true;
        }
        mediaCollectionTracker.mediaContext.exitState(mediaPlayBackState);
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$48jloY9Btj2pshiFe-wkHBWFqrU, reason: not valid java name */
    public static /* synthetic */ boolean m365$r8$lambda$48jloY9Btj2pshiFewkHBWFqrU(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaContext.enterState(MediaPlayBackState.Seek);
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$QD7B-XyUIu737F8CuS2B48t61o4, reason: not valid java name */
    public static /* synthetic */ boolean m372$r8$lambda$QD7BXyUIu737F8CuS2B48t61o4(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        MediaContext mediaContext = mediaCollectionTracker.mediaContext;
        MediaPlayBackState mediaPlayBackState = MediaPlayBackState.Seek;
        if (!mediaContext.isInState(mediaPlayBackState)) {
            return true;
        }
        mediaCollectionTracker.mediaContext.exitState(mediaPlayBackState);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$R6XyF0V6tybC4z6LwC49R1eXHFI(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        String error = mediaCollectionTracker.getError(map);
        if (error == null) {
            return true;
        }
        mediaCollectionTracker.mediaHitGenerator.processError(error);
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$yq-A4M_3B_TuHEMTTQ4haa4bd7k, reason: not valid java name */
    public static /* synthetic */ boolean m379$r8$lambda$yqA4M_3B_TuHEMTTQ4haa4bd7k(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.mediaHitGenerator.processBitrateChange();
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$7QZCMxvGzY34Agll3xxxeUOzrCA(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        mediaCollectionTracker.mediaContext.setQoEInfo(QoEInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null)));
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$kpz-H6ROS5owYPrqAQW0JJ7krl8, reason: not valid java name */
    public static /* synthetic */ boolean m375$r8$lambda$kpzH6ROS5owYPrqAQW0JJ7krl8(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        StateInfo stateInfoFromObjectMap = StateInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null));
        mediaCollectionTracker.mediaContext.startState(stateInfoFromObjectMap);
        mediaCollectionTracker.mediaHitGenerator.processStateStart(stateInfoFromObjectMap);
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$NkO1mZ5vTEyg6C2xVUhJkTIIF-c, reason: not valid java name */
    public static /* synthetic */ boolean m370$r8$lambda$NkO1mZ5vTEyg6C2xVUhJkTIIFc(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        mediaCollectionTracker.getClass();
        StateInfo stateInfoFromObjectMap = StateInfo.fromObjectMap(DataReader.optTypedMap(Object.class, map, KEY_INFO, (Map) null));
        mediaCollectionTracker.mediaContext.endState(stateInfoFromObjectMap);
        mediaCollectionTracker.mediaHitGenerator.processStateEnd(stateInfoFromObjectMap);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$j2c63yOcV8Yjub5TaNFwvO8v3u8(MediaCollectionTracker mediaCollectionTracker, MediaRule mediaRule, Map map) {
        double playhead = mediaCollectionTracker.getPlayhead(map);
        if (playhead < 0.0d) {
            return true;
        }
        mediaCollectionTracker.mediaContext.setPlayhead(playhead);
        return true;
    }

    void setUpMediaRules() {
        this.ruleEngine.onEnterRule(this.cmdEnterAction);
        this.ruleEngine.onExitRule(this.cmdExitAction);
        MediaRule mediaRule = new MediaRule(MediaRuleName.MediaStart.ordinal(), "API::trackSessionStart");
        mediaRule.addPredicate(this.isInMedia, false, "Media tracker is in active tracking session, call 'API:trackSessionEnd' or 'API:trackComplete' to end current tracking session.").addPredicate(this.isValidMediaInfo, true, "MediaInfo passed into 'API:trackSessionStart' is invalid.").addAction(this.cmdMediaStart);
        this.ruleEngine.addRule(mediaRule);
        MediaRule mediaRule2 = new MediaRule(MediaRuleName.MediaComplete.ordinal(), "API::trackSessionComplete");
        mediaRule2.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addAction(this.cmdAdSkip).addAction(this.cmdAdBreakSkip).addAction(this.cmdChapterSkip).addAction(this.cmdMediaComplete);
        this.ruleEngine.addRule(mediaRule2);
        MediaRule mediaRule3 = new MediaRule(MediaRuleName.MediaSkip.ordinal(), "API::trackSessionEnd");
        mediaRule3.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addAction(this.cmdAdSkip).addAction(this.cmdAdBreakSkip).addAction(this.cmdChapterSkip).addAction(this.cmdMediaSkip);
        this.ruleEngine.addRule(mediaRule3);
        MediaRule mediaRule4 = new MediaRule(MediaRuleName.Error.ordinal(), "API::trackError");
        mediaRule4.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isValidErrorInfo, true, "ErrorId passed into 'API:trackError' is invalid. Please pass valid non-empty non-null string for ErrorId.").addAction(this.cmdError);
        this.ruleEngine.addRule(mediaRule4);
        MediaRule mediaRule5 = new MediaRule(MediaRuleName.Play.ordinal(), "API::trackPlay");
        mediaRule5.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.allowPlaybackStateChange, true, "Media tracker is tracking an AdBreak but not tracking any Ad and will drop any calls to track playback state (Play, Pause, Buffer or Seek) in this state.").addAction(this.cmdSeekComplete).addAction(this.cmdBufferComplete).addAction(this.cmdPlay);
        this.ruleEngine.addRule(mediaRule5);
        MediaRule mediaRule6 = new MediaRule(MediaRuleName.Pause.ordinal(), "API::trackPause");
        mediaRule6.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.allowPlaybackStateChange, true, "Media tracker is tracking an AdBreak but not tracking any Ad and will drop any calls to track playback state (Play, Pause, Buffer or Seek) in this state.").addPredicate(this.isInBuffering, false, "Media tracker is tracking buffer events, call 'API:trackEvent(BufferComplete)' first to stop tracking buffer events.").addPredicate(this.isInSeeking, false, "Media tracker is tracking seek events, call 'API:trackEvent(SeekComplete)' first to stop tracking seek events.").addAction(this.cmdSeekComplete).addAction(this.cmdBufferComplete).addAction(this.cmdPause);
        this.ruleEngine.addRule(mediaRule6);
        MediaRule mediaRule7 = new MediaRule(MediaRuleName.BufferStart.ordinal(), "API::trackEvent(BufferStart)");
        mediaRule7.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.allowPlaybackStateChange, true, "Media tracker is tracking an AdBreak but not tracking any Ad and will drop any calls to track playback state (Play, Pause, Buffer or Seek) in this state.").addPredicate(this.isInBuffering, false, "Media tracker is tracking buffer events, call 'API:trackEvent(BufferComplete)' first to stop tracking buffer events.").addPredicate(this.isInSeeking, false, "Media tracker is tracking seek events, call 'API:trackEvent(SeekComplete)' first to stop tracking seek events.").addAction(this.cmdBufferStart);
        this.ruleEngine.addRule(mediaRule7);
        MediaRule mediaRule8 = new MediaRule(MediaRuleName.BufferComplete.ordinal(), "API::trackEvent(BufferComplete)");
        mediaRule8.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.allowPlaybackStateChange, true, "Media tracker is tracking an AdBreak but not tracking any Ad and will drop any calls to track playback state (Play, Pause, Buffer or Seek) in this state.").addPredicate(this.isInBuffering, true, "Media tracker is not tracking buffer events, call 'API:trackEvent(BufferStart)' before 'API:trackEvent(BufferComplete)'.").addAction(this.cmdBufferComplete);
        this.ruleEngine.addRule(mediaRule8);
        MediaRule mediaRule9 = new MediaRule(MediaRuleName.SeekStart.ordinal(), "API::trackEvent(SeekStart)");
        mediaRule9.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.allowPlaybackStateChange, true, "Media tracker is tracking an AdBreak but not tracking any Ad and will drop any calls to track playback state (Play, Pause, Buffer or Seek) in this state.").addPredicate(this.isInSeeking, false, "Media tracker is tracking seek events, call 'API:trackEvent(SeekComplete)' first to stop tracking seek events.").addPredicate(this.isInBuffering, false, "Media tracker is tracking buffer events, call 'API:trackEvent(BufferComplete)' first to stop tracking buffer events.").addAction(this.cmdSeekStart);
        this.ruleEngine.addRule(mediaRule9);
        MediaRule mediaRule10 = new MediaRule(MediaRuleName.SeekComplete.ordinal(), "API::trackEvent(SeekComplete)");
        mediaRule10.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.allowPlaybackStateChange, true, "Media tracker is tracking an AdBreak but not tracking any Ad and will drop any calls to track playback state (Play, Pause, Buffer or Seek) in this state.").addPredicate(this.isInSeeking, true, "Media tracker is not tracking seek events, call 'API:trackEvent(SeekStart)' before 'API:trackEvent(SeekComplete)'.").addAction(this.cmdSeekComplete);
        this.ruleEngine.addRule(mediaRule10);
        MediaRule mediaRule11 = new MediaRule(MediaRuleName.AdBreakStart.ordinal(), "API::trackEvent(AdBreakStart)");
        mediaRule11.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isValidAdBreakInfo, true, "AdBreakInfo passed into 'API:trackEvent(AdBreakStart)' is invalid.").addPredicate(this.isDifferentAdBreakInfo, true, "Media tracker is currently tracking the AdBreak passed into 'API:trackEvent(AdBreakStart)'.").addAction(this.cmdAdSkip).addAction(this.cmdAdBreakSkip).addAction(this.cmdAdBreakStart);
        this.ruleEngine.addRule(mediaRule11);
        MediaRule mediaRule12 = new MediaRule(MediaRuleName.AdBreakComplete.ordinal(), "API::trackEvent(AdBreakComplete)");
        mediaRule12.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isInAdBreak, true, "Media tracker is not tracking any AdBreak, call 'API:trackEvent(AdBreakStart)' to begin tracking AdBreak.").addAction(this.cmdAdSkip).addAction(this.cmdAdBreakComplete);
        this.ruleEngine.addRule(mediaRule12);
        MediaRule mediaRule13 = new MediaRule(MediaRuleName.AdStart.ordinal(), "API::trackEvent(AdStart)");
        mediaRule13.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isInAdBreak, true, "Media tracker is not tracking any AdBreak, call 'API:trackEvent(AdBreakStart)' to begin tracking AdBreak.").addPredicate(this.isValidAdInfo, true, "AdInfo passed into 'API:trackEvent(AdStart)' is invalid.").addPredicate(this.isDifferentAdInfo, true, "Media tracker is currently tracking the Ad passed into 'API:trackEvent(AdStart)'.").addAction(this.cmdAdSkip).addAction(this.cmdAdStart);
        this.ruleEngine.addRule(mediaRule13);
        MediaRule mediaRule14 = new MediaRule(MediaRuleName.AdComplete.ordinal(), "API::trackEvent(AdComplete)");
        mediaRule14.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isInAdBreak, true, "Media tracker is not tracking any AdBreak, call 'API:trackEvent(AdBreakStart)' to begin tracking AdBreak.").addPredicate(this.isInAd, true, "Media tracker is not tracking any Ad, call 'API:trackEvent(AdStart)' to begin tracking Ad.").addAction(this.cmdAdComplete);
        this.ruleEngine.addRule(mediaRule14);
        MediaRule mediaRule15 = new MediaRule(MediaRuleName.AdSkip.ordinal(), "API::trackEvent(AdSkip)");
        mediaRule15.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isInAdBreak, true, "Media tracker is not tracking any AdBreak, call 'API:trackEvent(AdBreakStart)' to begin tracking AdBreak.").addPredicate(this.isInAd, true, "Media tracker is not tracking any Ad, call 'API:trackEvent(AdStart)' to begin tracking Ad.").addAction(this.cmdAdSkip);
        this.ruleEngine.addRule(mediaRule15);
        MediaRule mediaRule16 = new MediaRule(MediaRuleName.ChapterStart.ordinal(), "API::trackEvent(ChapterStart)");
        mediaRule16.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isValidChapterInfo, true, "ChapterInfo passed into 'API:trackEvent(ChapterStart)' is invalid.").addPredicate(this.isDifferentChapterInfo, true, "Media tracker is currently tracking the Chapter passed into 'API:trackEvent(ChapterStart)'.").addAction(this.cmdChapterSkip).addAction(this.cmdChapterStart);
        this.ruleEngine.addRule(mediaRule16);
        MediaRule mediaRule17 = new MediaRule(MediaRuleName.ChapterComplete.ordinal(), "API::trackEvent(ChapterComplete)");
        mediaRule17.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isInChapter, true, "Media tracker is not tracking any Chapter, call 'API:trackEvent(ChapterStart)' to begin tracking Chapter.").addAction(this.cmdChapterComplete);
        this.ruleEngine.addRule(mediaRule17);
        MediaRule mediaRule18 = new MediaRule(MediaRuleName.ChapterSkip.ordinal(), "API::trackEvent(ChapterSkip)");
        mediaRule18.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isInChapter, true, "Media tracker is not tracking any Chapter, call 'API:trackEvent(ChapterStart)' to begin tracking Chapter.").addAction(this.cmdChapterSkip);
        this.ruleEngine.addRule(mediaRule18);
        MediaRule mediaRule19 = new MediaRule(MediaRuleName.BitrateChange.ordinal(), "API::trackEvent(BitrateChange)");
        mediaRule19.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addAction(this.cmdBitrateChange);
        this.ruleEngine.addRule(mediaRule19);
        MediaRule mediaRule20 = new MediaRule(MediaRuleName.QoEUpdate.ordinal(), "API::updateQoEInfo");
        mediaRule20.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isValidQoEInfo, true, "QoEInfo passed into 'API:updateQoEInfo' is invalid.").addAction(this.cmdQoEUpdate);
        this.ruleEngine.addRule(mediaRule20);
        MediaRule mediaRule21 = new MediaRule(MediaRuleName.PlayheadUpdate.ordinal(), "API::updatePlayhead");
        mediaRule21.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addAction(this.cmdPlayheadUpdate);
        this.ruleEngine.addRule(mediaRule21);
        MediaRule mediaRule22 = new MediaRule(MediaRuleName.StateStart.ordinal(), "API::stateStart");
        mediaRule22.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isValidStateInfo, true, "StateInfo passed into 'API:trackEvent(StateStart)' or 'API:trackEvent(StateEnd)' is invalid.").addPredicate(this.isInTrackedState, false, "Media tracker is already tracking the State passed into 'API:trackEvent(StateStart)'.").addPredicate(this.allowStateTrack, true, "Media tracker is already tracking maximum allowed states (10) per session.").addAction(this.cmdStateStart);
        this.ruleEngine.addRule(mediaRule22);
        MediaRule mediaRule23 = new MediaRule(MediaRuleName.StateEnd.ordinal(), "API::stateEnd");
        mediaRule23.addPredicate(this.isInMedia, true, "Media tracker is not in tracking session, call 'API:trackSessionStart' to begin a new tracking session.").addPredicate(this.isValidStateInfo, true, "StateInfo passed into 'API:trackEvent(StateStart)' or 'API:trackEvent(StateEnd)' is invalid.").addPredicate(this.isInTrackedState, true, "Media tracker is not tracking the State passed into 'API:trackEvent(StateEnd)'.").addAction(this.cmdStateEnd);
        this.ruleEngine.addRule(mediaRule23);
    }

    Map<String, String> cleanMetadata(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (!map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null || key == null) {
                    Log.debug("Media", LOG_TAG, "cleanMetadata - Dropping metadata entry key:%s, since the key/value is null.", new Object[0]);
                } else if (!Pattern.compile("^[a-zA-Z0-9_.]+$").matcher(key).find()) {
                    Log.debug("Media", LOG_TAG, "cleanMetadata - Dropping metadata entry key:%s value:%s. Key should contain only alphabets, digits, '_' and '.'.", key, value);
                } else {
                    map2.put(key, value);
                }
            }
        }
        return map2;
    }

    boolean prerollDeferRule(int i, Map<String, Object> map) {
        MediaContext mediaContext;
        if (!this.inPrerollInterval || (mediaContext = this.mediaContext) == null) {
            return false;
        }
        long prerollWaitTime = mediaContext.getMediaInfo().getPrerollWaitTime();
        this.prerollRulesQueue.add(new PrerollQueuedRule(i, map));
        if (getRefTS(map) - this.prerollRefTS < prerollWaitTime && i != MediaRuleName.AdBreakStart.ordinal() && i != MediaRuleName.MediaComplete.ordinal() && i != MediaRuleName.MediaSkip.ordinal()) {
            return true;
        }
        for (PrerollQueuedRule prerollQueuedRule : reorderPrerollRules(this.prerollRulesQueue)) {
            processRule(prerollQueuedRule.ruleName, prerollQueuedRule.ruleContext);
        }
        this.prerollRulesQueue.clear();
        this.inPrerollInterval = false;
        return true;
    }

    List<PrerollQueuedRule> reorderPrerollRules(List<PrerollQueuedRule> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                i = -1;
                break;
            }
            if (list.get(i).ruleName == MediaRuleName.AdBreakStart.ordinal()) {
                break;
            }
            i++;
        }
        boolean z = i > -1;
        for (PrerollQueuedRule prerollQueuedRule : list) {
            if (prerollQueuedRule.ruleName != MediaRuleName.Play.ordinal() || !z) {
                if (prerollQueuedRule.ruleName == MediaRuleName.AdBreakStart.ordinal()) {
                    z = false;
                }
                arrayList.add(prerollQueuedRule);
            }
        }
        return arrayList;
    }

    MediaHitProcessor getHitProcessor() {
        return this.hitProcessor;
    }
}
