package com.segment.analytics.kotlin.core;

import com.google.common.net.HttpHeaders;
import com.segment.analytics.kotlin.core.platform.plugins.ContextPlugin;
import com.segment.analytics.kotlin.core.utilities.SegmentInstant;
import com.urbanairship.actions.FetchDeviceInfoAction;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sovran.kotlin.Store;
import sovran.kotlin.Subscriber;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003JA\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0003J5\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001e\u0010\u0018\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0017\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u001e\u0010\u0018\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0017\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u001b\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0080@ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010'\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010$R*\u0010)\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010;\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010H\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010*\u001a\u0004\bI\u0010,\"\u0004\bJ\u0010.R\"\u0010K\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010*\u001a\u0004\bL\u0010,\"\u0004\bM\u0010.R0\u0010O\u001a\u0010\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010U\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010<\u001a\u0004\bV\u0010>\"\u0004\bW\u0010@R\"\u0010X\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010<\u001a\u0004\bY\u0010>\"\u0004\bZ\u0010@R*\u0010[\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010<\u001a\u0004\b\\\u0010>\"\u0004\b]\u0010@R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010<R\u0016\u0010c\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010*R \u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010*R\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010*R\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010r\u001a\u00020q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR'\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006|"}, d2 = {"Lcom/segment/analytics/kotlin/core/Telemetry;", "Lsovran/kotlin/Subscriber;", "<init>", "()V", "", "send", "", "metric", "", FetchDeviceInfoAction.TAGS_KEY, "", "value", "log", "addRemoteMetric", "(Ljava/lang/String;Ljava/util/Map;ILjava/lang/String;)V", "Lcom/segment/analytics/kotlin/core/System;", "system", "systemUpdate", "(Lcom/segment/analytics/kotlin/core/System;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetQueue", "start", "reset", "Lkotlin/Function1;", "", "buildTags", "increment", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "flush", "Lsovran/kotlin/Store;", "store", "subscribe$core", "(Lsovran/kotlin/Store;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribe", "INVOKE_METRIC", "Ljava/lang/String;", "INVOKE_ERROR_METRIC", "INTEGRATION_METRIC", "INTEGRATION_ERROR_METRIC", "", "enable", "Z", "getEnable", "()Z", "setEnable", "(Z)V", "host", "getHost", "()Ljava/lang/String;", "setHost", "(Ljava/lang/String;)V", "", "sampleRate", "D", "getSampleRate", "()D", "setSampleRate", "(D)V", "flushTimer", "I", "getFlushTimer", "()I", "setFlushTimer", "(I)V", "Lcom/segment/analytics/kotlin/core/HTTPClient;", "httpClient", "Lcom/segment/analytics/kotlin/core/HTTPClient;", "getHttpClient", "()Lcom/segment/analytics/kotlin/core/HTTPClient;", "setHttpClient", "(Lcom/segment/analytics/kotlin/core/HTTPClient;)V", "sendWriteKeyOnError", "getSendWriteKeyOnError", "setSendWriteKeyOnError", "sendErrorLogData", "getSendErrorLogData", "setSendErrorLogData", "", "errorHandler", "Lkotlin/jvm/functions/Function1;", "getErrorHandler", "()Lkotlin/jvm/functions/Function1;", "setErrorHandler", "(Lkotlin/jvm/functions/Function1;)V", "maxQueueSize", "getMaxQueueSize", "setMaxQueueSize", "errorLogSizeMax", "getErrorLogSizeMax", "setErrorLogSizeMax", "maxQueueBytes", "getMaxQueueBytes", "setMaxQueueBytes", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/segment/analytics/kotlin/core/RemoteMetric;", "queue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "queueBytes", "queueSizeExceeded", "seenErrors", "Ljava/util/Map;", "started", "", "rateLimitEndTime", "J", "flushFirstError", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineScope;", "telemetryScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "telemetryDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Job;", "telemetryJob", "Lkotlinx/coroutines/Job;", "additionalTags$delegate", "Lkotlin/Lazy;", "getAdditionalTags", "()Ljava/util/Map;", "additionalTags", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Telemetry.kt\ncom/segment/analytics/kotlin/core/Telemetry\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,350:1\n467#2,7:351\n113#3:358\n1#4:359\n48#5,4:360\n*S KotlinDebug\n*F\n+ 1 Telemetry.kt\ncom/segment/analytics/kotlin/core/Telemetry\n*L\n197#1:351,7\n250#1:358\n101#1:360,4\n*E\n"})
public final class Telemetry implements Subscriber {

    @NotNull
    public static final String INTEGRATION_ERROR_METRIC = "analytics_mobile.integration.invoke.error";

    @NotNull
    public static final String INTEGRATION_METRIC = "analytics_mobile.integration.invoke";

