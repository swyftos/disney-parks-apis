package com.wdpr.ee.ra.rahybrid;

/* JADX INFO: loaded from: classes31.dex */
interface ICallbackHandler<T> {
    void onError(String str, Throwable th);

    void onMessage(String str, T t);
}
