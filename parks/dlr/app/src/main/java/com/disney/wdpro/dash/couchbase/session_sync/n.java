package com.disney.wdpro.dash.couchbase.session_sync;

import android.content.Context;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.util.PhotoPassUtilsKt;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.SequencesKt;
import p000kotlin.text.Charsets;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u008f\u00012\u00020\u0001:\f\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001^ZB9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB1\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J+\u0010/\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020.0-\u0018\u00010,2\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u0019H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u001d2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u0019H\u0002¢\u0006\u0004\b>\u0010!J\u001f\u0010A\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u0013H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u0002022\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u001dH\u0002¢\u0006\u0004\bG\u0010&J\u000f\u0010H\u001a\u000202H\u0002¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00190,2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bJ\u0010KJ\u001b\u0010M\u001a\u0004\u0018\u00010\u00192\b\u0010L\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0019H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0019H\u0016¢\u0006\u0004\bQ\u0010PJ\r\u0010R\u001a\u00020\u001d¢\u0006\u0004\bR\u0010&J\u0017\u0010S\u001a\u0002022\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00192\u0006\u0010:\u001a\u000209H\u0000¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u001d¢\u0006\u0004\bW\u0010&J\r\u0010X\u001a\u00020\u001d¢\u0006\u0004\bX\u0010&J!\u0010Z\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u00192\b\u0010Y\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u001d¢\u0006\u0004\b\\\u0010&J%\u0010_\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010.0-2\u0006\u0010^\u001a\u00020]H\u0000¢\u0006\u0004\b_\u0010`J5\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010.0-2\u0006\u0010a\u001a\u00020\u00192\u0006\u0010b\u001a\u00020\u00192\u0006\u0010d\u001a\u00020cH\u0000¢\u0006\u0004\be\u0010fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010gR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010hR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010iR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010jR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u0002090q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010vR\u0014\u0010y\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010{\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010zR \u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020}0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR \u0010\u0081\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0085\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001R\u0016\u0010\u0088\u0001\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010zR\u0016\u0010\u0089\u0001\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010gR\u0017\u0010\u008a\u0001\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n;", "Lcom/disney/wdpro/dash/couchbase/session_sync/f;", "Landroid/content/Context;", "appContext", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/dash/userEvent/h;", "userEventManager", "Lcom/disney/wdpro/dash/userEvent/l;", "userEventTimestampFormatter", "Lkotlinx/coroutines/l0;", "dispatcher", "", "channelCapacity", "<init>", "(Landroid/content/Context;Ljavax/inject/Provider;Lcom/disney/wdpro/dash/userEvent/l;Lkotlinx/coroutines/l0;I)V", "(Landroid/content/Context;Ljavax/inject/Provider;Lcom/disney/wdpro/dash/userEvent/l;Lkotlinx/coroutines/l0;)V", "Ljava/io/File;", "w", "()Ljava/io/File;", "", "drainPhaseStartNanos", "drainCapMs", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$f;", "u", "(JJ)Lcom/disney/wdpro/dash/couchbase/session_sync/n$f;", "", "logContext", "handoffBudgetMs", "pushWaitCapMs", "", "K", "(Ljava/lang/String;JJJ)V", "v", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$d;", "I", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/couchbase/session_sync/n$d;", "H", "()V", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$g;", "args", "M", "(Lcom/disney/wdpro/dash/couchbase/session_sync/n$g;)V", "text", "", "", "", "F", "(Ljava/lang/String;)Ljava/util/List;", "docId", "", "n", "(Ljava/lang/String;J)Z", "dir", "label", "r", "(Ljava/io/File;Ljava/lang/String;)V", "Lcom/disney/wdpro/dash/couchbase/session_sync/a;", "event", "G", "(Lcom/disney/wdpro/dash/couchbase/session_sync/a;)V", "line", "l", "sumNanos", "count", "m", "(JJ)Ljava/lang/String;", "", "payload", "L", "([B)Z", "t", "o", "()Z", "J", "(Lcom/disney/wdpro/dash/couchbase/session_sync/a;)Ljava/util/List;", "raw", "x", "(Ljava/lang/String;)Ljava/lang/String;", "q", "()Ljava/lang/String;", "b", "D", "a", "(Lcom/disney/wdpro/dash/couchbase/session_sync/a;)Z", "y", "(Lcom/disney/wdpro/dash/couchbase/session_sync/a;)Ljava/lang/String;", "C", "A", "errorCode", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "E", "Lcom/disney/wdpro/dash/couchbase/session_sync/g;", "e", "p", "(Lcom/disney/wdpro/dash/couchbase/session_sync/g;)Ljava/util/Map;", "dbName", "timestampIso8601", "Lcom/disney/wdpro/dash/couchbase/session_sync/c;", "item", "s", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/session_sync/c;)Ljava/util/Map;", "Landroid/content/Context;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/dash/userEvent/l;", "Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "Lym0/g;", "channel", "Lym0/g;", "Ljava/util/concurrent/atomic/AtomicInteger;", "inFlightCaptureEvents", "Ljava/util/concurrent/atomic/AtomicInteger;", "maxInFlightCaptureEvents", "Ljava/util/concurrent/atomic/AtomicLong;", "appendWriteTimeSumNanos", "Ljava/util/concurrent/atomic/AtomicLong;", "appendWriteCount", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$e;", "documentPushWaiters", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicReference;", "sessionSegmentStartIso8601", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sessionSyncCaptureSuspended", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sessionSyncAppendArmed", "sessionSyncAuthenticated", "lastCaptureActivityNanos", "filesContext", "currentSyncFileLock", "Ljava/lang/Object;", "Ljava/io/BufferedOutputStream;", "currentSyncOut", "Ljava/io/BufferedOutputStream;", "Companion", "f", "d", "h", "i", "g", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncManager.kt\ncom/disney/wdpro/dash/couchbase/session_sync/SyncManager\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,961:1\n47#2,4:962\n1788#3,4:966\n1068#3:970\n1563#3:971\n1634#3,3:972\n1#4:975\n*S KotlinDebug\n*F\n+ 1 SyncManager.kt\ncom/disney/wdpro/dash/couchbase/session_sync/SyncManager\n*L\n72#1:962,4\n238#1:966,4\n240#1:970\n904#1:971\n904#1:972,3\n*E\n"})
public final class n implements f {
    private static final int CURRENT_SYNC_BUFFER_BYTES = 8192;
    private static final int DEFAULT_CHANNEL_CAPACITY = 256;
    private static final long DRAIN_POLL_MS = 25;

    @NotNull
    private final Context appContext;

    @NotNull
    private final AtomicLong appendWriteCount;

    @NotNull
    private final AtomicLong appendWriteTimeSumNanos;

    @NotNull
    private final ym0.g<com.disney.wdpro.dash.couchbase.session_sync.a> channel;

    @NotNull
    private final Object currentSyncFileLock;

    @Nullable
    private BufferedOutputStream currentSyncOut;

    @NotNull
    private final l0 dispatcher;

    @NotNull
    private final ConcurrentHashMap<String, e> documentPushWaiters;

    @NotNull
    private final Context filesContext;

    @NotNull
    private final AtomicInteger inFlightCaptureEvents;

    @NotNull
    private final AtomicLong lastCaptureActivityNanos;

    @NotNull
    private final AtomicInteger maxInFlightCaptureEvents;

    @NotNull
    private final ObjectMapper objectMapper;

    @NotNull
    private final p0 scope;

    @NotNull
    private final AtomicReference<String> sessionSegmentStartIso8601;

    @NotNull
    private final AtomicBoolean sessionSyncAppendArmed;

    @NotNull
    private final AtomicBoolean sessionSyncAuthenticated;

    @NotNull
    private final AtomicBoolean sessionSyncCaptureSuspended;

    @NotNull
    private final Provider<com.disney.wdpro.dash.userEvent.h> userEventManager;

    @NotNull
    private final com.disney.wdpro.dash.userEvent.l userEventTimestampFormatter;

    @NotNull
    private static final b SESSION_LINE_TYPE_REF = new b();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.session_sync.SyncManager$1", f = "SyncManager.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.n$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class C0030a<T> implements zm0.j {
            final /* synthetic */ n this$0;

            C0030a(n nVar) {
                this.this$0 = nVar;
            }

            @Override // zm0.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.disney.wdpro.dash.couchbase.session_sync.a aVar, Continuation<? super Unit> continuation) {
                try {
                    this.this$0.G(aVar);
                } catch (Exception unused) {
                } finally {
                    this.this$0.inFlightCaptureEvents.decrementAndGet();
                }
                return Unit.INSTANCE;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.i iVarR = zm0.k.r(n.this.channel);
                C0030a c0030a = new C0030a(n.this);
                this.label = 1;
                if (iVarR.collect(c0030a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/disney/wdpro/dash/couchbase/session_sync/n$b", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "", "", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends TypeReference<Map<String, ? extends Object>> {
        b() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$d;", "", "<init>", "()V", "b", "a", "c", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$d$a;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$d$b;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$d$c;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class d {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$d$a;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class a extends d {

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 2080792977;
            }

            @NotNull
            public String toString() {
                return "Aborted";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$d$b;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class b extends d {

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -682079345;
            }

            @NotNull
            public String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.n$d$c, reason: from toString */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$d$c;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$d;", "", "rawText", "", "segmentSumNanos", "segmentWriteCount", "<init>", "(Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "J", "b", "()J", "c", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Ok extends d {

            @NotNull
            private final String rawText;
            private final long segmentSumNanos;
            private final long segmentWriteCount;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ok(@NotNull String str, long j, long j2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "rawText");
                this.rawText = str;
                this.segmentSumNanos = j;
                this.segmentWriteCount = j2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getRawText() {
                return this.rawText;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final long getSegmentSumNanos() {
                return this.segmentSumNanos;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final long getSegmentWriteCount() {
                return this.segmentWriteCount;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ok)) {
                    return false;
                }
                Ok ok = (Ok) other;
                return Intrinsics.areEqual(this.rawText, ok.rawText) && this.segmentSumNanos == ok.segmentSumNanos && this.segmentWriteCount == ok.segmentWriteCount;
            }

            public int hashCode() {
                return (((this.rawText.hashCode() * 31) + Long.hashCode(this.segmentSumNanos)) * 31) + Long.hashCode(this.segmentWriteCount);
            }

            @NotNull
            public String toString() {
                return "Ok(rawText=" + this.rawText + ", segmentSumNanos=" + this.segmentSumNanos + ", segmentWriteCount=" + this.segmentWriteCount + ")";
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$e;", "", "<init>", "()V", "", TrackActions.SUCCESS, "Lkotlin/Function0;", "", "onReplicationError", "c", "(ZLkotlin/jvm/functions/Function0;)V", "Ljava/util/concurrent/CountDownLatch;", "latch", "Ljava/util/concurrent/CountDownLatch;", "a", "()Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "outcomePosted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Z", "b", "()Z", "setSuccess", "(Z)V", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class e {

        @NotNull
        private final CountDownLatch latch = new CountDownLatch(1);

        @NotNull
        private final AtomicBoolean outcomePosted = new AtomicBoolean(false);
        private volatile boolean success;

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final CountDownLatch getLatch() {
            return this.latch;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public final void c(boolean success, @NotNull Function0<Unit> onReplicationError) {
            Intrinsics.checkNotNullParameter(onReplicationError, "onReplicationError");
            if (this.outcomePosted.compareAndSet(false, true)) {
                this.success = success;
                if (!success) {
                    onReplicationError.invoke();
                }
                this.latch.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.n$f, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$f;", "", "", "isDrained", "", "reason", "", "elapsedDrainMs", "timeSinceLastActivityMs", "pipelineEmpty", "<init>", "(ZLjava/lang/String;JJZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "Ljava/lang/String;", "c", "J", "a", "()J", "d", "b", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class DrainExit {
        private final long elapsedDrainMs;
        private final boolean isDrained;
        private final boolean pipelineEmpty;

        @NotNull
        private final String reason;
        private final long timeSinceLastActivityMs;

        public DrainExit(boolean z, @NotNull String str, long j, long j2, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "reason");
            this.isDrained = z;
            this.reason = str;
            this.elapsedDrainMs = j;
            this.timeSinceLastActivityMs = j2;
            this.pipelineEmpty = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getElapsedDrainMs() {
            return this.elapsedDrainMs;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getPipelineEmpty() {
            return this.pipelineEmpty;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getTimeSinceLastActivityMs() {
            return this.timeSinceLastActivityMs;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsDrained() {
            return this.isDrained;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrainExit)) {
                return false;
            }
            DrainExit drainExit = (DrainExit) other;
            return this.isDrained == drainExit.isDrained && Intrinsics.areEqual(this.reason, drainExit.reason) && this.elapsedDrainMs == drainExit.elapsedDrainMs && this.timeSinceLastActivityMs == drainExit.timeSinceLastActivityMs && this.pipelineEmpty == drainExit.pipelineEmpty;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.isDrained) * 31) + this.reason.hashCode()) * 31) + Long.hashCode(this.elapsedDrainMs)) * 31) + Long.hashCode(this.timeSinceLastActivityMs)) * 31) + Boolean.hashCode(this.pipelineEmpty);
        }

        @NotNull
        public String toString() {
            return "DrainExit(isDrained=" + this.isDrained + ", reason=" + this.reason + ", elapsedDrainMs=" + this.elapsedDrainMs + ", timeSinceLastActivityMs=" + this.timeSinceLastActivityMs + ", pipelineEmpty=" + this.pipelineEmpty + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.n$g, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$g;", "", "", "logContext", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$i;", "segment", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$h;", "push", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/session_sync/n$i;Lcom/disney/wdpro/dash/couchbase/session_sync/n$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$i;", "c", "()Lcom/disney/wdpro/dash/couchbase/session_sync/n$i;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n$h;", "b", "()Lcom/disney/wdpro/dash/couchbase/session_sync/n$h;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class WriteSyncDocumentArgs {

        @NotNull
        private final String logContext;

        @NotNull
        private final WriteSyncPushOptions push;

        @NotNull
        private final WriteSyncSegmentPayload segment;

        public WriteSyncDocumentArgs(@NotNull String str, @NotNull WriteSyncSegmentPayload writeSyncSegmentPayload, @NotNull WriteSyncPushOptions writeSyncPushOptions) {
            Intrinsics.checkNotNullParameter(str, "logContext");
            Intrinsics.checkNotNullParameter(writeSyncSegmentPayload, "segment");
            Intrinsics.checkNotNullParameter(writeSyncPushOptions, "push");
            this.logContext = str;
            this.segment = writeSyncSegmentPayload;
            this.push = writeSyncPushOptions;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLogContext() {
            return this.logContext;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final WriteSyncPushOptions getPush() {
            return this.push;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final WriteSyncSegmentPayload getSegment() {
            return this.segment;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WriteSyncDocumentArgs)) {
                return false;
            }
            WriteSyncDocumentArgs writeSyncDocumentArgs = (WriteSyncDocumentArgs) other;
            return Intrinsics.areEqual(this.logContext, writeSyncDocumentArgs.logContext) && Intrinsics.areEqual(this.segment, writeSyncDocumentArgs.segment) && Intrinsics.areEqual(this.push, writeSyncDocumentArgs.push);
        }

        public int hashCode() {
            return (((this.logContext.hashCode() * 31) + this.segment.hashCode()) * 31) + this.push.hashCode();
        }

        @NotNull
        public String toString() {
            return "WriteSyncDocumentArgs(logContext=" + this.logContext + ", segment=" + this.segment + ", push=" + this.push + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.n$h, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$h;", "", "", "pushWaitCapMs", "", "waitForPushAck", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "a", "()J", "Z", "b", "()Z", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class WriteSyncPushOptions {
        private final long pushWaitCapMs;
        private final boolean waitForPushAck;

        public WriteSyncPushOptions(long j, boolean z) {
            this.pushWaitCapMs = j;
            this.waitForPushAck = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getPushWaitCapMs() {
            return this.pushWaitCapMs;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getWaitForPushAck() {
            return this.waitForPushAck;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WriteSyncPushOptions)) {
                return false;
            }
            WriteSyncPushOptions writeSyncPushOptions = (WriteSyncPushOptions) other;
            return this.pushWaitCapMs == writeSyncPushOptions.pushWaitCapMs && this.waitForPushAck == writeSyncPushOptions.waitForPushAck;
        }

        public int hashCode() {
            return (Long.hashCode(this.pushWaitCapMs) * 31) + Boolean.hashCode(this.waitForPushAck);
        }

        @NotNull
        public String toString() {
            return "WriteSyncPushOptions(pushWaitCapMs=" + this.pushWaitCapMs + ", waitForPushAck=" + this.waitForPushAck + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.n$i, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0082\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0014R)\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/n$i;", "", "", "fileRowCount", "", "", "", "rowsForUpload", "sessionStart", "segmentEnd", "", "segmentSumNanos", "segmentWriteCount", "", "abnormalTermination", "<init>", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;JJZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "Ljava/lang/String;", "g", "d", "J", "e", "()J", "f", "Z", "a", "()Z", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class WriteSyncSegmentPayload {
        private final boolean abnormalTermination;
        private final int fileRowCount;

        @NotNull
        private final List<Map<String, Object>> rowsForUpload;

        @NotNull
        private final String segmentEnd;
        private final long segmentSumNanos;
        private final long segmentWriteCount;

        @Nullable
        private final String sessionStart;

        /* JADX WARN: Multi-variable type inference failed */
        public WriteSyncSegmentPayload(int i, @NotNull List<? extends Map<String, ? extends Object>> list, @Nullable String str, @NotNull String str2, long j, long j2, boolean z) {
            Intrinsics.checkNotNullParameter(list, "rowsForUpload");
            Intrinsics.checkNotNullParameter(str2, "segmentEnd");
            this.fileRowCount = i;
            this.rowsForUpload = list;
            this.sessionStart = str;
            this.segmentEnd = str2;
            this.segmentSumNanos = j;
            this.segmentWriteCount = j2;
            this.abnormalTermination = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAbnormalTermination() {
            return this.abnormalTermination;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFileRowCount() {
            return this.fileRowCount;
        }

        @NotNull
        public final List<Map<String, Object>> c() {
            return this.rowsForUpload;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSegmentEnd() {
            return this.segmentEnd;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getSegmentSumNanos() {
            return this.segmentSumNanos;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WriteSyncSegmentPayload)) {
                return false;
            }
            WriteSyncSegmentPayload writeSyncSegmentPayload = (WriteSyncSegmentPayload) other;
            return this.fileRowCount == writeSyncSegmentPayload.fileRowCount && Intrinsics.areEqual(this.rowsForUpload, writeSyncSegmentPayload.rowsForUpload) && Intrinsics.areEqual(this.sessionStart, writeSyncSegmentPayload.sessionStart) && Intrinsics.areEqual(this.segmentEnd, writeSyncSegmentPayload.segmentEnd) && this.segmentSumNanos == writeSyncSegmentPayload.segmentSumNanos && this.segmentWriteCount == writeSyncSegmentPayload.segmentWriteCount && this.abnormalTermination == writeSyncSegmentPayload.abnormalTermination;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getSegmentWriteCount() {
            return this.segmentWriteCount;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getSessionStart() {
            return this.sessionStart;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.fileRowCount) * 31) + this.rowsForUpload.hashCode()) * 31;
            String str = this.sessionStart;
            return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.segmentEnd.hashCode()) * 31) + Long.hashCode(this.segmentSumNanos)) * 31) + Long.hashCode(this.segmentWriteCount)) * 31) + Boolean.hashCode(this.abnormalTermination);
        }

        @NotNull
        public String toString() {
            return "WriteSyncSegmentPayload(fileRowCount=" + this.fileRowCount + ", rowsForUpload=" + this.rowsForUpload + ", sessionStart=" + this.sessionStart + ", segmentEnd=" + this.segmentEnd + ", segmentSumNanos=" + this.segmentSumNanos + ", segmentWriteCount=" + this.segmentWriteCount + ", abnormalTermination=" + this.abnormalTermination + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SyncManager.kt\ncom/disney/wdpro/dash/couchbase/session_sync/SyncManager\n*L\n1#1,328:1\n240#2:329\n*E\n"})
    public static final class j<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(((ReplicatedDocumentItem) t2).getErrorMessage() != null), Boolean.valueOf(((ReplicatedDocumentItem) t).getErrorMessage() != null));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.session_sync.SyncManager$onBackground$1", f = "SyncManager.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.session_sync.SyncManager$onBackground$1$1", f = "SyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
            int label;
            final /* synthetic */ n this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n nVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = nVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    this.this$0.v("background");
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    return Boxing.boxInt(gn.e.c(1, e, "SessionSync: onBackground failed", new Object[0]));
                }
            }

            public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0Var = n.this.dispatcher;
            a aVar = new a(n.this, null);
            this.label = 1;
            Object objG = kotlinx.coroutines.i.g(l0Var, aVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.session_sync.SyncManager$onForeground$1", f = "SyncManager.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.session_sync.SyncManager$onForeground$1$1", f = "SyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
            int label;
            final /* synthetic */ n this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n nVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = nVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    this.this$0.H();
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    return Boxing.boxInt(gn.e.c(1, e, "SessionSync: recoverAbnormalCurrentSyncIfNeeded failed", new Object[0]));
                }
            }

            public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new l(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0Var = n.this.dispatcher;
            a aVar = new a(n.this, null);
            this.label = 1;
            Object objG = kotlinx.coroutines.i.g(l0Var, aVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.session_sync.SyncManager$onLogout$1", f = "SyncManager.kt", i = {}, l = {758}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.couchbase.session_sync.SyncManager$onLogout$1$1", f = "SyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
            int label;
            final /* synthetic */ n this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n nVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = nVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    this.this$0.v("logout");
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    return Boxing.boxInt(gn.e.c(1, e, "SessionSync: onLogout failed", new Object[0]));
                }
            }

            public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0Var = n.this.dispatcher;
            a aVar = new a(n.this, null);
            this.label = 1;
            Object objG = kotlinx.coroutines.i.g(l0Var, aVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.n$n, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/dash/couchbase/session_sync/n$n", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 SyncManager.kt\ncom/disney/wdpro/dash/couchbase/session_sync/SyncManager\n*L\n1#1,49:1\n73#2,2:50\n*E\n"})
    public static final class C0031n extends AbstractCoroutineContextElement implements m0 {
        public C0031n(m0.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.m0
        public void handleException(CoroutineContext context, Throwable exception) {
        }
    }

    public n(@NotNull Context context, @NotNull Provider<com.disney.wdpro.dash.userEvent.h> provider, @NotNull com.disney.wdpro.dash.userEvent.l lVar, @Named(com.disney.wdpro.commons.di.c.IO_DISPATCHER) @NotNull l0 l0Var, int i) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(provider, "userEventManager");
        Intrinsics.checkNotNullParameter(lVar, "userEventTimestampFormatter");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.appContext = context;
        this.userEventManager = provider;
        this.userEventTimestampFormatter = lVar;
        this.dispatcher = l0Var;
        p0 p0VarA = q0.a(b3.b(null, 1, null).plus(l0Var).plus(new C0031n(m0.INSTANCE)));
        this.scope = p0VarA;
        this.objectMapper = new ObjectMapper();
        this.channel = ym0.j.b(i, null, null, 6, null);
        this.inFlightCaptureEvents = new AtomicInteger(0);
        this.maxInFlightCaptureEvents = new AtomicInteger(0);
        this.appendWriteTimeSumNanos = new AtomicLong(0L);
        this.appendWriteCount = new AtomicLong(0L);
        this.documentPushWaiters = new ConcurrentHashMap<>();
        this.sessionSegmentStartIso8601 = new AtomicReference<>(null);
        this.sessionSyncCaptureSuspended = new AtomicBoolean(false);
        this.sessionSyncAppendArmed = new AtomicBoolean(false);
        this.sessionSyncAuthenticated = new AtomicBoolean(false);
        this.lastCaptureActivityNanos = new AtomicLong(System.nanoTime());
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.filesContext = applicationContext;
        this.currentSyncFileLock = new Object();
        kotlinx.coroutines.k.d(p0VarA, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(String str, String str2) {
        if (str != null) {
            new RuntimeException("SESSION_SYNC document push replication error");
        }
        return Unit.INSTANCE;
    }

    private final List<Map<String, Object>> F(String text) {
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Iterator<String> it = StringsKt.lineSequence(text).iterator();
            while (it.hasNext()) {
                String string = StringsKt.trim((CharSequence) it.next()).toString();
                if (string.length() != 0) {
                    Object value = this.objectMapper.readValue(string, SESSION_LINE_TYPE_REF);
                    Intrinsics.checkNotNullExpressionValue(value, "readValue(...)");
                    listCreateListBuilder.add(value);
                }
            }
            return CollectionsKt.build(listCreateListBuilder);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void G(com.disney.wdpro.dash.couchbase.session_sync.a event) throws NoWhenBranchMatchedException {
        if (this.sessionSyncCaptureSuspended.get()) {
            event.getDbName();
            Reflection.getOrCreateKotlinClass(event.getClass()).getSimpleName();
            return;
        }
        if (!this.sessionSyncAppendArmed.get()) {
            event.getDbName();
            Reflection.getOrCreateKotlinClass(event.getClass()).getSimpleName();
            return;
        }
        List<String> listJ = J(event);
        if (listJ.isEmpty()) {
            this.lastCaptureActivityNanos.set(System.nanoTime());
            return;
        }
        Iterator<String> it = listJ.iterator();
        while (it.hasNext()) {
            l(it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H() {
        synchronized (this.currentSyncFileLock) {
            try {
                d dVarI = I("foreground_abnormal");
                if (!Intrinsics.areEqual(dVarI, d.b.INSTANCE) && !Intrinsics.areEqual(dVarI, d.a.INSTANCE)) {
                    if (!(dVarI instanceof d.Ok)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List<Map<String, Object>> listF = F(((d.Ok) dVarI).getRawText());
                    if (listF == null) {
                        new IllegalStateException("session_sync_abnormal_parse_failed");
                    } else {
                        String strB = b();
                        ArrayList arrayList = new ArrayList(listF.size());
                        arrayList.addAll(listF);
                        M(new WriteSyncDocumentArgs("foreground_abnormal", new WriteSyncSegmentPayload(listF.size(), arrayList, null, strB, ((d.Ok) dVarI).getSegmentSumNanos(), ((d.Ok) dVarI).getSegmentWriteCount(), true), new WriteSyncPushOptions(0L, false)));
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final d I(String logContext) {
        if (!o()) {
            return d.a.INSTANCE;
        }
        File fileW = w();
        if (!fileW.isDirectory()) {
            return d.a.INSTANCE;
        }
        File file = new File(fileW, "current_sync.txt");
        if (!file.isFile() || file.length() == 0) {
            return d.b.INSTANCE;
        }
        try {
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            return !file.delete() ? d.a.INSTANCE : new d.Ok(FilesKt.readText(file, charset), this.appendWriteTimeSumNanos.getAndSet(0L), this.appendWriteCount.getAndSet(0L));
        } catch (IOException unused) {
            return d.a.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<String> J(com.disney.wdpro.dash.couchbase.session_sync.a event) throws NoWhenBranchMatchedException {
        if (event instanceof ReplicatorCaptureEvent) {
            return CollectionsKt.listOf(this.objectMapper.writeValueAsString(p((ReplicatorCaptureEvent) event)));
        }
        if (!(event instanceof DocumentReplicationCaptureEvent)) {
            throw new NoWhenBranchMatchedException();
        }
        DocumentReplicationCaptureEvent documentReplicationCaptureEvent = (DocumentReplicationCaptureEvent) event;
        if (documentReplicationCaptureEvent.b().isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<ReplicatedDocumentItem> listB = documentReplicationCaptureEvent.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(this.objectMapper.writeValueAsString(s(documentReplicationCaptureEvent.getDbName(), documentReplicationCaptureEvent.getTimestampIso8601(), (ReplicatedDocumentItem) it.next())));
        }
        return arrayList;
    }

    private final void K(String logContext, long handoffBudgetMs, long drainCapMs, long pushWaitCapMs) throws InterruptedException {
        long jNanoTime = System.nanoTime();
        while (true) {
            DrainExit drainExitU = u(jNanoTime, drainCapMs);
            if (drainExitU.getIsDrained()) {
                drainExitU.getReason();
                drainExitU.getElapsedDrainMs();
                drainExitU.getTimeSinceLastActivityMs();
                drainExitU.getPipelineEmpty();
                return;
            }
            Thread.sleep(RangesKt.coerceAtLeast(Math.min(DRAIN_POLL_MS, drainCapMs - drainExitU.getElapsedDrainMs()), 1L));
        }
    }

    private final boolean L(byte[] payload) {
        try {
            t();
            BufferedOutputStream bufferedOutputStream = this.currentSyncOut;
            if (bufferedOutputStream == null) {
                return false;
            }
            bufferedOutputStream.write(payload);
            bufferedOutputStream.flush();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void M(WriteSyncDocumentArgs args) throws NoWhenBranchMatchedException {
        WriteSyncSegmentPayload segment = args.getSegment();
        segment.getAbnormalTermination();
        segment.getFileRowCount();
        segment.getSessionStart();
        segment.getSegmentEnd();
        com.disney.wdpro.dash.userEvent.f fVarB = ((com.disney.wdpro.dash.userEvent.h) this.userEventManager.get()).b(segment.c(), "SessionSync: ", segment.getSessionStart(), segment.getSegmentEnd(), segment.getAbnormalTermination());
        if (!(fVarB instanceof com.disney.wdpro.dash.userEvent.f.Written)) {
            if (Intrinsics.areEqual(fVarB, com.disney.wdpro.dash.userEvent.f.b.INSTANCE)) {
                args.getLogContext();
                return;
            } else {
                if (!Intrinsics.areEqual(fVarB, com.disney.wdpro.dash.userEvent.f.a.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                args.getLogContext();
                return;
            }
        }
        boolean zN = args.getPush().getWaitForPushAck() ? n(((com.disney.wdpro.dash.userEvent.f.Written) fVarB).getDocId(), args.getPush().getPushWaitCapMs()) : true;
        if (args.getPush().getWaitForPushAck()) {
            String docId = ((com.disney.wdpro.dash.userEvent.f.Written) fVarB).getDocId();
            StringBuilder sb = new StringBuilder();
            sb.append("SESSION_SYNC after persist+pushWait | docId=");
            sb.append(docId);
            sb.append(" pushOk=");
            sb.append(zN);
            sb.append(" ");
        } else {
            String docId2 = ((com.disney.wdpro.dash.userEvent.f.Written) fVarB).getDocId();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SESSION_SYNC after persist (no push wait) | docId=");
            sb2.append(docId2);
            sb2.append(" ");
        }
        this.maxInFlightCaptureEvents.get();
        this.inFlightCaptureEvents.get();
        m(segment.getSegmentSumNanos(), segment.getSegmentWriteCount());
    }

    private final void l(String line) {
        byte[] bytes = (line + StringUtils.NEW_LINE).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        synchronized (this.currentSyncFileLock) {
            try {
                long jNanoTime = System.nanoTime();
                boolean zL = L(bytes);
                if (!zL) {
                    o();
                    zL = L(bytes);
                }
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                if (zL) {
                    this.appendWriteTimeSumNanos.addAndGet(jNanoTime2);
                    this.appendWriteCount.incrementAndGet();
                    this.lastCaptureActivityNanos.set(System.nanoTime());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String m(long sumNanos, long count) {
        if (count == 0) {
            return "avgSingleLineWriteMs=n/a appendWriteSamples=0";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Double.valueOf(sumNanos / (count * 1000000.0d))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return "avgSingleLineWriteMs=" + str + " appendWriteSamples=" + count;
    }

    private final boolean n(String docId, long pushWaitCapMs) {
        e eVar = new e();
        this.documentPushWaiters.put(docId, eVar);
        System.nanoTime();
        try {
            q();
            boolean zAwait = eVar.getLatch().await(pushWaitCapMs, TimeUnit.MILLISECONDS);
            System.nanoTime();
            q();
            if ((!zAwait || !eVar.getSuccess()) && zAwait) {
                eVar.getSuccess();
            }
            return zAwait && eVar.getSuccess();
        } finally {
            this.documentPushWaiters.remove(docId, eVar);
        }
    }

    private final boolean o() {
        BufferedOutputStream bufferedOutputStream = this.currentSyncOut;
        this.currentSyncOut = null;
        boolean z = true;
        if (bufferedOutputStream == null) {
            return true;
        }
        try {
            bufferedOutputStream.flush();
        } catch (IOException unused) {
            z = false;
        }
        try {
            bufferedOutputStream.close();
            return z;
        } catch (IOException unused2) {
            return false;
        }
    }

    private final String q() {
        return "thread=" + Thread.currentThread().getName();
    }

    private final void r(File dir, String label) {
        if (dir.exists() && !FilesKt.deleteRecursively(dir)) {
            dir.getAbsolutePath();
        }
    }

    private final void t() throws IOException {
        if (this.sessionSyncAppendArmed.get() && this.currentSyncOut == null) {
            File fileW = w();
            if (fileW.exists() || fileW.mkdirs()) {
                this.currentSyncOut = new BufferedOutputStream(new FileOutputStream(new File(fileW, "current_sync.txt"), true), CURRENT_SYNC_BUFFER_BYTES);
                return;
            }
            throw new IOException("Could not create directory: " + fileW.getAbsolutePath());
        }
    }

    private final DrainExit u(long drainPhaseStartNanos, long drainCapMs) {
        long jNanoTime = System.nanoTime();
        long j2 = (jNanoTime - drainPhaseStartNanos) / 1000000;
        long j3 = (jNanoTime - this.lastCaptureActivityNanos.get()) / 1000000;
        boolean z = this.inFlightCaptureEvents.get() == 0;
        if (j2 >= drainCapMs) {
            return new DrainExit(true, "drain_cap", j2, j3, z);
        }
        return (!z || j3 < 200) ? new DrainExit(false, "waiting", j2, j3, z) : new DrainExit(true, "idle_quiet", j2, j3, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(String logContext) throws InterruptedException {
        n nVar;
        long j2 = 3000 / ((long) 2);
        long j3 = 3000 - j2;
        File fileW = w();
        File file = new File(fileW, "current_sync.txt");
        if (fileW.isDirectory() && file.isFile() && file.length() > 0) {
            nVar = this;
            nVar.K(logContext, 3000L, j2, j3);
        } else {
            nVar = this;
        }
        nVar.sessionSyncCaptureSuspended.set(true);
        nVar.sessionSyncAppendArmed.set(false);
        synchronized (nVar.currentSyncFileLock) {
            d dVarI = I(logContext);
            if (!Intrinsics.areEqual(dVarI, d.b.INSTANCE) && !Intrinsics.areEqual(dVarI, d.a.INSTANCE)) {
                if (!(dVarI instanceof d.Ok)) {
                    throw new NoWhenBranchMatchedException();
                }
                List<Map<String, Object>> listF = nVar.F(((d.Ok) dVarI).getRawText());
                if (listF != null) {
                    String andSet = nVar.sessionSegmentStartIso8601.getAndSet(null);
                    String strB = nVar.b();
                    ArrayList arrayList = new ArrayList(listF.size());
                    arrayList.addAll(listF);
                    nVar.M(new WriteSyncDocumentArgs(logContext, new WriteSyncSegmentPayload(listF.size(), arrayList, andSet, strB, ((d.Ok) dVarI).getSegmentSumNanos(), ((d.Ok) dVarI).getSegmentWriteCount(), false), new WriteSyncPushOptions(j3, true)));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final File w() {
        return new File(this.filesContext.getApplicationInfo().dataDir, "mobile_sync");
    }

    private final String x(String raw) {
        String string;
        if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null || string.length() == 0 || Intrinsics.areEqual(string, PhotoPassUtilsKt.PARTICIPANT_ID)) {
            return null;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence z(ReplicatedDocumentItem replicatedDocumentItem) {
        Intrinsics.checkNotNullParameter(replicatedDocumentItem, "d");
        StringBuilder sb = new StringBuilder();
        sb.append(replicatedDocumentItem.getDocumentId());
        String errorMessage = replicatedDocumentItem.getErrorMessage();
        if (errorMessage != null) {
            sb.append("(err=");
            sb.append(errorMessage);
            sb.append(')');
        }
        return sb.toString();
    }

    public final void A() throws InterruptedException {
        q();
        kotlinx.coroutines.j.b(null, new k(null), 1, null);
    }

    public final void C() throws InterruptedException {
        boolean z = this.sessionSyncAuthenticated.get();
        this.sessionSyncAppendArmed.get();
        Thread.currentThread().getName();
        if (!z) {
            this.sessionSyncAppendArmed.set(false);
            this.sessionSyncCaptureSuspended.set(false);
            return;
        }
        if (this.sessionSyncAppendArmed.get()) {
            this.sessionSyncCaptureSuspended.set(false);
            return;
        }
        this.sessionSyncCaptureSuspended.set(true);
        File fileW = w();
        File file = new File(fileW, "current_sync.txt");
        if (fileW.isDirectory() && file.isFile() && file.length() > 0) {
            kotlinx.coroutines.j.b(null, new l(null), 1, null);
        }
        this.sessionSegmentStartIso8601.set(b());
        this.sessionSyncAppendArmed.set(true);
        this.sessionSyncCaptureSuspended.set(false);
    }

    public final void D() throws InterruptedException {
        this.sessionSyncAuthenticated.set(true);
        C();
    }

    public final void E() throws InterruptedException {
        this.sessionSyncAuthenticated.set(false);
        q();
        kotlinx.coroutines.j.b(null, new m(null), 1, null);
        synchronized (this.currentSyncFileLock) {
            o();
            r(w(), "dataDir mobile_sync");
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dash.couchbase.session_sync.f
    public boolean a(@NotNull com.disney.wdpro.dash.couchbase.session_sync.a event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.sessionSyncAuthenticated.get()) {
            event.getDbName();
            Reflection.getOrCreateKotlinClass(event.getClass()).getSimpleName();
            return false;
        }
        if (this.sessionSyncCaptureSuspended.get()) {
            event.getDbName();
            Reflection.getOrCreateKotlinClass(event.getClass()).getSimpleName();
            return false;
        }
        if (!this.sessionSyncAppendArmed.get()) {
            event.getDbName();
            Reflection.getOrCreateKotlinClass(event.getClass()).getSimpleName();
            return false;
        }
        this.inFlightCaptureEvents.incrementAndGet();
        if (ym0.k.j(this.channel.e(event))) {
            this.lastCaptureActivityNanos.set(System.nanoTime());
            int i = this.inFlightCaptureEvents.get();
            int i2 = this.maxInFlightCaptureEvents.get();
            while (i > i2 && !this.maxInFlightCaptureEvents.compareAndSet(i2, i)) {
                i2 = this.maxInFlightCaptureEvents.get();
            }
            return true;
        }
        this.inFlightCaptureEvents.decrementAndGet();
        new IllegalStateException("session_sync_capture_channel_full");
        event.getDbName();
        Reflection.getOrCreateKotlinClass(event.getClass()).getSimpleName();
        this.inFlightCaptureEvents.get();
        this.maxInFlightCaptureEvents.get();
        y(event);
        return false;
    }

    @Override // com.disney.wdpro.dash.couchbase.session_sync.f
    @NotNull
    public String b() {
        return this.userEventTimestampFormatter.a();
    }

    @Override // com.disney.wdpro.dash.couchbase.session_sync.f
    public void c(@NotNull final String docId, @Nullable final String errorCode) {
        Intrinsics.checkNotNullParameter(docId, "docId");
        e eVar = this.documentPushWaiters.get(docId);
        if (eVar != null) {
            q();
            eVar.c(errorCode == null, new Function0() { // from class: com.disney.wdpro.dash.couchbase.session_sync.m
                public final Object invoke() {
                    return n.B(errorCode, docId);
                }
            });
        } else if (this.documentPushWaiters.size() > 0) {
            q();
        }
    }

    @NotNull
    public final Map<String, Object> p(@NotNull ReplicatorCaptureEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(DineCrashHelper.DINE_RESERVATION_TYPE, "database"), TuplesKt.to("dbName", e2.getDbName()), TuplesKt.to("status", e2.getActivityLevelName()), TuplesKt.to("timestamp", e2.getTimestampIso8601()), TuplesKt.to("progress", e2.getProgressCompleted() + StringUtils.SLASH_SYMBOL + e2.getProgressTotal())});
        String strX = x(e2.getErrorMessage());
        if (strX != null) {
            linkedHashMapLinkedMapOf.put("errorCode", strX);
        }
        return linkedHashMapLinkedMapOf;
    }

    @NotNull
    public final Map<String, Object> s(@NotNull String dbName, @NotNull String timestampIso8601, @NotNull ReplicatedDocumentItem item) {
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        Intrinsics.checkNotNullParameter(timestampIso8601, "timestampIso8601");
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(DineCrashHelper.DINE_RESERVATION_TYPE, "document"), TuplesKt.to("dbName", dbName), TuplesKt.to("docId", item.getDocumentId()), TuplesKt.to("Correlation-Id", item.getCorrelationId()), TuplesKt.to("timestamp", timestampIso8601)});
        String strX = x(item.getErrorMessage());
        if (strX != null) {
            linkedHashMapLinkedMapOf.put("status", "error");
            linkedHashMapLinkedMapOf.put("errorCode", strX);
        }
        return linkedHashMapLinkedMapOf;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String y(@NotNull com.disney.wdpro.dash.couchbase.session_sync.a event) throws NoWhenBranchMatchedException {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof DocumentReplicationCaptureEvent)) {
            if (!(event instanceof ReplicatorCaptureEvent)) {
                throw new NoWhenBranchMatchedException();
            }
            ReplicatorCaptureEvent replicatorCaptureEvent = (ReplicatorCaptureEvent) event;
            String activityLevelName = replicatorCaptureEvent.getActivityLevelName();
            long progressCompleted = replicatorCaptureEvent.getProgressCompleted();
            long progressTotal = replicatorCaptureEvent.getProgressTotal();
            String errorMessage = replicatorCaptureEvent.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = CBDineDetailConstants.NONE;
            }
            return "repActivity=" + activityLevelName + " progress=" + progressCompleted + StringUtils.SLASH_SYMBOL + progressTotal + " repError=" + errorMessage;
        }
        DocumentReplicationCaptureEvent documentReplicationCaptureEvent = (DocumentReplicationCaptureEvent) event;
        int size = documentReplicationCaptureEvent.b().size();
        List<ReplicatedDocumentItem> listB = documentReplicationCaptureEvent.b();
        int i = 0;
        if (!(listB instanceof Collection) || !listB.isEmpty()) {
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                if (((ReplicatedDocumentItem) it.next()).getErrorMessage() != null && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        String strJoinToString$default = SequencesKt.joinToString$default(SequencesKt.take(CollectionsKt.asSequence(CollectionsKt.sortedWith(documentReplicationCaptureEvent.b(), new j())), 8), StringUtils.COMMA_SPACE_DELIMITER, null, null, 0, null, new Function1() { // from class: com.disney.wdpro.dash.couchbase.session_sync.l
            public final Object invoke(Object obj) {
                return n.z((ReplicatedDocumentItem) obj);
            }
        }, 30, null);
        if (size > 8) {
            StringBuilder sb = new StringBuilder();
            sb.append(" …(+");
            sb.append(size - 8);
            sb.append(" docs)");
            string = sb.toString();
        } else {
            string = "";
        }
        return "push=" + documentReplicationCaptureEvent.getPush() + " docCount=" + size + " docsWithReplicationError=" + i + " ids=[" + strJoinToString$default + string + "]";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Inject
    public n(@NotNull Context context, @NotNull Provider<com.disney.wdpro.dash.userEvent.h> provider, @NotNull com.disney.wdpro.dash.userEvent.l lVar, @Named(com.disney.wdpro.commons.di.c.IO_DISPATCHER) @NotNull l0 l0Var) {
        this(context, provider, lVar, l0Var, DEFAULT_CHANNEL_CAPACITY);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(provider, "userEventManager");
        Intrinsics.checkNotNullParameter(lVar, "userEventTimestampFormatter");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
    }
}
