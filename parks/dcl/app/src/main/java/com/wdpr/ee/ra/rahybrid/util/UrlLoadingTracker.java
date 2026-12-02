package com.wdpr.ee.ra.rahybrid.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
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
