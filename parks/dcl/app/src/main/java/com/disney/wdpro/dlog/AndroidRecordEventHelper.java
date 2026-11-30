package com.disney.wdpro.dlog;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface AndroidRecordEventHelper extends AndroidHelper {
    default boolean recordCustomEvent(String str, String str2, Map<String, Object> map) {
        return false;
    }
}
