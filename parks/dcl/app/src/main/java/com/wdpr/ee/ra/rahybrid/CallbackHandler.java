package com.wdpr.ee.ra.rahybrid;

import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CallbackHandler<T> {
    public void onMessage(String str, T t) {
    }

    public void onError(String str, Throwable th) {
        RAHybridLog.e(str, "CallbackHandler Error", th);
    }
}
