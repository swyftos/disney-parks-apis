package hl0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010%\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010 \u0012\u0004\b$\u0010\u0003\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010#R*\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010\u0003\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lhl0/j;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lhl0/j$a;", "level", Utils.Str.EMPTY_STRING, "i", "(Lhl0/j$a;)Z", Utils.Str.EMPTY_STRING, "message", Utils.Str.EMPTY_STRING, "b", "(Ljava/lang/String;)V", "m", "d", "a", "l", "e", "k", "()Z", "Ljava/lang/Exception;", "exception", "j", "(Ljava/lang/Exception;)Ljava/lang/String;", "Lhl0/j$a;", "c", "()Lhl0/j$a;", "h", "(Lhl0/j$a;)V", "getLoggingLevel$annotations", "loggingLevel", "Z", "getLoggingEnabled", "g", "(Z)V", "getLoggingEnabled$annotations", "loggingEnabled", "Lgl0/a;", "loggerCallback", "Lgl0/a;", "getLoggerCallback", "()Lgl0/a;", "f", "(Lgl0/a;)V", "getLoggerCallback$annotations", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@Instrumented
public final class j {

    @NotNull
    public static final j a = new j();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static a loggingLevel = a.DEBUG;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static boolean loggingEnabled;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lhl0/j$a;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "level", "<init>", "(Ljava/lang/String;II)V", "I", "getLevel", "()I", "ERROR", "WARN", "INFO", "DEBUG", "VERBOSE", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public enum a {
        ERROR(1),
        WARN(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);

        private final int level;

        a(int i) {
            this.level = i;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    private j() {
    }

    @JvmStatic
    public static final void a(@Nullable String message) {
        if (loggingEnabled) {
            j jVar = a;
            if (!jVar.i(a.DEBUG) || message == null || message.length() <= 0 || jVar.k()) {
                return;
            }
            LogInstrumentation.d("BranchSDK", message);
        }
    }

    @JvmStatic
    public static final void b(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            j jVar = a;
            if (!jVar.i(a.ERROR) || message.length() <= 0 || jVar.k()) {
                return;
            }
            LogInstrumentation.e("BranchSDK", message);
        }
    }

    @NotNull
    public static final a c() {
        return loggingLevel;
    }

    @JvmStatic
    public static final void d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            j jVar = a;
            if (!jVar.i(a.INFO) || message.length() <= 0 || jVar.k()) {
                return;
            }
            LogInstrumentation.i("BranchSDK", message);
        }
    }

    @JvmStatic
    public static final void e(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.length() <= 0 || a.k()) {
            return;
        }
        LogInstrumentation.i("BranchSDK", message);
    }

    public static final void f(@Nullable gl0.a aVar) {
    }

    public static final void g(boolean z) {
        loggingEnabled = z;
    }

    public static final void h(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        loggingLevel = aVar;
    }

    private final boolean i(a level) {
        return level.getLevel() <= loggingLevel.getLevel();
    }

    @JvmStatic
    @NotNull
    public static final String j(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        StringWriter stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private final boolean k() {
        return false;
    }

    @JvmStatic
    public static final void l(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            j jVar = a;
            if (!jVar.i(a.VERBOSE) || message.length() <= 0 || jVar.k()) {
                return;
            }
            LogInstrumentation.v("BranchSDK", message);
        }
    }

    @JvmStatic
    public static final void m(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            j jVar = a;
            if (!jVar.i(a.WARN) || message.length() <= 0 || jVar.k()) {
                return;
            }
            LogInstrumentation.w("BranchSDK", message);
        }
    }
}
