package com.adobe.marketing.mobile.services;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AndroidLoggingService implements Logging {
    private static final String TAG = "AdobeExperienceSDK";

    AndroidLoggingService() {
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void trace(String str, String str2) {
        android.util.Log.v(TAG, str + " - " + str2);
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void debug(String str, String str2) {
        android.util.Log.d(TAG, str + " - " + str2);
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void warning(String str, String str2) {
        android.util.Log.w(TAG, str + " - " + str2);
    }

    @Override // com.adobe.marketing.mobile.services.Logging
    public void error(String str, String str2) {
        android.util.Log.e(TAG, str + " - " + str2);
    }
}
