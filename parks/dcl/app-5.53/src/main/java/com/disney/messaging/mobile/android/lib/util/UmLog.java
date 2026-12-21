package com.disney.messaging.mobile.android.lib.util;

import com.disney.messaging.mobile.android.lib.config.BeansContainer;
import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class UmLog {
    public static LogLevel logLevel;
    public static SettingsProvider settingsProvider;

    public enum LogLevel {
        NONE,
        ERROR,
        WARN,
        INFO,
        FULL
    }

    private static SettingsProvider getSettingsProvider() {
        if (settingsProvider == null) {
            settingsProvider = BeansContainer.getInstance().getSettingsProvider();
        }
        return settingsProvider;
    }

    private static LogLevel getLogLevel() {
        if (logLevel == null) {
            logLevel = getSettingsProvider().getLogLevel();
        }
        return logLevel;
    }

    public static void status(String str, Object... objArr) {
        if (getLogLevel().ordinal() >= LogLevel.INFO.ordinal()) {
            LogInstrumentation.d("UM Lib", String.format(str, objArr));
        }
    }

    public static void apiCall(String str, Object... objArr) {
        if (getLogLevel().ordinal() >= LogLevel.INFO.ordinal()) {
            LogInstrumentation.d("UM Lib", String.format(str, objArr));
        }
    }

    public static void warning(String str, Object... objArr) {
        if (getLogLevel().ordinal() >= LogLevel.WARN.ordinal()) {
            LogInstrumentation.w("UM Lib", String.format(str, objArr));
        }
    }

    public static void error(String str, Object... objArr) {
        if (getLogLevel().ordinal() >= LogLevel.ERROR.ordinal()) {
            LogInstrumentation.w("UM Lib", String.format(str, objArr));
        }
    }
}