    @NotNull
    public static final String INVOKE_ERROR_METRIC = "analytics_mobile.invoke.error";

    @NotNull
    public static final String INVOKE_METRIC = "analytics_mobile.invoke";

    /* JADX INFO: renamed from: additionalTags$delegate, reason: from kotlin metadata */
    private static final Lazy additionalTags;
    private static final CoroutineExceptionHandler exceptionHandler;
    private static int queueBytes;
    private static boolean queueSizeExceeded;
    private static long rateLimitEndTime;
    private static boolean sendErrorLogData;
    private static boolean started;
    private static ExecutorCoroutineDispatcher telemetryDispatcher;
    private static Job telemetryJob;
    private static CoroutineScope telemetryScope;

    @NotNull
    public static final Telemetry INSTANCE = new Telemetry();
    private static boolean enable = true;
    private static String host = Constants.DEFAULT_API_HOST;
    private static double sampleRate = 1.0d;
    private static int flushTimer = 30000;
    private static HTTPClient httpClient = new HTTPClient("", new MetricsRequestFactory());
    private static boolean sendWriteKeyOnError = true;
    private static Function1 errorHandler = Telemetry$errorHandler$1.INSTANCE;
    private static int maxQueueSize = 20;
    private static int errorLogSizeMax = 4000;
    private static int maxQueueBytes = 28000;
    private static final ConcurrentLinkedQueue queue = new ConcurrentLinkedQueue();
    private static final Map seenErrors = new LinkedHashMap();
    private static boolean flushFirstError = true;

    private Telemetry() {
    }

