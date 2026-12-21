package com.wdpr.ee.ra.rahybrid.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UrlLoadingTracker {
    private Map<String, Integer> mainUrlList = Collections.synchronizedMap(new HashMap());

    public synchronized void addUrlCurrentlyLoadingToStateHistory(String str) {
        this.mainUrlList.clear();
        this.mainUrlList.put(str, 0);
    }

    public synchronized boolean checkIfErrorIsMainUrlAndAddIfNeeded(String str) {
        Integer num = this.mainUrlList.get(str);
        if (num == null) {
            return false;
        }
        if (num.intValue() != 0) {
            return false;
        }
        this.mainUrlList.put(str, 1);
        return true;
    }
}
