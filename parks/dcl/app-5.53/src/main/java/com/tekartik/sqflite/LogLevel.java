package com.tekartik.sqflite;

import io.flutter.plugin.common.MethodCall;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class LogLevel {
    static boolean hasSqlLevel(int i) {
        return i >= 1;
    }

    static boolean hasVerboseLevel(int i) {
        return i >= 2;
    }

    static Integer getLogLevel(MethodCall methodCall) {
        return (Integer) methodCall.argument("logLevel");
    }
}
