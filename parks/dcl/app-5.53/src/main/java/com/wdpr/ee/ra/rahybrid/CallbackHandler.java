package com.wdpr.ee.ra.rahybrid;

import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class CallbackHandler<T> {
    public void onMessage(String str, T t) {
    }

    public void onError(String str, Throwable th) {
        RAHybridLog.e(str, "CallbackHandler Error", th);
    }
}
