package org.altbeacon.beacon.logging;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface Logger {
    void d(String str, String str2, Object... objArr);

    void e(String str, String str2, Object... objArr);

    void e(Throwable th, String str, String str2, Object... objArr);

    void i(String str, String str2, Object... objArr);

    void w(String str, String str2, Object... objArr);

    void w(Throwable th, String str, String str2, Object... objArr);
}
