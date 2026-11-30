package apptentive.com.android.util;

import apptentive.com.android.core.AndroidLoggerProvider;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.Logger;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.braze.Constants;
import com.braze.ui.actions.brazeactions.steps.StepData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Log.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u000e\u0010\u0010J7\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0012\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\t\u0010\u0014J7\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0012\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\u0014J7\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0012\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u0014J?\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0012\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u0015J3\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lapptentive/com/android/util/Log;", "", "<init>", "()V", "Lapptentive/com/android/util/LogTag;", "tag", "", "message", "", "v", "(Lapptentive/com/android/util/LogTag;Ljava/lang/String;)V", Constants.BRAZE_PUSH_NOTIFICATION_SOUND_DEFAULT_VALUE, "i", "w", "e", "", "(Lapptentive/com/android/util/LogTag;Ljava/lang/String;Ljava/lang/Throwable;)V", "format", "", StepData.ARGS, "(Lapptentive/com/android/util/LogTag;Ljava/lang/String;[Ljava/lang/Object;)V", "(Lapptentive/com/android/util/LogTag;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "Lapptentive/com/android/util/LogLevel;", "level", "throwable", AssuranceConstants.AssuranceEventType.LOG, "(Lapptentive/com/android/util/LogLevel;Lapptentive/com/android/util/LogTag;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "canLog", "(Lapptentive/com/android/util/LogLevel;)Z", "", "getMessagesWithTags", "(Ljava/lang/String;Lapptentive/com/android/util/LogTag;)Ljava/util/List;", "logLevel", "Lapptentive/com/android/util/LogLevel;", "getLogLevel", "()Lapptentive/com/android/util/LogLevel;", "setLogLevel", "(Lapptentive/com/android/util/LogLevel;)V", "Lapptentive/com/android/core/Logger;", "logger", "Lapptentive/com/android/core/Logger;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class Log {
    public static final Log INSTANCE = new Log();
    private static LogLevel logLevel = LogLevel.Info;
    private static final Logger logger;

    private Log() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Logger logger2;
        try {
            Provider<?> provider = DependencyProvider.INSTANCE.getLookup().get(Logger.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + Logger.class, null, 2, 0 == true ? 1 : 0);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.Logger");
            }
            logger2 = (Logger) obj;
            logger = logger2;
        } catch (Exception unused) {
            LogInstrumentation.w("Apptentive", "Failed to get logger from DependencyProvider. Registering and using fallback.");
            AndroidLoggerProvider androidLoggerProvider = new AndroidLoggerProvider("Apptentive");
            DependencyProvider.INSTANCE.getLookup().put(Logger.class, androidLoggerProvider);
            logger2 = androidLoggerProvider.get();
        }
    }

    public final void setLogLevel(LogLevel logLevel2) {
        Intrinsics.checkNotNullParameter(logLevel2, "<set-?>");
        logLevel = logLevel2;
    }

    @JvmStatic
    public static final void v(LogTag tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log$default(INSTANCE, LogLevel.Verbose, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void d(LogTag tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log$default(INSTANCE, LogLevel.Debug, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void i(LogTag tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log$default(INSTANCE, LogLevel.Info, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void w(LogTag tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log$default(INSTANCE, LogLevel.Warning, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void e(LogTag tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        log$default(INSTANCE, LogLevel.Error, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void e(LogTag tag, String message, Throwable e) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        INSTANCE.log(LogLevel.Error, tag, message, e);
    }

    @JvmStatic
    public static final void v(LogTag tag, String format, Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        log$default(INSTANCE, LogLevel.Verbose, tag, StringUtilsKt.tryFormat(format, Arrays.copyOf(args, args.length)), null, 8, null);
    }

    @JvmStatic
    public static final void d(LogTag tag, String format, Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        log$default(INSTANCE, LogLevel.Debug, tag, StringUtilsKt.tryFormat(format, Arrays.copyOf(args, args.length)), null, 8, null);
    }

    @JvmStatic
    public static final void w(LogTag tag, String format, Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        log$default(INSTANCE, LogLevel.Warning, tag, StringUtilsKt.tryFormat(format, Arrays.copyOf(args, args.length)), null, 8, null);
    }

    @JvmStatic
    public static final void e(LogTag tag, Throwable e, String format, Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        INSTANCE.log(LogLevel.Error, tag, StringUtilsKt.tryFormat(format, Arrays.copyOf(args, args.length)), e);
    }

    static /* synthetic */ void log$default(Log log, LogLevel logLevel2, LogTag logTag, String str, Throwable th, int i, Object obj) {
        if ((i & 8) != 0) {
            th = null;
        }
        log.log(logLevel2, logTag, str, th);
    }

    private final void log(LogLevel level, LogTag tag, String message, Throwable throwable) {
        if (canLog(level)) {
            Iterator<T> it = getMessagesWithTags(message, tag).iterator();
            while (it.hasNext()) {
                logger.log(level, (String) it.next());
            }
            if (throwable != null) {
                logger.log(level, throwable);
            }
        }
    }

    public final List<String> getMessagesWithTags(String message, LogTag tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        List<String> listChunked = StringsKt.chunked(message, 3900);
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(logger.isMainQueue() ? "Main Queue" : Thread.currentThread().getName());
        sb.append(AbstractJsonLexerKt.END_LIST);
        String string = sb.toString();
        String str = " [" + tag.getName() + AbstractJsonLexerKt.END_LIST;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listChunked) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(str);
            if (listChunked.size() > 1) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb3.append(i2);
                sb3.append('/');
                sb3.append(listChunked.size());
                sb3.append(AbstractJsonLexerKt.END_LIST);
                sb2.append(SafeJsonPrimitive.NULL_CHAR + sb3.toString());
            }
            sb2.append(SafeJsonPrimitive.NULL_CHAR + str2);
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            arrayList.add(string2);
            i = i2;
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean canLog(LogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return level.ordinal() >= logLevel.ordinal();
    }
}