    static {
        Telemetry$special$$inlined$CoroutineExceptionHandler$1 telemetry$special$$inlined$CoroutineExceptionHandler$1 = new Telemetry$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
        exceptionHandler = telemetry$special$$inlined$CoroutineExceptionHandler$1;
        telemetryScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(telemetry$special$$inlined$CoroutineExceptionHandler$1));
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        telemetryDispatcher = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
        additionalTags = LazyKt.lazy(new Function0() { // from class: com.segment.analytics.kotlin.core.Telemetry$additionalTags$2
            public final Map invoke() {
                String property = java.lang.System.getProperty("os.version");
                Regex regex = new Regex("android[0-9][0-9]");
                Intrinsics.checkNotNullExpressionValue(property, "osVersion");
                MatchResult matchResultFind$default = Regex.find$default(regex, property, 0, 2, (Object) null);
                if (matchResultFind$default != null) {
                    property = matchResultFind$default.getValue();
                } else {
                    Regex regex2 = new Regex("[0-9]+");
                    Intrinsics.checkNotNullExpressionValue(property, "osVersion");
                    MatchResult matchResultFind$default2 = Regex.find$default(regex2, property, 0, 2, (Object) null);
                    if (matchResultFind$default2 != null) {
                        property = matchResultFind$default2.getValue();
                    }
                }
                return MapsKt.mapOf(TuplesKt.to("os", java.lang.System.getProperty("os.name") + '-' + property), TuplesKt.to("interpreter", java.lang.System.getProperty("java.vendor") + '-' + java.lang.System.getProperty("java.version")), TuplesKt.to(ContextPlugin.LIBRARY_KEY, "analytics.kotlin"), TuplesKt.to("library_version", "1.18.2"));
            }
        });
    }

    public final boolean getEnable() {
        return enable;
    }

    public final void setEnable(boolean z) {
        enable = z;
        if (z) {
            start();
        }
    }

    @NotNull
    public final String getHost() {
        return host;
    }

    public final void setHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        host = str;
    }

    public final double getSampleRate() {
        return sampleRate;
    }

    public final void setSampleRate(double d) {
        sampleRate = d;
    }

    public final int getFlushTimer() {
        return flushTimer;
    }

    public final void setFlushTimer(int i) {
        flushTimer = i;
    }

    @NotNull
    public final HTTPClient getHttpClient() {
        return httpClient;
    }

    public final void setHttpClient(@NotNull HTTPClient hTTPClient) {
        Intrinsics.checkNotNullParameter(hTTPClient, "<set-?>");
        httpClient = hTTPClient;
    }

    public final boolean getSendWriteKeyOnError() {
        return sendWriteKeyOnError;
    }

    public final void setSendWriteKeyOnError(boolean z) {
        sendWriteKeyOnError = z;
    }

    public final boolean getSendErrorLogData() {
        return sendErrorLogData;
    }

    public final void setSendErrorLogData(boolean z) {
        sendErrorLogData = z;
    }

    @Nullable
    public final Function1<Throwable, Unit> getErrorHandler() {
        return errorHandler;
    }

    public final void setErrorHandler(@Nullable Function1<? super Throwable, Unit> function1) {
        errorHandler = function1;
    }

    public final int getMaxQueueSize() {
        return maxQueueSize;
    }

    public final void setMaxQueueSize(int i) {
        maxQueueSize = i;
    }

    public final int getErrorLogSizeMax() {
        return errorLogSizeMax;
    }

    public final void setErrorLogSizeMax(int i) {
        errorLogSizeMax = i;
    }

    public final int getMaxQueueBytes() {
        return maxQueueBytes;
    }

    public final void setMaxQueueBytes(int i) {
        maxQueueBytes = Math.min(i, 28000);
    }

    public final void start() {
        if (!enable || started || sampleRate == 0.0d) {
            return;
        }
        started = true;
        if (Math.random() > sampleRate) {
            resetQueue();
        }
        telemetryJob = BuildersKt.launch$default(telemetryScope, telemetryDispatcher, (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Telemetry$start$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x005a
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.util.concurrent.CancellationException -> L5a
                goto L23
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1b:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                r1 = r6
            L23:
                boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r6 == 0) goto L60
                com.segment.analytics.kotlin.core.Telemetry r6 = com.segment.analytics.kotlin.core.Telemetry.INSTANCE
                boolean r3 = r6.getEnable()
                if (r3 != 0) goto L38
                r5 = 0
                com.segment.analytics.kotlin.core.Telemetry.access$setStarted$p(r5)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L38:
                r6.flush()     // Catch: java.lang.Throwable -> L3c
                goto L48
            L3c:
                r6 = move-exception
                com.segment.analytics.kotlin.core.Telemetry r3 = com.segment.analytics.kotlin.core.Telemetry.INSTANCE
                kotlin.jvm.functions.Function1 r3 = r3.getErrorHandler()
                if (r3 == 0) goto L48
                r3.invoke(r6)
            L48:
                com.segment.analytics.kotlin.core.Telemetry r6 = com.segment.analytics.kotlin.core.Telemetry.INSTANCE     // Catch: java.util.concurrent.CancellationException -> L5a
                int r6 = r6.getFlushTimer()     // Catch: java.util.concurrent.CancellationException -> L5a
                long r3 = (long) r6     // Catch: java.util.concurrent.CancellationException -> L5a
                r5.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L5a
                r5.label = r2     // Catch: java.util.concurrent.CancellationException -> L5a
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)     // Catch: java.util.concurrent.CancellationException -> L5a
                if (r6 != r0) goto L23
                return r0
            L5a:
                com.segment.analytics.kotlin.core.Telemetry r6 = com.segment.analytics.kotlin.core.Telemetry.INSTANCE
                r6.flush()
                goto L23
            L60:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.segment.analytics.kotlin.core.Telemetry.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void reset() {
        Job job = telemetryJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        resetQueue();
        seenErrors.clear();
        started = false;
        rateLimitEndTime = 0L;
    }

    public final void increment(@NotNull String metric, @NotNull Function1<? super Map<String, String>, Unit> buildTags) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(buildTags, "buildTags");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        buildTags.invoke(linkedHashMap);
        if (!enable || sampleRate == 0.0d || !StringsKt.startsWith$default(metric, "analytics_mobile", false, 2, (Object) null) || linkedHashMap.isEmpty() || Math.random() > sampleRate || queue.size() >= maxQueueSize) {
            return;
        }
        addRemoteMetric$default(this, metric, linkedHashMap, 0, null, 12, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v15, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    public final void error(@NotNull String metric, @NotNull String log, @NotNull Function1<? super Map<String, String>, Unit> buildTags) {
        ?? linkedHashMap;
        String str;
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(buildTags, "buildTags");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        buildTags.invoke(linkedHashMap2);
        if (!enable || sampleRate == 0.0d || !StringsKt.startsWith$default(metric, "analytics_mobile", false, 2, (Object) null) || linkedHashMap2.isEmpty() || queue.size() >= maxQueueSize || Math.random() > sampleRate) {
            return;
        }
        if (sendWriteKeyOnError) {
            linkedHashMap = MapsKt.toMap(linkedHashMap2);
        } else {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!Intrinsics.areEqual(lowerCase, "writekey")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        ?? r7 = linkedHashMap;
        if (sendErrorLogData) {
            int length = log.length();
            int i = errorLogSizeMax;
            if (length > i) {
                log = log.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(log, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            str = log;
        } else {
            str = null;
        }
        addRemoteMetric$default(this, metric, r7, 0, str, 4, null);
        if (flushFirstError) {
            flushFirstError = false;
            flush();
        }
    }

    public final synchronized void flush() {
        try {
            if (enable && !queue.isEmpty()) {
                if (rateLimitEndTime > ((int) (java.lang.System.currentTimeMillis() / ((long) 1000)))) {
                    return;
                }
                rateLimitEndTime = 0L;
                try {
                    send();
                    queueBytes = 0;
                } catch (Throwable th) {
                    Function1 function1 = errorHandler;
                    if (function1 != null) {
                        function1.invoke(th);
                    }
                    sampleRate = 0.0d;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final void send() {
        String str;
        if (sampleRate == 0.0d) {
            return;
        }
        int size = queue.size();
        queueBytes = 0;
        queueSizeExceeded = false;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i = size - 1;
            if (size <= 0) {
                break;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = queue;
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
            RemoteMetric remoteMetric = (RemoteMetric) concurrentLinkedQueue.poll();
            if (remoteMetric != null) {
                remoteMetric.setValue(MathKt.roundToInt(((double) remoteMetric.getValue()) / sampleRate));
                arrayList.add(remoteMetric);
            }
            size = i;
        }
        Long longOrNull = null;
        try {
            Json.Default r1 = Json.Default;
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("series", arrayList));
            r1.getSerializersModule();
            String strEncodeToString = r1.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, new ArrayListSerializer(RemoteMetric$$serializer.INSTANCE)), mapMapOf);
            Connection connectionUpload = httpClient.upload(host);
            OutputStream outputStream = connectionUpload.getOutputStream();
            if (outputStream != null) {
                try {
                    byte[] bytes = strEncodeToString.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    outputStream.write(bytes);
                    outputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStream, th);
                        throw th2;
                    }
                }
            }
            InputStream inputStream = connectionUpload.getInputStream();
            if (inputStream != null) {
                inputStream.close();
            }
            OutputStream outputStream2 = connectionUpload.getOutputStream();
            if (outputStream2 != null) {
                outputStream2.close();
            }
            connectionUpload.close();
        } catch (HTTPException e) {
            Function1 function1 = errorHandler;
            if (function1 != null) {
                function1.invoke(e);
            }
            if (e.getResponseCode() == 429) {
                List<String> list = e.getResponseHeaders().get(HttpHeaders.RETRY_AFTER);
                if (list != null && (str = (String) CollectionsKt.firstOrNull((List) list)) != null) {
                    longOrNull = StringsKt.toLongOrNull(str);
                }
                if (longOrNull != null) {
                    rateLimitEndTime = longOrNull.longValue() + (java.lang.System.currentTimeMillis() / ((long) 1000));
                }
            }
        } catch (Exception e2) {
            Function1 function2 = errorHandler;
            if (function2 != null) {
                function2.invoke(e2);
            }
        }
    }

    private final Map getAdditionalTags() {
        return (Map) additionalTags.getValue();
    }

    static /* synthetic */ void addRemoteMetric$default(Telemetry telemetry, String str, Map map, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        telemetry.addRemoteMetric(str, map, i, str2);
    }

    private final void addRemoteMetric(String metric, Map tags, int value, String log) {
        Object next;
        Map mapPlus = MapsKt.plus(tags, getAdditionalTags());
        Iterator it = queue.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            RemoteMetric remoteMetric = (RemoteMetric) next;
            if (Intrinsics.areEqual(remoteMetric.getMetric(), metric) && Intrinsics.areEqual(remoteMetric.getTags(), mapPlus)) {
                break;
            }
        }
        RemoteMetric remoteMetric2 = (RemoteMetric) next;
        if (remoteMetric2 != null) {
            remoteMetric2.setValue(remoteMetric2.getValue() + value);
            return;
        }
        RemoteMetric remoteMetric3 = new RemoteMetric("Counter", metric, value, mapPlus, log != null ? MapsKt.mapOf(TuplesKt.to("timestamp", SegmentInstant.INSTANCE.now()), TuplesKt.to("trace", log)) : null);
        byte[] bytes = remoteMetric3.toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        if (queueBytes + length <= maxQueueBytes) {
            queue.add(remoteMetric3);
            queueBytes += length;
        } else {
            queueSizeExceeded = true;
        }
    }

    @Nullable
    public final Object subscribe$core(@NotNull Store store, @NotNull Continuation<? super Unit> continuation) {
        Object objSubscribe = store.subscribe(this, Reflection.getOrCreateKotlinClass(System.class), true, telemetryDispatcher, new Telemetry$subscribe$2(this), continuation);
        return objSubscribe == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSubscribe : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object systemUpdate(System system, Continuation continuation) {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        Settings settings = system.getSettings();
        if (settings != null && (jsonElement = (JsonElement) settings.getMetrics().get("sampleRate")) != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null) {
            sampleRate = JsonElementKt.getDouble(jsonPrimitive);
            INSTANCE.start();
        }
        return Unit.INSTANCE;
    }

    private final void resetQueue() {
        queue.clear();
        queueBytes = 0;
        queueSizeExceeded = false;
    }
}
