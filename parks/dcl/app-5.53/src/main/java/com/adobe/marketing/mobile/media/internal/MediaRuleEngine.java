package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaRuleEngine {
    private static final String LOG_TAG = "MediaRuleEngine";
    private static final String RULE_NOT_FOUND = "Matching rule not found";
    private IMediaRuleCallback enterFunction;
    private IMediaRuleCallback exitFunction;
    private final Map<Integer, MediaRule> rulesMap = new HashMap();

    public boolean addRule(MediaRule mediaRule) {
        if (this.rulesMap.containsKey(Integer.valueOf(mediaRule.getName()))) {
            return false;
        }
        this.rulesMap.put(Integer.valueOf(mediaRule.getName()), mediaRule);
        return true;
    }

    public void onEnterRule(IMediaRuleCallback iMediaRuleCallback) {
        this.enterFunction = iMediaRuleCallback;
    }

    public void onExitRule(IMediaRuleCallback iMediaRuleCallback) {
        this.exitFunction = iMediaRuleCallback;
    }

    public MediaRuleResponse processRule(int i) {
        return processRule(i, new HashMap());
    }

    public MediaRuleResponse processRule(int i, Map<String, Object> map) {
        if (!this.rulesMap.containsKey(Integer.valueOf(i))) {
            return new MediaRuleResponse(false, RULE_NOT_FOUND);
        }
        MediaRule mediaRule = this.rulesMap.get(Integer.valueOf(i));
        MediaRuleResponse mediaRuleResponseRunPredicates = mediaRule.runPredicates(map);
        if (!mediaRuleResponseRunPredicates.isValid) {
            Log.trace("Media", LOG_TAG, "processRule - Predicates failed for MediaRule " + mediaRule.getDescription(), new Object[0]);
            return mediaRuleResponseRunPredicates;
        }
        IMediaRuleCallback iMediaRuleCallback = this.enterFunction;
        if (iMediaRuleCallback != null && !iMediaRuleCallback.call(mediaRule, map)) {
            Log.trace("Media", LOG_TAG, "processRule - Enter actions prevents further processing for MediaRule " + mediaRule.getDescription(), new Object[0]);
            return mediaRuleResponseRunPredicates;
        }
        if (!mediaRule.runActions(map)) {
            Log.trace("Media", LOG_TAG, "processRule - MediaRule action prevents further processing for MediaRule " + mediaRule.getDescription(), new Object[0]);
            return mediaRuleResponseRunPredicates;
        }
        IMediaRuleCallback iMediaRuleCallback2 = this.exitFunction;
        if (iMediaRuleCallback2 != null) {
            iMediaRuleCallback2.call(mediaRule, map);
        }
        return mediaRuleResponseRunPredicates;
    }
}
