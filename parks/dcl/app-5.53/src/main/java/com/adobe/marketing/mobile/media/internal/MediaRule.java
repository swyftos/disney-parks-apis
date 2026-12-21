package com.adobe.marketing.mobile.media.internal;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MediaRuleEngine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaRule {
    private final String description;
    private final int name;
    private final List<IMediaRuleCallback> actionList = new LinkedList();
    private final List<MediaPredicate> predicateList = new LinkedList();

    MediaRule(int i, String str) {
        this.name = i;
        this.description = str;
    }

    int getName() {
        return this.name;
    }

    String getDescription() {
        return this.description;
    }

    MediaRule addPredicate(IMediaRuleCallback iMediaRuleCallback, boolean z, String str) {
        this.predicateList.add(new MediaPredicate(iMediaRuleCallback, z, str));
        return this;
    }

    MediaRule addAction(IMediaRuleCallback iMediaRuleCallback) {
        this.actionList.add(iMediaRuleCallback);
        return this;
    }

    MediaRuleResponse runPredicates(Map<String, Object> map) {
        for (MediaPredicate mediaPredicate : this.predicateList) {
            IMediaRuleCallback iMediaRuleCallback = mediaPredicate.fn;
            if (iMediaRuleCallback.call(null, map) != mediaPredicate.expectedValue) {
                return new MediaRuleResponse(false, mediaPredicate.msg);
            }
        }
        return new MediaRuleResponse(true, "");
    }

    boolean runActions(Map<String, Object> map) {
        Iterator<IMediaRuleCallback> it = this.actionList.iterator();
        while (it.hasNext()) {
            if (!it.next().call(null, map)) {
                return false;
            }
        }
        return true;
    }
}
