package com.disney.wdpro.dlog;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
interface LogPrinter {
    int d(String str, Object... objArr);

    int d(Throwable th, String str, Object... objArr);

    default int e(int i, Throwable th, String str, Object... objArr) {
        return 0;
    }

    int e(String str, Object... objArr);

    int e(Throwable th, String str, Object... objArr);

    int i(String str, Object... objArr);

    int i(Throwable th, String str, Object... objArr);

    default boolean logCustomEvent(String str, String str2, Map<String, Object> map) {
        return false;
    }

    void setLoggingLevel(int i);

    int v(String str, Object... objArr);

    int w(String str, Object... objArr);

    int w(Throwable th, String str, Object... objArr);
}
