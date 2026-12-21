package com.disney.wdpro.dlog;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface AndroidRecordEventHelper extends AndroidHelper {
    default boolean recordCustomEvent(String str, String str2, Map<String, Object> map) {
        return false;
    }
}
