package com.disney.wdpro.dlog;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
