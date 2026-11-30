package com.disney.id.android.core.logging;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.j;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ3\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\rJ3\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\rJ3\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\rJ3\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\rJ3\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\rJ3\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0013\u0010\rJ3\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\rJ3\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\rJ3\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\rR\"\u0010\u0018\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/id/android/core/logging/Stumper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "logTag", "message", "Lcom/disney/id/android/core/logging/LogCategory;", "category", C4Constants.LogDomain.DEFAULT, "throwable", C4Constants.LogDomain.DEFAULT, "error", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/logging/LogCategory;Ljava/lang/Throwable;)V", "warn", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "debug", "trace", "e", "w", "i", "d", "t", "Lkotlinx/coroutines/p0;", "defaultScope", "Lkotlinx/coroutines/p0;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/p0;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/p0;)V", "Lkotlinx/coroutines/f2;", "logObserver", "Lkotlinx/coroutines/f2;", "getLogObserver$IdentitySDK_release", "()Lkotlinx/coroutines/f2;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Stumper {

    @NotNull
    private static final LogLevel DEFAULT_LOG_LEVEL;

    @NotNull
    private static final String LIBRARY_NAME = "IdentitySDK";

    @NotNull
    private static final String TAG = "Stumper";

    @NotNull
    private static LogLevel logLevel;

    @Inject
    public p0 defaultScope;

    @NotNull
    private final f2 logObserver;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.core.logging.Stumper$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.core.logging.Stumper$1", f = "Stumper.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Stumper.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LogLevel> logLevelFlow$IdentitySDK_release = Identity.Companion.getLogLevelFlow$IdentitySDK_release();
                final Stumper stumper = Stumper.this;
                j jVar = new j() { // from class: com.disney.id.android.core.logging.Stumper.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LogLevel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LogLevel logLevel, Continuation<? super Unit> continuation) {
                        Stumper.d$default(stumper, Stumper.TAG, "setting log level to " + logLevel, null, null, 12, null);
                        Stumper.logLevel = logLevel;
                        Stumper.d$default(stumper, Stumper.TAG, "log level has been updated " + logLevel, null, null, 12, null);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (logLevelFlow$IdentitySDK_release.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/core/logging/Stumper$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "LIBRARY_NAME", C4Constants.LogDomain.DEFAULT, "TAG", "DEFAULT_LOG_LEVEL", "Lcom/disney/id/android/core/logging/LogLevel;", "getDEFAULT_LOG_LEVEL", "()Lcom/disney/id/android/core/logging/LogLevel;", "logLevel", "e", C4Constants.LogDomain.DEFAULT, "logTag", "message", "category", "Lcom/disney/id/android/core/logging/LogCategory;", "throwable", C4Constants.LogDomain.DEFAULT, "w", "i", "d", "t", "tag", "shouldLog", C4Constants.LogDomain.DEFAULT, "requested", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void d$default(Companion companion, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
            if ((i & 4) != 0) {
                logCategory = LogCategory.DEFAULT;
            }
            if ((i & 8) != 0) {
                th = null;
            }
            companion.d(str, str2, logCategory, th);
        }

        public static /* synthetic */ void e$default(Companion companion, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
            if ((i & 4) != 0) {
                logCategory = LogCategory.DEFAULT;
            }
            if ((i & 8) != 0) {
                th = null;
            }
            companion.e(str, str2, logCategory, th);
        }

        public static /* synthetic */ void i$default(Companion companion, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
            if ((i & 4) != 0) {
                logCategory = LogCategory.DEFAULT;
            }
            if ((i & 8) != 0) {
                th = null;
            }
            companion.i(str, str2, logCategory, th);
        }

        private final boolean shouldLog(LogLevel requested) {
            return Stumper.logLevel != LogLevel.NONE && Stumper.logLevel.getValue() <= requested.getValue();
        }

        public static /* synthetic */ void t$default(Companion companion, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
            if ((i & 4) != 0) {
                logCategory = LogCategory.DEFAULT;
            }
            if ((i & 8) != 0) {
                th = null;
            }
            companion.t(str, str2, logCategory, th);
        }

        private final String tag(LogCategory category, String tag) {
            return "IdentitySDK:" + category.getTag() + ":" + tag;
        }

        public static /* synthetic */ void w$default(Companion companion, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
            if ((i & 4) != 0) {
                logCategory = LogCategory.DEFAULT;
            }
            if ((i & 8) != 0) {
                th = null;
            }
            companion.w(str, str2, logCategory, th);
        }

        public final void d(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.DEBUG)) {
                LogInstrumentation.d(tag(category, logTag), message, throwable);
            }
        }

        public final void e(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.ERROR)) {
                LogInstrumentation.e(tag(category, logTag), message, throwable);
            }
        }

        @NotNull
        public final LogLevel getDEFAULT_LOG_LEVEL() {
            return Stumper.DEFAULT_LOG_LEVEL;
        }

        public final void i(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.INFO)) {
                LogInstrumentation.i(tag(category, logTag), message, throwable);
            }
        }

        public final void t(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.TRACE)) {
                LogInstrumentation.v(tag(category, logTag), message, throwable);
            }
        }

        public final void w(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.WARN)) {
                LogInstrumentation.w(tag(category, logTag), message, throwable);
            }
        }

        private Companion() {
        }
    }

    static {
        LogLevel logLevel2 = LogLevel.ERROR;
        DEFAULT_LOG_LEVEL = logLevel2;
        logLevel = logLevel2;
    }

    public Stumper() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        this.logObserver = i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public static /* synthetic */ void d$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.d(str, str2, logCategory, th);
    }

    public static /* synthetic */ void debug$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.debug(str, str2, logCategory, th);
    }

    public static /* synthetic */ void e$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.e(str, str2, logCategory, th);
    }

    public static /* synthetic */ void error$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.error(str, str2, logCategory, th);
    }

    public static /* synthetic */ void i$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.i(str, str2, logCategory, th);
    }

    public static /* synthetic */ void info$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.info(str, str2, logCategory, th);
    }

    public static /* synthetic */ void t$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.t(str, str2, logCategory, th);
    }

    public static /* synthetic */ void trace$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.trace(str, str2, logCategory, th);
    }

    public static /* synthetic */ void w$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.w(str, str2, logCategory, th);
    }

    public static /* synthetic */ void warn$default(Stumper stumper, String str, String str2, LogCategory logCategory, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            logCategory = LogCategory.DEFAULT;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        stumper.warn(str, str2, logCategory, th);
    }

    public final void d(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        debug(logTag, message, category, throwable);
    }

    public final void debug(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.d(logTag, message, category, throwable);
    }

    public final void e(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        error(logTag, message, category, throwable);
    }

    public final void error(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.e(logTag, message, category, throwable);
    }

    @NotNull
    public final p0 getDefaultScope$IdentitySDK_release() {
        p0 p0Var = this.defaultScope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultScope");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getLogObserver$IdentitySDK_release, reason: from getter */
    public final f2 getLogObserver() {
        return this.logObserver;
    }

    public final void i(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        info(logTag, message, category, throwable);
    }

    public final void info(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.i(logTag, message, category, throwable);
    }

    public final void setDefaultScope$IdentitySDK_release(@NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.defaultScope = p0Var;
    }

    public final void t(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        trace(logTag, message, category, throwable);
    }

    public final void trace(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.t(logTag, message, category, throwable);
    }

    public final void w(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        warn(logTag, message, category, throwable);
    }

    public final void warn(@NotNull String logTag, @NotNull String message, @NotNull LogCategory category, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.w(logTag, message, category, throwable);
    }
}
