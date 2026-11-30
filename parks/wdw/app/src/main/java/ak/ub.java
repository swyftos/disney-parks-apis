package ak;

import com.contentsquare.android.internal.core.logmonitor.processing.LogContext;
import com.contentsquare.android.internal.core.logmonitor.processing.LogError;
import com.contentsquare.android.internal.core.logmonitor.processing.LogMessage;
import com.contentsquare.android.internal.core.logmonitor.processing.LogXpf;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nLogMonitorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogMonitorImpl.kt\ncom/contentsquare/android/internal/core/logmonitor/LogMonitorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class ub implements vi.c {

    @NotNull
    public static final ub a = new ub();

    @NotNull
    public static final cj.c b = new cj.c("LogMonitorImpl");

    @Override // vi.c
    public final void a(@NotNull String str, @Nullable Map<String, ? extends Object> map) {
        yc ycVarK;
        Intrinsics.checkNotNullParameter(str, "description");
        try {
            com.contentsquare.android.internal.core.logmonitor.processing.a aVar = com.contentsquare.android.internal.core.logmonitor.processing.a.WARN;
            LogContext logContext = new LogContext(str, pf.a(map));
            String str2 = tg.a;
            LogMessage logMessage = new LogMessage(aVar, (String) null, logContext, str2 != null ? new LogXpf(str2, tg.b, tg.c) : null, 10);
            wj.b bVarI = wj.b.i();
            if (bVarI == null || (ycVarK = bVarI.k()) == null) {
                return;
            }
            ycVarK.a(logMessage);
        } catch (IllegalStateException e) {
            b.h("Failed to save warning log: " + e.getMessage());
        }
    }

    @Override // vi.c
    public final void b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Map<String, ? extends Object> map) {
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
            wj.b bVarI = wj.b.i();
            if (bVarI == null || (ycVarK = bVarI.k()) == null) {
                return;
            }
            ycVarK.a(logMessage);
        } catch (IllegalStateException e) {
            b.h("Failed to save error log: " + e.getMessage());
        }
    }

    @Override // vi.c
    public final void c(@NotNull String str, @NotNull String str2, @Nullable Map<String, ? extends Object> map) {
        yc ycVarK;
        Intrinsics.checkNotNullParameter(str, "description");
        Intrinsics.checkNotNullParameter(str2, "stacktrace");
        try {
            com.contentsquare.android.internal.core.logmonitor.processing.a aVar = com.contentsquare.android.internal.core.logmonitor.processing.a.CRITICAL;
            LogContext logContext = new LogContext(str, pf.a(map));
            String str3 = tg.a;
            LogMessage logMessage = new LogMessage(aVar, str2, logContext, str3 != null ? new LogXpf(str3, tg.b, tg.c) : null, 8);
            wj.b bVarI = wj.b.i();
            if (bVarI == null || (ycVarK = bVarI.k()) == null) {
                return;
            }
            ycVarK.a(logMessage);
        } catch (IllegalStateException e) {
            b.h("Failed to save crash log: " + e.getMessage());
        }
    }
}
