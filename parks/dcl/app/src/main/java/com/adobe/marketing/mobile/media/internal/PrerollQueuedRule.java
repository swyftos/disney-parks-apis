package com.adobe.marketing.mobile.media.internal;

import java.util.Map;

/* JADX INFO: compiled from: MediaCollectionTracker.java */
/* JADX INFO: loaded from: classes2.dex */
class PrerollQueuedRule {
    Map<String, Object> ruleContext;
    int ruleName;

    PrerollQueuedRule(int i, Map<String, Object> map) {
        this.ruleName = i;
        this.ruleContext = map;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrerollQueuedRule)) {
            return false;
        }
        PrerollQueuedRule prerollQueuedRule = (PrerollQueuedRule) obj;
        return this.ruleName == prerollQueuedRule.ruleName && this.ruleContext.equals(prerollQueuedRule.ruleContext);
    }
}
