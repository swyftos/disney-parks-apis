package yj;

import com.contentsquare.android.internal.core.logmonitor.processing.LogContext;
import com.contentsquare.android.internal.core.logmonitor.processing.LogError;
import com.contentsquare.android.internal.core.logmonitor.processing.LogMessage;
import com.contentsquare.android.internal.core.logmonitor.processing.LogXpf;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nLogMonitorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogMonitorImpl.kt\ncom/contentsquare/android/internal/core/logmonitor/LogMonitorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class ub implements ti.c {
    public static final ub a = new ub();
    public static final aj.c b = new aj.c("LogMonitorImpl");

    @Override // ti.c
    public final void a(String str, Map<String, ? extends Object> map) {
        yc ycVarK;
        Intrinsics.checkNotNullParameter(str, "description");
        try {
            com.contentsquare.android.internal.core.logmonitor.processing.a aVar = com.contentsquare.android.internal.core.logmonitor.processing.a.WARN;
            LogContext logContext = new LogContext(str, pf.a(map));
            String str2 = tg.a;
            LogMessage logMessage = new LogMessage(aVar, (String) null, logContext, str2 != null ? new LogXpf(str2, tg.b, tg.c) : null, 10);
            uj.b bVarI = uj.b.i();
            if (bVarI == null || (ycVarK = bVarI.k()) == null) {
                return;
            }
            ycVarK.a(logMessage);
        } catch (IllegalStateException e) {
            b.h("Failed to save warning log: " + e.getMessage());
        }
    }

    @Override // ti.c
    public final void b(String str, String str2, String str3, String str4, Map<String, ? extends Object> map) {
        yc ycVarK;
        Intrinsics.checkNotNullParameter(str, "description");
        Intrinsics.checkNotNullParameter(str2, "errorType");
        Intrinsics.checkNotNullParameter(str3, "errorMessage");
        Intrinsics.checkNotNullParameter(str4, "stacktrace");
        try {
            com.contentsquare.android.internal.core.logmonitor.processing.a aVar = com.contentsquare.android.internal.core.logmonitor.processing.a.ERROR;
            LogContext logContext = new LogContext(str, pf.a(map));
            LogError logError = new LogError(str2, str3);
            String str5 = tg.a;
            LogMessage logMessage = new LogMessage(aVar, str4, logContext, logError, str5 != null ? new LogXpf(str5, tg.b, tg.c) : null);
            uj.b bVarI = uj.b.i();
            if (bVarI == null || (ycVarK = bVarI.k()) == null) {
                return;
            }
            ycVarK.a(logMessage);
        } catch (IllegalStateException e) {
            b.h("Failed to save error log: " + e.getMessage());
        }
    }

    @Override // ti.c
    public final void c(String str, String str2, Map<String, ? extends Object> map) {
        yc ycVarK;
        Intrinsics.checkNotNullParameter(str, "description");
        Intrinsics.checkNotNullParameter(str2, "stacktrace");
        try {
            com.contentsquare.android.internal.core.logmonitor.processing.a aVar = com.contentsquare.android.internal.core.logmonitor.processing.a.CRITICAL;
            LogContext logContext = new LogContext(str, pf.a(map));
            String str3 = tg.a;
            LogMessage logMessage = new LogMessage(aVar, str2, logContext, str3 != null ? new LogXpf(str3, tg.b, tg.c) : null, 8);
            uj.b bVarI = uj.b.i();
            if (bVarI == null || (ycVarK = bVarI.k()) == null) {
                return;
            }
            ycVarK.a(logMessage);
        } catch (IllegalStateException e) {
            b.h("Failed to save crash log: " + e.getMessage());
        }
    }
}
