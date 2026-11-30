package com.renderheads.AVPro.Video;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.text.MessageFormat;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public abstract class AVPLog {
    public static String BuildLogMessage(String str, int i) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String[] strArrSplit = stackTrace[4].getClassName().split("\\.");
        String str2 = strArrSplit[strArrSplit.length - 1];
        String methodName = stackTrace[4].getMethodName();
        String[] strArr = {"❌", "⚠️", "💬️", "🐞", "🗣"};
        if (i != 0) {
            return MessageFormat.format("{3} {0}.{1} - {2}", str2, methodName, str, strArr[i - 1]);
        }
        throw null;
    }

    public static void Debug(String str, Object... objArr) {
        if (AVPLog$LogLevel$EnumUnboxingSharedUtility.compareTo(3, 4) < 0) {
            return;
        }
        BuildLogMessage(MessageFormat.format(str, objArr), 4);
    }

    public static void Error(String str, Object... objArr) {
        if (AVPLog$LogLevel$EnumUnboxingSharedUtility.compareTo(3, 1) < 0) {
            return;
        }
        LogInstrumentation.e("AVProVideo", BuildLogMessage(MessageFormat.format(str, objArr), 1));
    }

    public static void Info(String str, Object... objArr) {
        if (AVPLog$LogLevel$EnumUnboxingSharedUtility.compareTo(3, 3) < 0) {
            return;
        }
        LogInstrumentation.i("AVProVideo", BuildLogMessage(MessageFormat.format(str, objArr), 3));
    }

    public static void Verbose(String str, Object... objArr) {
        if (AVPLog$LogLevel$EnumUnboxingSharedUtility.compareTo(3, 5) < 0) {
            return;
        }
        BuildLogMessage(MessageFormat.format(str, objArr), 5);
    }
}
