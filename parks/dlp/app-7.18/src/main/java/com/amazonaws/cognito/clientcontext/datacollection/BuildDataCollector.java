package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class BuildDataCollector extends DataCollector {
    @Override // com.amazonaws.cognito.clientcontext.datacollection.DataCollector
    public Map<String, String> collect(Context context) {
        HashMap map = new HashMap();
        map.put(DataRecordKey.BRAND, Build.BRAND);
        map.put(DataRecordKey.FINGERPRINT, Build.FINGERPRINT);
        map.put(DataRecordKey.HARDWARE, Build.HARDWARE);
        map.put(DataRecordKey.MODEL, Build.MODEL);
        map.put(DataRecordKey.PRODUCT, Build.PRODUCT);
        map.put(DataRecordKey.BUILD_TYPE, Build.TYPE);
        map.put(DataRecordKey.VERSION_RELEASE, Build.VERSION.RELEASE);
        map.put(DataRecordKey.VERSION_SDK, Build.VERSION.SDK);
        return map;
    }
}
