package com.adobe.marketing.mobile.services;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class AndroidLoggingService implements Logging {
    private static final String TAG = "AdobeExperienceSDK";

    AndroidLoggingService() {
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void trace(String str, String str2) {
        LogInstrumentation.v(TAG, str + " - " + str2);
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void debug(String str, String str2) {
        LogInstrumentation.d(TAG, str + " - " + str2);
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void warning(String str, String str2) {
        LogInstrumentation.w(TAG, str + " - " + str2);
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void error(String str, String str2) {
        LogInstrumentation.e(TAG, str + " - " + str2);
    }
}
