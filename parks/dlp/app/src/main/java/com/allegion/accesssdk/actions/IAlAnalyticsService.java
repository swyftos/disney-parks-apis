package com.allegion.accesssdk.actions;

import android.util.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
interface IAlAnalyticsService {
    void trackEvent(String str, String str2, Pair pair);

    void trackFail(String str, String str2, Pair pair);

    void trackSuccess(String str, String str2, Pair pair);
}
