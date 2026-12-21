package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MediaCollectionTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
enum MediaRuleName {
    Invalid,
    MediaStart,
    MediaComplete,
    MediaSkip,
    AdBreakStart,
    AdBreakComplete,
    AdStart,
    AdComplete,
    AdSkip,
    ChapterStart,
    ChapterComplete,
    ChapterSkip,
    Play,
    Pause,
    SeekStart,
    SeekComplete,
    BufferStart,
    BufferComplete,
    BitrateChange,
    Error,
    QoEUpdate,
    PlayheadUpdate,
    StateStart,
    StateEnd;

    static final Map<String, MediaRuleName> eventToRuleMapping;

    static {
        MediaRuleName mediaRuleName = MediaStart;
        MediaRuleName mediaRuleName2 = MediaComplete;
        MediaRuleName mediaRuleName3 = MediaSkip;
        MediaRuleName mediaRuleName4 = AdBreakStart;
        MediaRuleName mediaRuleName5 = AdBreakComplete;
        MediaRuleName mediaRuleName6 = AdStart;
        MediaRuleName mediaRuleName7 = AdComplete;
        MediaRuleName mediaRuleName8 = AdSkip;
        MediaRuleName mediaRuleName9 = ChapterStart;
        MediaRuleName mediaRuleName10 = ChapterComplete;
        MediaRuleName mediaRuleName11 = ChapterSkip;
        MediaRuleName mediaRuleName12 = Play;
        MediaRuleName mediaRuleName13 = Pause;
        MediaRuleName mediaRuleName14 = SeekStart;
        MediaRuleName mediaRuleName15 = SeekComplete;
        MediaRuleName mediaRuleName16 = BufferStart;
        MediaRuleName mediaRuleName17 = BufferComplete;
        MediaRuleName mediaRuleName18 = BitrateChange;
        MediaRuleName mediaRuleName19 = Error;
        MediaRuleName mediaRuleName20 = QoEUpdate;
        MediaRuleName mediaRuleName21 = PlayheadUpdate;
        MediaRuleName mediaRuleName22 = StateStart;
        MediaRuleName mediaRuleName23 = StateEnd;
        HashMap map = new HashMap();
        eventToRuleMapping = map;
        map.put("sessionstart", mediaRuleName);
        map.put("complete", mediaRuleName2);
        map.put("sessionend", mediaRuleName3);
        map.put("play", mediaRuleName12);
        map.put("pause", mediaRuleName13);
        map.put("adbreakstart", mediaRuleName4);
        map.put("adbreakcomplete", mediaRuleName5);
        map.put("adstart", mediaRuleName6);
        map.put("adcomplete", mediaRuleName7);
        map.put("adskip", mediaRuleName8);
        map.put("chapterstart", mediaRuleName9);
        map.put("chaptercomplete", mediaRuleName10);
        map.put("chapterskip", mediaRuleName11);
        map.put("seekstart", mediaRuleName14);
        map.put("seekcomplete", mediaRuleName15);
        map.put("bufferstart", mediaRuleName16);
        map.put("buffercomplete", mediaRuleName17);
        map.put("bitratechange", mediaRuleName18);
        map.put("qoeupdate", mediaRuleName20);
        map.put(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, mediaRuleName19);
        map.put("playheadupdate", mediaRuleName21);
        map.put("statestart", mediaRuleName22);
        map.put("stateend", mediaRuleName23);
    }

    static MediaRuleName eventNameToRule(String str) {
        Map<String, MediaRuleName> map = eventToRuleMapping;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return Invalid;
    }
}
