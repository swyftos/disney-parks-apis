package com.adobe.marketing.mobile.media.internal;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaContext {
    private static final String LOG_TAG = "MediaContext";
    private AdBreakInfo adBreakInfo;
    private AdInfo adInfo;
    private boolean buffering;
    private ChapterInfo chapterInfo;
    private final MediaInfo mediaInfo;
    private Map<String, String> mediaMetadata;
    private MediaPlayBackState playState;
    private double playhead;
    private QoEInfo qoeInfo;
    private boolean seeking;
    private Map<String, String> adMetadata = new HashMap();
    private Map<String, String> chapterMetadata = new HashMap();
    private final Map<String, Boolean> states = new HashMap();

    MediaContext(MediaInfo mediaInfo, Map<String, String> map) {
        this.mediaMetadata = new HashMap();
        if (mediaInfo != null) {
            this.mediaInfo = MediaInfo.create(mediaInfo.getId(), mediaInfo.getName(), mediaInfo.getStreamType(), mediaInfo.getMediaType(), mediaInfo.getLength(), mediaInfo.isResumed(), mediaInfo.getPrerollWaitTime(), mediaInfo.isGranularAdTrackingEnabled());
        } else {
            this.mediaInfo = null;
        }
        if (map != null) {
            this.mediaMetadata = new HashMap(map);
        }
        this.playState = MediaPlayBackState.Init;
        this.playhead = 0.0d;
    }

    boolean isInAdBreak() {
        return this.adBreakInfo != null;
    }

    boolean isInAd() {
        return this.adInfo != null;
    }

    boolean isInChapter() {
        return this.chapterInfo != null;
    }

    void setAdInfo(AdInfo adInfo, Map<String, String> map) {
        if (adInfo != null) {
            this.adInfo = AdInfo.create(adInfo.getId(), adInfo.getName(), adInfo.getPosition(), adInfo.getLength());
        } else {
            this.adInfo = null;
        }
        if (map != null) {
            this.adMetadata = new HashMap(map);
        }
    }

    void setAdBreakInfo(AdBreakInfo adBreakInfo) {
        if (adBreakInfo != null) {
            this.adBreakInfo = AdBreakInfo.create(adBreakInfo.getName(), adBreakInfo.getPosition(), adBreakInfo.getStartTime());
        } else {
            this.adBreakInfo = null;
        }
    }

    void setChapterInfo(ChapterInfo chapterInfo, Map<String, String> map) {
        if (chapterInfo != null) {
            this.chapterInfo = ChapterInfo.create(chapterInfo.getName(), chapterInfo.getPosition(), chapterInfo.getStartTime(), chapterInfo.getLength());
        } else {
            this.chapterInfo = null;
        }
        if (map != null) {
            this.chapterMetadata = map;
        }
    }

    void setQoEInfo(QoEInfo qoEInfo) {
        if (qoEInfo != null) {
            this.qoeInfo = QoEInfo.create(qoEInfo.getBitrate(), qoEInfo.getDroppedFrames(), qoEInfo.getFPS(), qoEInfo.getStartupTime());
        } else {
            this.qoeInfo = null;
        }
    }

    void setPlayhead(double d) {
        this.playhead = d;
    }

    MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    Map<String, String> getMediaMetadata() {
        return this.mediaMetadata;
    }

    AdInfo getAdInfo() {
        return this.adInfo;
    }

    Map<String, String> getAdMetadata() {
        return this.adMetadata;
    }

    AdBreakInfo getAdBreakInfo() {
        return this.adBreakInfo;
    }

    ChapterInfo getChapterInfo() {
        return this.chapterInfo;
    }

    Map<String, String> getChapterMetadata() {
        return this.chapterMetadata;
    }

    QoEInfo getQoEInfo() {
        return this.qoeInfo;
    }

    double getPlayhead() {
        return this.playhead;
    }

    void clearAdBreakInfo() {
        this.adBreakInfo = null;
    }

    void clearAdInfo() {
        this.adInfo = null;
        this.adMetadata.clear();
    }

    void clearChapterInfo() {
        this.chapterInfo = null;
        this.chapterMetadata.clear();
    }

    void enterState(MediaPlayBackState mediaPlayBackState) {
        Log.trace("Media", LOG_TAG, "enterState - " + mediaPlayBackState.toString(), new Object[0]);
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[mediaPlayBackState.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            this.playState = mediaPlayBackState;
            return;
        }
        if (i == 4) {
            this.buffering = true;
        } else if (i != 5) {
            Log.trace("Media", LOG_TAG, "enterState - Invalid state passed to Enter State ", mediaPlayBackState.toString());
        } else {
            this.seeking = true;
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.media.internal.MediaContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState;

        static {
            int[] iArr = new int[MediaPlayBackState.values().length];
            $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState = iArr;
            try {
                iArr[MediaPlayBackState.Play.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Pause.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Stall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Buffer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Seek.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[MediaPlayBackState.Init.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    void exitState(MediaPlayBackState mediaPlayBackState) {
        Log.trace("Media", LOG_TAG, "exitState - " + mediaPlayBackState.toString(), new Object[0]);
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[mediaPlayBackState.ordinal()];
        if (i == 4) {
            this.buffering = false;
        } else if (i != 5) {
            Log.trace("Media", LOG_TAG, "exitState - Invalid state passed to Exit State", mediaPlayBackState.toString());
        } else {
            this.seeking = false;
        }
    }

    boolean isInState(MediaPlayBackState mediaPlayBackState) {
        switch (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$media$internal$MediaPlayBackState[mediaPlayBackState.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 6:
                return this.playState == mediaPlayBackState;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return this.buffering;
            case 5:
                return this.seeking;
            default:
                return false;
        }
    }

    boolean isIdle() {
        return !isInState(MediaPlayBackState.Play) || isInState(MediaPlayBackState.Buffer) || isInState(MediaPlayBackState.Seek);
    }

    boolean startState(StateInfo stateInfo) {
        if (!hasTrackedState(stateInfo) && hasReachedStateLimit()) {
            Log.debug("Media", LOG_TAG, "startState failed, already tracked max states (%d) during the current session.", 10);
            return false;
        }
        if (isInState(stateInfo)) {
            Log.debug("Media", LOG_TAG, "startState failed, state %s is already being tracked.", stateInfo.getStateName());
            return false;
        }
        this.states.put(stateInfo.getStateName(), Boolean.TRUE);
        return true;
    }

    boolean endState(StateInfo stateInfo) {
        if (!isInState(stateInfo)) {
            Log.debug("Media", LOG_TAG, "endState failed, state %s is not being tracked currently.", stateInfo.getStateName());
            return false;
        }
        this.states.put(stateInfo.getStateName(), Boolean.FALSE);
        return true;
    }

    boolean isInState(StateInfo stateInfo) {
        String stateName = stateInfo.getStateName();
        return this.states.containsKey(stateName) && this.states.get(stateName).booleanValue();
    }

    boolean hasTrackedState(StateInfo stateInfo) {
        return this.states.containsKey(stateInfo.getStateName());
    }

    ArrayList<StateInfo> getActiveTrackedStates() {
        ArrayList<StateInfo> arrayList = new ArrayList<>();
        for (Map.Entry<String, Boolean> entry : this.states.entrySet()) {
            if (entry.getValue().booleanValue()) {
                arrayList.add(StateInfo.create(entry.getKey()));
            }
        }
        return arrayList;
    }

    boolean hasReachedStateLimit() {
        return this.states.size() >= 10;
    }

    void clearState() {
        this.states.clear();
    }
}
