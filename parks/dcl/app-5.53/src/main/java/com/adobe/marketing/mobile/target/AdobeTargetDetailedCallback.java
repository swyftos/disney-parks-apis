package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.AdobeError;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public interface AdobeTargetDetailedCallback {
    void call(String str, Map<String, Object> map);

    void fail(AdobeError adobeError);
}
