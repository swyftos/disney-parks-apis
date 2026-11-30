package com.disney.id.android.core.logging;

import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: Stumper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J,\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/id/android/core/logging/Stumper;", "", "<init>", "()V", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/CoroutineScope;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/CoroutineScope;)V", "logObserver", "Lkotlinx/coroutines/Job;", "getLogObserver$IdentitySDK_release", "()Lkotlinx/coroutines/Job;", "error", "", "logTag", "", MessagingConstants.Inbox.UIKeys.MESSAGE, "category", "Lcom/disney/id/android/core/logging/LogCategory;", "throwable", "", "warn", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "debug", "trace", "e", "w", "i", "d", AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Stumper {
    private static final LogLevel DEFAULT_LOG_LEVEL;
    private static final String LIBRARY_NAME = "IdentitySDK";
    private static final String TAG = "Stumper";
    private static LogLevel logLevel;

    @Inject
    public CoroutineScope defaultScope;
    private final Job logObserver;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public Stumper() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        this.logObserver = BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final CoroutineScope getDefaultScope$IdentitySDK_release() {
        CoroutineScope coroutineScope = this.defaultScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultScope");
        return null;
    }

    public final void setDefaultScope$IdentitySDK_release(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.defaultScope = coroutineScope;
    }

    /* JADX INFO: renamed from: getLogObserver$IdentitySDK_release, reason: from getter */
    public final Job getLogObserver() {
        return this.logObserver;
    }

    /* JADX INFO: compiled from: Stumper.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J,\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/core/logging/Stumper$Companion;", "", "<init>", "()V", "LIBRARY_NAME", "", "TAG", "DEFAULT_LOG_LEVEL", "Lcom/disney/id/android/core/logging/LogLevel;", "getDEFAULT_LOG_LEVEL", "()Lcom/disney/id/android/core/logging/LogLevel;", "logLevel", "e", "", "logTag", MessagingConstants.Inbox.UIKeys.MESSAGE, "category", "Lcom/disney/id/android/core/logging/LogCategory;", "throwable", "", "w", "i", "d", AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY, "tag", "shouldLog", "", "requested", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LogLevel getDEFAULT_LOG_LEVEL() {
            return Stumper.DEFAULT_LOG_LEVEL;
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

        public final void e(String logTag, String message, LogCategory category, Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.ERROR)) {
                Log.e(tag(category, logTag), message, throwable);
            }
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

        public final void w(String logTag, String message, LogCategory category, Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.WARN)) {
                Log.w(tag(category, logTag), message, throwable);
            }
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

        public final void i(String logTag, String message, LogCategory category, Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.INFO)) {
                Log.i(tag(category, logTag), message, throwable);
            }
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

        public final void d(String logTag, String message, LogCategory category, Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.DEBUG)) {
                Log.d(tag(category, logTag), message, throwable);
            }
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

        public final void t(String logTag, String message, LogCategory category, Throwable throwable) {
            Intrinsics.checkNotNullParameter(logTag, "logTag");
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            Intrinsics.checkNotNullParameter(category, "category");
            if (shouldLog(LogLevel.TRACE)) {
                Log.v(tag(category, logTag), message, throwable);
            }
        }

        private final String tag(LogCategory category, String tag) {
            return "IdentitySDK:" + category.getTag() + ":" + tag;
        }

        private final boolean shouldLog(LogLevel requested) {
            return Stumper.logLevel != LogLevel.NONE && Stumper.logLevel.getValue() <= requested.getValue();
        }
    }

    static {
        LogLevel logLevel2 = LogLevel.ERROR;
        DEFAULT_LOG_LEVEL = logLevel2;
        logLevel = logLevel2;
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.logging.Stumper$1, reason: invalid class name */
    /* JADX INFO: compiled from: Stumper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.core.logging.Stumper$1", f = "Stumper.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Stumper.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LogLevel> logLevelFlow$IdentitySDK_release = Identity.Companion.getLogLevelFlow$IdentitySDK_release();
                final Stumper stumper = Stumper.this;
                this.label = 1;
                if (logLevelFlow$IdentitySDK_release.collect(new FlowCollector() { // from class: com.disney.id.android.core.logging.Stumper.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LogLevel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LogLevel logLevel, Continuation<? super Unit> continuation) {
                        Stumper.d$default(stumper, Stumper.TAG, "setting log level to " + logLevel, null, null, 12, null);
                        Companion companion = Stumper.INSTANCE;
                        Stumper.logLevel = logLevel;
                        Stumper.d$default(stumper, Stumper.TAG, "log level has been updated " + logLevel, null, null, 12, null);
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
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

    public final void error(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.e(logTag, message, category, throwable);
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

    public final void warn(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.w(logTag, message, category, throwable);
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

    public final void info(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.i(logTag, message, category, throwable);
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

    public final void debug(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.d(logTag, message, category, throwable);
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

    public final void trace(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        INSTANCE.t(logTag, message, category, throwable);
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

    public final void e(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        error(logTag, message, category, throwable);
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

    public final void w(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        warn(logTag, message, category, throwable);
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

    public final void i(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        info(logTag, message, category, throwable);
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

    public final void d(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        debug(logTag, message, category, throwable);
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

    public final void t(String logTag, String message, LogCategory category, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
        Intrinsics.checkNotNullParameter(category, "category");
        trace(logTag, message, category, throwable);
    }
}
