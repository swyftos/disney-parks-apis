package com.wdpr.ee.ra.rahybrid;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
interface ICallbackHandler<T> {
    void onError(String str, Throwable th);

    void onMessage(String str, T t);
}
