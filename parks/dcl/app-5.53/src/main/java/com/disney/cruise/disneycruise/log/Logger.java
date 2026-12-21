package com.disney.cruise.disneycruise.log;

import com.braze.models.inappmessage.InAppMessageBase;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.utils.Utils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class Logger {

    public enum Tag {
        ACCESSIBILITY,
        ACTIVITY,
        ANALYTIC_EVENT,
        ANALYTICS,
        CHAT,
        CHAT_ACCOUNT_STATUS,
        CHAT_CONNECTIVITY,
        CHAT_CONNECTIVITY_LISTENERS,
        CHAT_INTENT,
        CHAT_GROUP,
        CHAT_MESSAGE,
        CHAT_PACKET,
        CHAT_PACKET_OUT,
        CHAT_PRESENCE,
        CHAT_NICKNAME,
        CHAT_ROSTER,
        CHAT_SHIP_TO_GUEST,
        COUNTDOWN,
        CONNECTIVITY,
        DATABASE,
        DECK_PLAN,
        DECK_IMAGE,
        ERROR,
        EMO,
        FEATURE_TOGGLE,
        GENERIC,
        DASHBOARD,
        AUTHENTICATION,
        FINDER,
        FILTER,
        DAY_SELECT,
        GTM,
        IMAGE,
        LOG_BUFFER,
        MAP,
        NAVIGATION,
        REMINDER,
        STARTUP,
        SYNC,
        UNKNOWN,
        USER_DATA,
        VOICE_REPLY
    }

    @Inject
    public Logger() {
    }

    public static int printLine(Tag tag, int priority, String msg, Throwable throwable) {
        logMessage(tag.name(), msg);
        if (throwable != null) {
            logException("Logger--" + tag, (Exception) throwable);
            return 0;
        }
        if (priority == 6) {
            logError("Logger--" + tag, msg);
            return 0;
        }
        if (priority == 4 || priority == 5 || priority == 3) {
            logMessage("Logger--" + tag, msg);
            return 0;
        }
        logMessage("Logger--" + tag, "e " + msg);
        return 0;
    }

    public static int i(Tag tag, Object s1, Object... args) {
        String strCString = cString(s1);
        if (args.length > 0) {
            strCString = String.format(strCString, args);
        }
        return printLine(tag, 4, strCString, null);
    }

    public static int e(Tag tag, Object s1, Object... args) {
        String strCString = cString(s1);
        if (args.length > 0) {
            strCString = String.format(strCString, args);
        }
        if (Utils.isDebuggable() && (s1 instanceof Throwable)) {
            ((Throwable) s1).printStackTrace();
        }
        return printLine(tag, 6, strCString, null);
    }

    public static void logError(String tag, String message) {
        if (Utils.isDebuggable()) {
            LogInstrumentation.e(tag, "**** " + message);
        }
    }

    public static void logMessage(String tag, String message) {
        if (!Utils.isDebuggable() || message.toLowerCase().contains("finder") || message.toLowerCase().contains("db.") || message.toLowerCase().contains("load.") || message.toLowerCase().contains("query") || message.toLowerCase().contains("sql") || message.toLowerCase().contains("analytics") || message.toLowerCase().contains("voyage") || message.toLowerCase().contains("dayselect") || message.toLowerCase().contains("deck") || tag.toLowerCase().contains("finder") || tag.toLowerCase().contains("dayselect") || tag.toLowerCase().contains("deck") || tag.toLowerCase().contains("chat") || tag.toLowerCase().contains("database") || tag.toLowerCase().contains("asmack") || tag.toLowerCase().contains(InAppMessageBase.MESSAGE)) {
            return;
        }
        LogInstrumentation.d(tag, "**** " + message);
    }

    public static void logException(String tag, Exception ex) {
        if (ex == null || !Utils.isDebuggable()) {
            return;
        }
        LogInstrumentation.e(tag, "**** " + ex.getMessage());
        LogInstrumentation.e(tag, "**** " + Arrays.toString(ex.getStackTrace()));
        ex.printStackTrace();
    }

    public static String cString(Object obj) {
        if (obj != null) {
            try {
                return obj.toString().trim();
            } catch (Exception e) {
                if (Utils.isDebuggable()) {
                    DclApplication.getInstance().getDclCommonsComponent().provideAppMetricsHelper().recordHandledException(e);
                    LogInstrumentation.e("Logger", "cString Exception " + e.getMessage());
                }
            }
        }
        return "";
    }
}
