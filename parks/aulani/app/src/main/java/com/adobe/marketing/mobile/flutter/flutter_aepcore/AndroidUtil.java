package com.adobe.marketing.mobile.flutter.flutter_aepcore;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class AndroidUtil {
    AndroidUtil() {
    }

    static void runOnUIThread(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }
}
