package com.adobe.marketing.mobile.media.internal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaSessionIDManager {
    private static final int MAX_ALLOWED_FAILURE = 2;
    private final Map<String, MediaSessionState> sessionsMap = new LinkedHashMap();
    private final Map<String, Integer> sessionFailuresMap = new HashMap();

    enum MediaSessionState {
        Invalid,
        Active,
        Complete,
        Reported,
        Failed
    }

    MediaSessionIDManager(Set<String> set) {
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            this.sessionsMap.put(it.next(), MediaSessionState.Complete);
        }
    }

    String startActiveSession() {
        String string = UUID.randomUUID().toString();
        this.sessionsMap.put(string, MediaSessionState.Active);
        return string;
    }

    boolean isSessionActive(String str) {
        return this.sessionsMap.containsKey(str) && this.sessionsMap.get(str) == MediaSessionState.Active;
    }

    void updateSessionState(String str, MediaSessionState mediaSessionState) {
        if (this.sessionsMap.containsKey(str)) {
            this.sessionsMap.put(str, mediaSessionState);
            if (mediaSessionState == MediaSessionState.Failed) {
                this.sessionFailuresMap.put(str, Integer.valueOf((this.sessionFailuresMap.get(str) == null ? 0 : this.sessionFailuresMap.get(str).intValue()) + 1));
            }
        }
    }

    String getSessionToReport() {
        for (Map.Entry<String, MediaSessionState> entry : this.sessionsMap.entrySet()) {
            MediaSessionState value = entry.getValue();
            if (value == MediaSessionState.Complete) {
                return entry.getKey();
            }
            if (value == MediaSessionState.Failed) {
                if ((this.sessionFailuresMap.get(entry.getKey()) == null ? 0 : this.sessionFailuresMap.get(entry.getKey()).intValue()) <= 2) {
                    return entry.getKey();
                }
            }
        }
        return null;
    }

    boolean shouldClearSession(String str) {
        MediaSessionState mediaSessionState;
        if (!this.sessionsMap.containsKey(str) || (mediaSessionState = this.sessionsMap.get(str)) == MediaSessionState.Reported || mediaSessionState == MediaSessionState.Invalid) {
            return true;
        }
        if (mediaSessionState == MediaSessionState.Failed) {
            if ((this.sessionFailuresMap.get(str) == null ? 0 : this.sessionFailuresMap.get(str).intValue()) > 2) {
                return true;
            }
        }
        return false;
    }

    void clear() {
        this.sessionsMap.clear();
        this.sessionFailuresMap.clear();
    }
}
