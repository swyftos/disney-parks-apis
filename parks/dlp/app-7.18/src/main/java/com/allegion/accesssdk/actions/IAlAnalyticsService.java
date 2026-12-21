package com.allegion.accesssdk.actions;

import android.util.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
interface IAlAnalyticsService {
    void trackEvent(String str, String str2, Pair pair);

    void trackFail(String str, String str2, Pair pair);

    void trackSuccess(String str, String str2, Pair pair);
}
