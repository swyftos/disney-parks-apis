package co.ujet.android.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import co.ujet.android.activity.UjetRestoreActivity;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.service.UjetInAppIvrCallService;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class UjetUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
    public final Context a;
    public final Thread.UncaughtExceptionHandler b;
    public final SharedPreferences c;

    public UjetUncaughtExceptionHandler(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = context;
        this.b = uncaughtExceptionHandler;
        this.c = context.getSharedPreferences("co.ujet.android.crash", 0);
    }

    public static boolean a(Throwable th) {
        if (th != null && th.getStackTrace() != null) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(UjetCallService.class.getName()) || stackTraceElement.getClassName().equals(UjetChatService.class.getName()) || stackTraceElement.getClassName().equals(UjetInAppIvrCallService.class.getName())) {
                    return true;
                }
            }
        }
        if (th != null && th.getCause() != null && th.getCause().getStackTrace() != null) {
            for (StackTraceElement stackTraceElement2 : th.getCause().getStackTrace()) {
                if (stackTraceElement2.getClassName().equals(UjetCallService.class.getName()) || stackTraceElement2.getClassName().equals(UjetChatService.class.getName()) || stackTraceElement2.getClassName().equals(UjetInAppIvrCallService.class.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(Throwable th) {
        if (System.currentTimeMillis() - this.c.getLong("time", 0L) > 900000) {
            return false;
        }
        return th.getClass().getName().equals(this.c.getString("cls", null)) && th.getMessage() != null && th.getMessage().equals(this.c.getString("msg", null)) && th.getStackTrace() != null && th.getStackTrace().length > 0 && th.getStackTrace()[0].getLineNumber() == this.c.getInt("st_line", 0) && th.getStackTrace()[0].getClassName().equals(this.c.getString("st_cls", null)) && th.getStackTrace()[0].getFileName().equals(this.c.getString("st_file", null)) && th.getStackTrace()[0].getMethodName().equals(this.c.getString("st_method", null));
    }

    public final void c(Throwable th) {
        if (ServiceUtil.a(this.a, UjetCallService.class)) {
            LogInstrumentation.d("UJET", "Crashed during the call. Will restore the call");
            UjetRestoreActivity.a(this.a, "UNCAUGHT EXCEPTION", th, 1);
        } else if (ServiceUtil.a(this.a, UjetChatService.class)) {
            LogInstrumentation.d("UJET", "Crashed during the chat. Will restore the chat");
            UjetRestoreActivity.a(this.a, "UNCAUGHT EXCEPTION", th, 2);
        } else if (ServiceUtil.a(this.a, UjetInAppIvrCallService.class)) {
            LogInstrumentation.d("UJET", "Crashed during the in-app ivr. Will restore the in-app ivr");
            UjetRestoreActivity.a(this.a, "UNCAUGHT EXCEPTION", th, 3);
        } else {
            LogInstrumentation.d("UJET", "Crashed before the comm. Will restore entry screen");
            UjetRestoreActivity.a(this.a, "UNCAUGHT EXCEPTION", th, 0);
        }
    }

    public final void d(Throwable th) {
        String name = th.getClass().getName();
        String message = th.getMessage();
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        if (this.c.edit().putLong("time", System.currentTimeMillis()).putString("cls", name).putString("msg", message).putInt("st_line", stackTraceElement.getLineNumber()).putString("st_cls", stackTraceElement.getClassName()).putString("st_file", stackTraceElement.getFileName()).putString("st_method", stackTraceElement.getMethodName()).commit()) {
            LogInstrumentation.d("UJET", "Saved last exception");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[LOOP:1: B:18:0x003e->B:38:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        StackTraceElement[] stackTrace;
        int length;
        int i;
        if (th == null || th.getStackTrace() == null) {
            if (th != null && th.getCause() != null && th.getCause().getStackTrace() != null) {
                stackTrace = th.getCause().getStackTrace();
                length = stackTrace.length;
                while (true) {
                    if (i < length) {
                        i = stackTrace[i].getClassName().startsWith("co.ujet.android.") ? 0 : i + 1;
                    }
                }
            }
            uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
                return;
            }
            return;
        }
        StackTraceElement[] stackTrace2 = th.getStackTrace();
        int length2 = stackTrace2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                if (th != null) {
                    stackTrace = th.getCause().getStackTrace();
                    length = stackTrace.length;
                    while (true) {
                        if (i < length) {
                            if (stackTrace[i].getClassName().startsWith("co.ujet.android.")) {
                            }
                        }
                    }
                }
                uncaughtExceptionHandler = this.b;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                }
                return;
            }
            if (!stackTrace2[i2].getClassName().startsWith("co.ujet.android.")) {
                i2++;
            }
        }
        try {
            if (b(th)) {
                if (this.c.edit().clear().commit()) {
                    LogInstrumentation.d("UJET", "Cleared last exception");
                }
                if (a(th)) {
                    LogInstrumentation.d("UJET", "Same exception occurred in service");
                    UjetRestoreActivity.a(this.a, "UNCAUGHT EXCEPTION 2", th, 5);
                } else {
                    LogInstrumentation.d("UJET", "Same exception occurred");
                    UjetRestoreActivity.a(this.a, "UNCAUGHT EXCEPTION 2", th, 4);
                }
            } else {
                LogInstrumentation.d("UJET", "Begin to restore last activity");
                d(th);
                c(th);
            }
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Exception unused) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        }
    }
}
