package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyPiiQueue extends LegacyThirdPartyQueue {
    private static final String PII_HIT_CACHE = "ADBMobilePIICache.sqlite";
    private static LegacyPiiQueue _instance;
    private static final Object _instanceMutex = new Object();

    protected LegacyPiiQueue() {
    }

    @Override // com.adobe.marketing.mobile.LegacyThirdPartyQueue
    protected String threadSuffix() {
        return SignalConstants.EventDataKeys.Signal.RULES_RESPONSE_CONSEQUENCE_TYPE_PII;
    }

    @Override // com.adobe.marketing.mobile.LegacyThirdPartyQueue
    protected String logPrefix() {
        return "PII";
    }

    @Override // com.adobe.marketing.mobile.LegacyThirdPartyQueue
    protected String fileName() {
        return PII_HIT_CACHE;
    }

    protected static LegacyPiiQueue sharedInstance() {
        LegacyPiiQueue legacyPiiQueue;
        synchronized (_instanceMutex) {
            if (_instance == null) {
                _instance = new LegacyPiiQueue();
            }
            legacyPiiQueue = _instance;
        }
        return legacyPiiQueue;
    }

    @Override // com.adobe.marketing.mobile.LegacyThirdPartyQueue
    protected LegacyThirdPartyQueue getWorker() {
        return sharedInstance();
    }
}
