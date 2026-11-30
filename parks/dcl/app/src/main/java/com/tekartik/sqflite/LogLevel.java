package com.tekartik.sqflite;

import io.flutter.plugin.common.MethodCall;

/* JADX INFO: loaded from: classes6.dex */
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
