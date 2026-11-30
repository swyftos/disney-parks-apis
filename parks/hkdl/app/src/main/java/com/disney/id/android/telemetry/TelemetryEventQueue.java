package com.disney.id.android.telemetry;

import com.disney.id.android.Identity;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.state.IdentityState;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import com.disney.id.android.telemetry.persistence.TelemetryEventDAO;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ln0.c0;
import ln0.h0;
import ln0.i;
import ln0.j;
import ln0.j0;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 {2\u00020\u0001:\u0001{B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0013J\u001d\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0013J)\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f0\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001fH\u0002¢\u0006\u0004\b%\u0010&J&\u0010)\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001f2\u0006\u0010(\u001a\u00020'H\u0082@¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\rH\u0082@¢\u0006\u0004\b+\u0010\u0011JI\u00104\u001a\u00020!2\u0006\u0010,\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010\u001b2\b\u00102\u001a\u0004\u0018\u00010\u001b2\b\u00103\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b4\u00105J'\u00107\u001a\u00020!2\u0006\u0010\f\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u00108JO\u00109\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u00102\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010=\u001a\u00020!H\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010@R\"\u0010B\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010^\u001a\u00020]8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b^\u0010_\u0012\u0004\bd\u0010?\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010f\u001a\u00020e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010p\u001a\b\u0012\u0004\u0012\u00020!0o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010r\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u001c\u0010t\u001a\b\u0012\u0004\u0012\u00020!0o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010qR\u0014\u0010u\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010sR\"\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0v8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010z¨\u0006|"}, d2 = {"Lcom/disney/id/android/telemetry/TelemetryEventQueue;", "Lcom/disney/id/android/telemetry/EventQueue;", "Lkotlinx/coroutines/p0;", "telemetryScope", "senderScope", "<init>", "(Lkotlinx/coroutines/p0;Lkotlinx/coroutines/p0;)V", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "eventKey", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "getEvent", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "event", "", "insertEvent", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enforceStorageCap", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tagDegradedStateIfNeeded", "(Lcom/disney/id/android/telemetry/TelemetryEvent;)Lcom/disney/id/android/telemetry/TelemetryEvent;", "telemetryEvent", "", "disableThrottle", "", "endTime", "finishedEventInfo", "(Lcom/disney/id/android/telemetry/TelemetryEvent;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "determineThrottleLevel", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Z)Ljava/lang/String;", "lastChanceDataCheck", "", "events", "Lkotlinx/coroutines/f2;", "sendOldEvents", "(Ljava/util/List;)Lkotlinx/coroutines/f2;", "finishedEventInfoOldEvent", "chunkForSending", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/id/android/telemetry/Sender$SenderResponse;", UXProxyConstants.Telemetry.RESULT_KEY, "handleBatchSendResult", "(Ljava/util/List;Lcom/disney/id/android/telemetry/Sender$SenderResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maybeFlushOnThreshold", "telemetryEventKey", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "errorCategory", "Lcom/disney/id/android/error/TelemetryErrorCode;", "errorCode", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "scope", "tags", "appendEventCodes", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/error/TelemetryErrorCategory;Lcom/disney/id/android/error/TelemetryErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "finishImmediately", "startEvent", "(Lcom/disney/id/android/telemetry/TelemetryEvent;ZJ)Lkotlinx/coroutines/f2;", "finishEvent", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/error/TelemetryErrorCategory;Lcom/disney/id/android/error/TelemetryErrorCode;Ljava/lang/String;ZLjava/lang/String;J)Lkotlinx/coroutines/f2;", "sendCompletedEvents$IdentitySDK_release", "()Lkotlinx/coroutines/f2;", "sendCompletedEvents", "close", "()V", "Lkotlinx/coroutines/p0;", "Lcom/disney/id/android/telemetry/Sender;", "sender", "Lcom/disney/id/android/telemetry/Sender;", "getSender$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Sender;", "setSender$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Sender;)V", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "eventDatabase", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "getEventDatabase$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "setEventDatabase$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;)V", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getUnsecureStorage$IdentitySDK_release$annotations", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "storedEventCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lln0/c0;", "telemetryQueue", "Lln0/c0;", "telemetryObserver", "Lkotlinx/coroutines/f2;", "senderQueue", "senderObserver", "Ljava/util/concurrent/atomic/AtomicReference;", "sdkInstallId", "Ljava/util/concurrent/atomic/AtomicReference;", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetryEventQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryEventQueue.kt\ncom/disney/id/android/telemetry/TelemetryEventQueue\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,436:1\n111#2:437\n1563#3:438\n1634#3,3:439\n*S KotlinDebug\n*F\n+ 1 TelemetryEventQueue.kt\ncom/disney/id/android/telemetry/TelemetryEventQueue\n*L\n302#1:437\n409#1:438\n409#1:439,3\n*E\n"})
public final class TelemetryEventQueue implements EventQueue {
    private static final int DEFAULT_BATCH_SIZE = 200;
    private static final long DEFAULT_FLUSH_INTERVAL_MS = 60000;
    private static final int INVALID_TIMESTAMP_VALUE = -1;
    private static final int MAX_BATCH_BYTES = 40960;
    private static final int MAX_STORED_EVENTS = 2000;
    private static final String TAG = "TelemetryEventQueue";

    @Inject
    public TelemetryDatabase eventDatabase;

    @Inject
    public RegisteredDeviceHolder registeredDeviceHolder;
    private final AtomicReference<String> sdkInstallId;

    @Inject
    public Sender sender;
    private final f2 senderObserver;
    private c0<f2> senderQueue;
    private final p0 senderScope;

    @Inject
    public SiteConfigHolder siteConfigHolder;
    private final AtomicInteger storedEventCount;

    @Inject
    public Stumper stumper;
    private final f2 telemetryObserver;
    private c0<f2> telemetryQueue;
    private final p0 telemetryScope;

    @Inject
    public LocalStorage unsecureStorage;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$1", f = "TelemetryEventQueue.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class C00301<T> implements j {
            final /* synthetic */ TelemetryEventQueue this$0;

            C00301(TelemetryEventQueue telemetryEventQueue) {
                this.this$0 = telemetryEventQueue;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((f2) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(f2 f2Var, Continuation<? super Unit> continuation) {
                TelemetryEventQueue$1$1$emit$1 telemetryEventQueue$1$1$emit$1;
                if (continuation instanceof TelemetryEventQueue$1$1$emit$1) {
                    telemetryEventQueue$1$1$emit$1 = (TelemetryEventQueue$1$1$emit$1) continuation;
                    int i = telemetryEventQueue$1$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        telemetryEventQueue$1$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        telemetryEventQueue$1$1$emit$1 = new TelemetryEventQueue$1$1$emit$1(this, continuation);
                    }
                } else {
                    telemetryEventQueue$1$1$emit$1 = new TelemetryEventQueue$1$1$emit$1(this, continuation);
                }
                Object obj = telemetryEventQueue$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = telemetryEventQueue$1$1$emit$1.label;
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Stumper.i$default(this.this$0.getStumper$IdentitySDK_release(), TelemetryEventQueue.TAG, "Sender event received", null, null, 12, null);
                        f2Var.start();
                        telemetryEventQueue$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(f2Var);
                        telemetryEventQueue$1$1$emit$1.label = 1;
                        this = (C00301<T>) f2Var.join(telemetryEventQueue$1$1$emit$1);
                        if (this == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Exception e) {
                    Stumper.e$default(this.this$0.getStumper$IdentitySDK_release(), TelemetryEventQueue.TAG, "Sender job failed: " + e.getMessage(), null, e, 4, null);
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h0 h0VarB = k.b(TelemetryEventQueue.this.senderQueue);
                C00301 c00301 = new C00301(TelemetryEventQueue.this);
                this.label = 1;
                if (h0VarB.collect(c00301, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$2", f = "TelemetryEventQueue.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<TelemetryEvent> $events;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<TelemetryEvent> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$events = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new AnonymousClass2(this.$events, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = TelemetryEventQueue.this.senderQueue;
                f2 f2VarSendOldEvents = TelemetryEventQueue.this.sendOldEvents(this.$events);
                this.label = 1;
                if (c0Var.emit(f2VarSendOldEvents, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$3", f = "TelemetryEventQueue.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new AnonymousClass3(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.disney.id.android.telemetry.TelemetryEventQueue$3, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.disney.id.android.telemetry.TelemetryEventQueue$3] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v9 */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i<Integer> iVarObserveEventCount = TelemetryEventQueue.this.getEventDatabase$IdentitySDK_release().telemetryDao().observeEventCount();
                    final TelemetryEventQueue telemetryEventQueue = TelemetryEventQueue.this;
                    j jVar = new j() { // from class: com.disney.id.android.telemetry.TelemetryEventQueue.3.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(int i2, Continuation<? super Unit> continuation) {
                            telemetryEventQueue.storedEventCount.set(i2);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    Object objCollect = iVarObserveEventCount.collect(jVar, (Continuation) this);
                    this = objCollect;
                    if (objCollect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Stumper.e$default(TelemetryEventQueue.this.getStumper$IdentitySDK_release(), TelemetryEventQueue.TAG, "Event count observer stopped: " + e2.getMessage(), null, null, 12, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$4", f = "TelemetryEventQueue.kt", i = {0, 1}, l = {136, 137}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = TelemetryEventQueue.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        /* JADX WARN: Code duplicated, block: B:16:0x0036  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004a -> B:11:0x0022). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.p0 r0 = (kotlinx.coroutines.p0) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L1f
                if (r2 == r4) goto L1b
                if (r2 != r3) goto L13
                goto L1f
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L36
            L1f:
                kotlin.ResultKt.throwOnFailure(r8)
            L22:
                boolean r8 = kotlinx.coroutines.q0.i(r0)
                if (r8 == 0) goto L4d
                r7.L$0 = r0
                r7.label = r4
                r5 = 60000(0xea60, double:2.9644E-319)
                java.lang.Object r8 = kotlinx.coroutines.z0.b(r5, r7)
                if (r8 != r1) goto L36
                goto L4c
            L36:
                com.disney.id.android.telemetry.TelemetryEventQueue r8 = com.disney.id.android.telemetry.TelemetryEventQueue.this
                ln0.c0 r8 = com.disney.id.android.telemetry.TelemetryEventQueue.access$getSenderQueue$p(r8)
                com.disney.id.android.telemetry.TelemetryEventQueue r2 = com.disney.id.android.telemetry.TelemetryEventQueue.this
                kotlinx.coroutines.f2 r2 = r2.sendCompletedEvents$IdentitySDK_release()
                r7.L$0 = r0
                r7.label = r3
                java.lang.Object r8 = r8.emit(r2, r7)
                if (r8 != r1) goto L22
            L4c:
                return r1
            L4d:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.telemetry.TelemetryEventQueue.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$5", f = "TelemetryEventQueue.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new AnonymousClass5(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h0 h0VarB = k.b(TelemetryEventQueue.this.telemetryQueue);
                final TelemetryEventQueue telemetryEventQueue = TelemetryEventQueue.this;
                j jVar = new j() { // from class: com.disney.id.android.telemetry.TelemetryEventQueue.5.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((f2) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(f2 f2Var, Continuation<? super Unit> continuation) {
                        Stumper.i$default(telemetryEventQueue.getStumper$IdentitySDK_release(), TelemetryEventQueue.TAG, "Telemetry event received", null, null, 12, null);
                        f2Var.start();
                        Object objJoin = f2Var.join(continuation);
                        return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (h0VarB.collect(jVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$appendEventCodes$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$appendEventCodes$1", f = "TelemetryEventQueue.kt", i = {0}, l = {174}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class C02691 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryErrorCategory $errorCategory;
        final /* synthetic */ TelemetryErrorCode $errorCode;
        final /* synthetic */ String $info;
        final /* synthetic */ String $scope;
        final /* synthetic */ String $tags;
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02691(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, String str2, String str3, Continuation<? super C02691> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
            this.$errorCategory = telemetryErrorCategory;
            this.$errorCode = telemetryErrorCode;
            this.$info = str;
            this.$scope = str2;
            this.$tags = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new C02691(this.$telemetryEventKey, this.$errorCategory, this.$errorCode, this.$info, this.$scope, this.$tags, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2VarC = kotlinx.coroutines.i.c(TelemetryEventQueue.this.telemetryScope, TelemetryEventQueue.this.telemetryScope.getCoroutineContext(), r0.LAZY, new TelemetryEventQueue$appendEventCodes$1$job$1(TelemetryEventQueue.this, this.$telemetryEventKey, this.$errorCategory, this.$errorCode, this.$info, this.$scope, this.$tags, null));
                c0 c0Var = TelemetryEventQueue.this.telemetryQueue;
                this.L$0 = SpillingKt.nullOutSpilledVariable(f2VarC);
                this.label = 1;
                if (c0Var.emit(f2VarC, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$enforceStorageCap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue", f = "TelemetryEventQueue.kt", i = {1, 1}, l = {210, 214}, m = "enforceStorageCap", n = {"count", "overflow"}, s = {"I$0", "I$1"})
    static final class C02701 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        C02701(Continuation<? super C02701> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TelemetryEventQueue.this.enforceStorageCap(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$finishEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$finishEvent$1", f = "TelemetryEventQueue.kt", i = {0}, l = {238}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class C02711 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $disableThrottle;
        final /* synthetic */ long $endTime;
        final /* synthetic */ TelemetryErrorCategory $errorCategory;
        final /* synthetic */ TelemetryErrorCode $errorCode;
        final /* synthetic */ TelemetryEventKey $eventKey;
        final /* synthetic */ String $info;
        final /* synthetic */ String $scope;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02711(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, String str2, boolean z, long j, Continuation<? super C02711> continuation) {
            super(2, continuation);
            this.$eventKey = telemetryEventKey;
            this.$errorCategory = telemetryErrorCategory;
            this.$errorCode = telemetryErrorCode;
            this.$info = str;
            this.$scope = str2;
            this.$disableThrottle = z;
            this.$endTime = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new C02711(this.$eventKey, this.$errorCategory, this.$errorCode, this.$info, this.$scope, this.$disableThrottle, this.$endTime, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2VarC = kotlinx.coroutines.i.c(TelemetryEventQueue.this.telemetryScope, TelemetryEventQueue.this.telemetryScope.getCoroutineContext(), r0.LAZY, new TelemetryEventQueue$finishEvent$1$job$1(TelemetryEventQueue.this, this.$eventKey, this.$errorCategory, this.$errorCode, this.$info, this.$scope, this.$disableThrottle, this.$endTime, null));
                c0 c0Var = TelemetryEventQueue.this.telemetryQueue;
                this.L$0 = SpillingKt.nullOutSpilledVariable(f2VarC);
                this.label = 1;
                if (c0Var.emit(f2VarC, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$finishedEventInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue", f = "TelemetryEventQueue.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {264}, m = "finishedEventInfo", n = {"telemetryEvent", "throttleLevel", "it", "disableThrottle", "endTime", "processTime", "$i$a$-also-TelemetryEventQueue$finishedEventInfo$2"}, s = {"L$0", "L$1", "L$3", "Z$0", "J$0", "J$1", "I$0"})
    static final class C02721 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02721(Continuation<? super C02721> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TelemetryEventQueue.this.finishedEventInfo(null, false, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$insertEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue", f = "TelemetryEventQueue.kt", i = {0, 1}, l = {199, 200}, m = "insertEvent", n = {"event", "event"}, s = {"L$0", "L$0"})
    static final class C02731 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02731(Continuation<? super C02731> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TelemetryEventQueue.this.insertEvent(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$maybeFlushOnThreshold$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue", f = "TelemetryEventQueue.kt", i = {1}, l = {424, 426}, m = "maybeFlushOnThreshold", n = {"completedCount"}, s = {"I$0"})
    static final class C02741 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C02741(Continuation<? super C02741> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TelemetryEventQueue.this.maybeFlushOnThreshold(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$sendOldEvents$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$sendOldEvents$1", f = "TelemetryEventQueue.kt", i = {0, 0, 1, 1, 1}, l = {312, 313}, m = "invokeSuspend", n = {"prepared", "batch", "prepared", "batch", UXProxyConstants.Telemetry.RESULT_KEY}, s = {"L$0", "L$2", "L$0", "L$2", "L$3"})
    @SourceDebugExtension({"SMAP\nTelemetryEventQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryEventQueue.kt\ncom/disney/id/android/telemetry/TelemetryEventQueue$sendOldEvents$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,436:1\n1563#2:437\n1634#2,3:438\n*S KotlinDebug\n*F\n+ 1 TelemetryEventQueue.kt\ncom/disney/id/android/telemetry/TelemetryEventQueue$sendOldEvents$1\n*L\n310#1:437\n310#1:438,3\n*E\n"})
    static final class C02751 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<TelemetryEvent> $events;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ TelemetryEventQueue this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02751(List<TelemetryEvent> list, TelemetryEventQueue telemetryEventQueue, Continuation<? super C02751> continuation) {
            super(2, continuation);
            this.$events = list;
            this.this$0 = telemetryEventQueue;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02751(this.$events, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0073 A[PHI: r4 r10
  0x0073: PHI (r4v2 java.util.List) = (r4v0 java.util.List), (r4v5 java.util.List) binds: [B:15:0x0069, B:27:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r10v9 java.util.Iterator) = (r10v6 java.util.Iterator), (r10v11 java.util.Iterator) binds: [B:15:0x0069, B:27:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:18:0x0079  */
        /* JADX WARN: Code duplicated, block: B:21:0x009b  */
        /* JADX WARN: Code duplicated, block: B:25:0x00bc  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00bc -> B:7:0x0021). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3d
                if (r1 == r3) goto L2d
                if (r1 != r2) goto L25
                java.lang.Object r1 = r9.L$3
                com.disney.id.android.telemetry.Sender$SenderResponse r1 = (com.disney.id.android.telemetry.Sender.SenderResponse) r1
                java.lang.Object r4 = r9.L$2
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r4 = r9.L$1
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r5 = r9.L$0
                java.util.List r5 = (java.util.List) r5
                kotlin.ResultKt.throwOnFailure(r10)
            L21:
                r10 = r4
                r4 = r5
                goto Lbf
            L25:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L2d:
                java.lang.Object r1 = r9.L$2
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r4 = r9.L$1
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r5 = r9.L$0
                java.util.List r5 = (java.util.List) r5
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9f
            L3d:
                kotlin.ResultKt.throwOnFailure(r10)
                java.util.List<com.disney.id.android.telemetry.TelemetryEvent> r10 = r9.$events
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                com.disney.id.android.telemetry.TelemetryEventQueue r1 = r9.this$0
                java.util.ArrayList r4 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r10, r5)
                r4.<init>(r5)
                java.util.Iterator r10 = r10.iterator()
            L55:
                boolean r5 = r10.hasNext()
                if (r5 == 0) goto L69
                java.lang.Object r5 = r10.next()
                com.disney.id.android.telemetry.TelemetryEvent r5 = (com.disney.id.android.telemetry.TelemetryEvent) r5
                com.disney.id.android.telemetry.TelemetryEvent r5 = com.disney.id.android.telemetry.TelemetryEventQueue.access$finishedEventInfoOldEvent(r1, r5)
                r4.add(r5)
                goto L55
            L69:
                com.disney.id.android.telemetry.TelemetryEventQueue r10 = r9.this$0
                java.util.List r10 = com.disney.id.android.telemetry.TelemetryEventQueue.access$chunkForSending(r10, r4)
                java.util.Iterator r10 = r10.iterator()
            L73:
                boolean r1 = r10.hasNext()
                if (r1 == 0) goto Lc3
                java.lang.Object r1 = r10.next()
                java.util.List r1 = (java.util.List) r1
                com.disney.id.android.telemetry.TelemetryEventQueue r5 = r9.this$0
                com.disney.id.android.telemetry.Sender r5 = r5.getSender$IdentitySDK_release()
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r9.L$0 = r6
                r9.L$1 = r10
                r9.L$2 = r1
                r6 = 0
                r9.L$3 = r6
                r9.label = r3
                java.lang.Object r5 = r5.send(r1, r9)
                if (r5 != r0) goto L9b
                goto Lbb
            L9b:
                r8 = r4
                r4 = r10
                r10 = r5
                r5 = r8
            L9f:
                com.disney.id.android.telemetry.Sender$SenderResponse r10 = (com.disney.id.android.telemetry.Sender.SenderResponse) r10
                com.disney.id.android.telemetry.TelemetryEventQueue r6 = r9.this$0
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r9.L$0 = r7
                r9.L$1 = r4
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r9.L$2 = r7
                r9.L$3 = r10
                r9.label = r2
                java.lang.Object r1 = com.disney.id.android.telemetry.TelemetryEventQueue.access$handleBatchSendResult(r6, r1, r10, r9)
                if (r1 != r0) goto Lbc
            Lbb:
                return r0
            Lbc:
                r1 = r10
                goto L21
            Lbf:
                boolean r1 = r1 instanceof com.disney.id.android.telemetry.Sender.SenderResponse.Failure
                if (r1 == 0) goto L73
            Lc3:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.telemetry.TelemetryEventQueue.C02751.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$startEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$startEvent$1", f = "TelemetryEventQueue.kt", i = {1, 1}, l = {183, 194}, m = "invokeSuspend", n = {"startEvent", "job"}, s = {"L$0", "L$1"})
    static final class C02761 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $endTime;
        final /* synthetic */ TelemetryEvent $event;
        final /* synthetic */ boolean $finishImmediately;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ TelemetryEventQueue this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02761(boolean z, TelemetryEventQueue telemetryEventQueue, TelemetryEvent telemetryEvent, long j, Continuation<? super C02761> continuation) {
            super(2, continuation);
            this.$finishImmediately = z;
            this.this$0 = telemetryEventQueue;
            this.$event = telemetryEvent;
            this.$endTime = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02761(this.$finishImmediately, this.this$0, this.$event, this.$endTime, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
        
            if (r13 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x007f, code lost:
        
            if (r1.emit(r12, r9) == r0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C02761 c02761;
            TelemetryEvent telemetryEvent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    c02761 = this;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$finishImmediately) {
                TelemetryEventQueue telemetryEventQueue = this.this$0;
                TelemetryEvent telemetryEvent2 = this.$event;
                long j = this.$endTime;
                this.label = 1;
                c02761 = this;
                obj = TelemetryEventQueue.finishedEventInfo$default(telemetryEventQueue, telemetryEvent2, false, j, c02761, 2, null);
            } else {
                c02761 = this;
                telemetryEvent = c02761.$event;
                f2 f2VarC = kotlinx.coroutines.i.c(c02761.this$0.telemetryScope, c02761.this$0.telemetryScope.getCoroutineContext(), r0.LAZY, new TelemetryEventQueue$startEvent$1$job$1(c02761.this$0, telemetryEvent, c02761.$finishImmediately, null));
                c0 c0Var = c02761.this$0.telemetryQueue;
                c02761.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
                c02761.L$1 = SpillingKt.nullOutSpilledVariable(f2VarC);
                c02761.label = 2;
            }
            return coroutine_suspended;
            telemetryEvent = (TelemetryEvent) obj;
            f2 f2VarC2 = kotlinx.coroutines.i.c(c02761.this$0.telemetryScope, c02761.this$0.telemetryScope.getCoroutineContext(), r0.LAZY, new TelemetryEventQueue$startEvent$1$job$1(c02761.this$0, telemetryEvent, c02761.$finishImmediately, null));
            c0 c0Var2 = c02761.this$0.telemetryQueue;
            c02761.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            c02761.L$1 = SpillingKt.nullOutSpilledVariable(f2VarC2);
            c02761.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public TelemetryEventQueue(p0 p0Var, p0 p0Var2) {
        Intrinsics.checkNotNullParameter(p0Var, "telemetryScope");
        Intrinsics.checkNotNullParameter(p0Var2, "senderScope");
        this.telemetryScope = p0Var;
        this.senderScope = p0Var2;
        this.storedEventCount = new AtomicInteger(0);
        this.telemetryQueue = j0.b(0, 0, (kn0.a) null, 7, (Object) null);
        this.senderQueue = j0.b(0, 0, (kn0.a) null, 7, (Object) null);
        this.sdkInstallId = new AtomicReference<>(null);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        List list = (List) kotlinx.coroutines.i.e(p0Var2.getCoroutineContext(), new TelemetryEventQueue$events$1(this, null));
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "old event count: " + list.size(), null, null, 12, null);
        this.senderObserver = kotlinx.coroutines.i.d(p0Var2, (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        kotlinx.coroutines.i.d(p0Var2, (CoroutineContext) null, (r0) null, new AnonymousClass2(list, null), 3, (Object) null);
        kotlinx.coroutines.i.d(p0Var2, (CoroutineContext) null, (r0) null, new AnonymousClass3(null), 3, (Object) null);
        kotlinx.coroutines.i.d(p0Var2, (CoroutineContext) null, (r0) null, new AnonymousClass4(null), 3, (Object) null);
        this.telemetryObserver = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass5(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<List<TelemetryEvent>> chunkForSending(List<TelemetryEvent> events) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (TelemetryEvent telemetryEvent : events) {
            int iEstimatedSerializedBytes = telemetryEvent.estimatedSerializedBytes();
            List list = (List) CollectionsKt.lastOrNull(arrayList);
            if (list == null || list.size() >= 200 || (!list.isEmpty() && i + iEstimatedSerializedBytes > MAX_BATCH_BYTES)) {
                arrayList.add(CollectionsKt.mutableListOf(new TelemetryEvent[]{telemetryEvent}));
                i = iEstimatedSerializedBytes;
            } else {
                list.add(telemetryEvent);
                i += iEstimatedSerializedBytes;
            }
        }
        return arrayList;
    }

    private final String determineThrottleLevel(TelemetryEvent telemetryEvent, boolean disableThrottle) {
        String errorCategory;
        String throttleLevel = telemetryEvent.getThrottleLevel();
        if (!disableThrottle && ((errorCategory = telemetryEvent.getErrorCategory()) == null || StringsKt.isBlank(errorCategory))) {
            return throttleLevel;
        }
        return "overridden(was " + throttleLevel + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a2, code lost:
    
        if (r11.deleteOldestEvents(r2, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object enforceStorageCap(Continuation<? super Unit> continuation) {
        C02701 c02701;
        if (continuation instanceof C02701) {
            c02701 = (C02701) continuation;
            int i = c02701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02701.label = i - Integer.MIN_VALUE;
            } else {
                c02701 = new C02701(continuation);
            }
        } else {
            c02701 = new C02701(continuation);
        }
        Object eventCount = c02701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02701.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(eventCount);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(eventCount);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(eventCount);
        if (this.storedEventCount.get() <= MAX_STORED_EVENTS) {
            return Unit.INSTANCE;
        }
        TelemetryEventDAO telemetryEventDAOTelemetryDao = getEventDatabase$IdentitySDK_release().telemetryDao();
        c02701.label = 1;
        eventCount = telemetryEventDAOTelemetryDao.getEventCount(c02701);
        if (eventCount != coroutine_suspended) {
        }
        return coroutine_suspended;
        int iIntValue = ((Number) eventCount).intValue();
        if (iIntValue <= MAX_STORED_EVENTS) {
            return Unit.INSTANCE;
        }
        int i3 = iIntValue - 2000;
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Storage cap exceeded (" + iIntValue + " > 2000); evicting " + i3 + " oldest event(s)", null, null, 12, null);
        TelemetryEventDAO telemetryEventDAOTelemetryDao2 = getEventDatabase$IdentitySDK_release().telemetryDao();
        c02701.I$0 = iIntValue;
        c02701.I$1 = i3;
        c02701.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object finishedEventInfo(TelemetryEvent telemetryEvent, boolean z, long j, Continuation<? super TelemetryEvent> continuation) {
        C02721 c02721;
        if (continuation instanceof C02721) {
            c02721 = (C02721) continuation;
            int i = c02721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02721.label = i - Integer.MIN_VALUE;
            } else {
                c02721 = new C02721(continuation);
            }
        } else {
            c02721 = new C02721(continuation);
        }
        Object obj = c02721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02721.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEvent telemetryEvent2 = (TelemetryEvent) c02721.L$2;
            ResultKt.throwOnFailure(obj);
            return telemetryEvent2;
        }
        ResultKt.throwOnFailure(obj);
        String timestamp = telemetryEvent.getTimestamp();
        long jMax = Math.max(j - (timestamp != null ? Long.parseLong(timestamp) : 0L), -1L);
        String strDetermineThrottleLevel = determineThrottleLevel(telemetryEvent, z);
        TelemetryEvent telemetryEventCopy$default = TelemetryEvent.copy$default(lastChanceDataCheck(telemetryEvent), null, null, null, null, null, null, null, null, null, null, String.valueOf(j), null, null, null, null, null, String.valueOf(jMax), null, null, null, strDetermineThrottleLevel, null, null, true, null, null, null, null, null, null, 1064238079, null);
        c02721.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
        c02721.L$1 = SpillingKt.nullOutSpilledVariable(strDetermineThrottleLevel);
        c02721.L$2 = telemetryEventCopy$default;
        c02721.L$3 = SpillingKt.nullOutSpilledVariable(telemetryEventCopy$default);
        c02721.Z$0 = z;
        c02721.J$0 = j;
        c02721.J$1 = jMax;
        c02721.I$0 = 0;
        c02721.label = 1;
        return insertEvent(telemetryEventCopy$default, c02721) == coroutine_suspended ? coroutine_suspended : telemetryEventCopy$default;
    }

    static /* synthetic */ Object finishedEventInfo$default(TelemetryEventQueue telemetryEventQueue, TelemetryEvent telemetryEvent, boolean z, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return telemetryEventQueue.finishedEventInfo(telemetryEvent, z, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TelemetryEvent finishedEventInfoOldEvent(TelemetryEvent event) {
        return TelemetryEvent.copy$default(lastChanceDataCheck(!event.getEventCompleted() ? TelemetryEvent.copy$default(TelemetryEvent.updateEvent$default(event, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE.getDescription(), TelemetryErrorCode.ERROR_CODE_EVENT_NOT_CLOSED.getDescription(), null, null, null, 28, null), null, null, null, null, null, null, null, null, null, null, "-1", null, null, null, null, null, "-1", null, null, null, null, null, null, false, null, null, null, null, null, null, 1073675263, null) : event), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, determineThrottleLevel(event, false), null, null, false, null, null, null, null, null, null, 1072693247, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getEvent(TelemetryEventKey telemetryEventKey, Continuation<? super TelemetryEvent> continuation) {
        return getEventDatabase$IdentitySDK_release().telemetryDao().getEvent(telemetryEventKey.getId(), continuation);
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object handleBatchSendResult(List<TelemetryEvent> list, Sender.SenderResponse senderResponse, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        if (!(senderResponse instanceof Sender.SenderResponse.Success)) {
            if (!(senderResponse instanceof Sender.SenderResponse.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Failure sending batch of " + list.size() + "; events stay queued for the next flush", null, null, 12, null);
            return Unit.INSTANCE;
        }
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Success sending batch of " + list.size(), null, null, 12, null);
        TelemetryEventDAO telemetryEventDAOTelemetryDao = getEventDatabase$IdentitySDK_release().telemetryDao();
        List<TelemetryEvent> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TelemetryEvent) it.next()).getEventId());
        }
        Object objDeleteEvents = telemetryEventDAOTelemetryDao.deleteEvents(arrayList, continuation);
        return objDeleteEvents == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteEvents : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (enforceStorageCap(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object insertEvent(TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation) {
        C02731 c02731;
        if (continuation instanceof C02731) {
            c02731 = (C02731) continuation;
            int i = c02731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02731.label = i - Integer.MIN_VALUE;
            } else {
                c02731 = new C02731(continuation);
            }
        } else {
            c02731 = new C02731(continuation);
        }
        Object obj = c02731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02731.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "start event insert", null, null, 12, null);
            TelemetryEventDAO telemetryEventDAOTelemetryDao = getEventDatabase$IdentitySDK_release().telemetryDao();
            c02731.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            c02731.label = 1;
            if (telemetryEventDAOTelemetryDao.insert(telemetryEvent, c02731) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            telemetryEvent = (TelemetryEvent) c02731.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        c02731.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
        c02731.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TelemetryEvent lastChanceDataCheck(TelemetryEvent telemetryEvent) {
        String detectedCountry;
        String str;
        String sdkInstallId = telemetryEvent.getSdkInstallId();
        if (sdkInstallId == null && (str = getSdkInstallId().get()) != null) {
            sdkInstallId = str;
        }
        String detectedCountry2 = telemetryEvent.getDetectedCountry();
        String str2 = (detectedCountry2 != null || (detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry()) == null) ? detectedCountry2 : detectedCountry;
        String deviceId = telemetryEvent.getDeviceId();
        String lowerCase = null;
        if (deviceId == null) {
            RegisteredDevice registeredDevice = getRegisteredDeviceHolder$IdentitySDK_release().get();
            deviceId = registeredDevice != null ? registeredDevice.getDeviceId() : null;
        }
        String str3 = deviceId;
        String browser = telemetryEvent.getBrowser();
        if (browser == null || StringsKt.isBlank(browser)) {
            browser = (String) getUnsecureStorage$IdentitySDK_release().getOptional(IdentityTelemetry.BROWSER_AGENT_KEY, null, String.class, null);
        }
        String str4 = browser;
        if (sdkInstallId != null) {
            lowerCase = sdkInstallId.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return TelemetryEvent.copy$default(telemetryEvent, null, str4, null, null, null, null, str2, str3, null, null, null, null, null, null, null, null, null, lowerCase, null, null, null, null, null, false, null, null, null, null, null, null, 1073610557, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (r2.emit(r5, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object maybeFlushOnThreshold(Continuation<? super Unit> continuation) {
        C02741 c02741;
        if (continuation instanceof C02741) {
            c02741 = (C02741) continuation;
            int i = c02741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02741.label = i - Integer.MIN_VALUE;
            } else {
                c02741 = new C02741(continuation);
            }
        } else {
            c02741 = new C02741(continuation);
        }
        Object completedEventCount = c02741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02741.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(completedEventCount);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(completedEventCount);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(completedEventCount);
        TelemetryEventDAO telemetryEventDAOTelemetryDao = getEventDatabase$IdentitySDK_release().telemetryDao();
        c02741.label = 1;
        completedEventCount = telemetryEventDAOTelemetryDao.getCompletedEventCount(c02741);
        if (completedEventCount != coroutine_suspended) {
        }
        return coroutine_suspended;
        int iIntValue = ((Number) completedEventCount).intValue();
        if (iIntValue < 200) {
            return Unit.INSTANCE;
        }
        c0<f2> c0Var = this.senderQueue;
        f2 f2VarSendCompletedEvents$IdentitySDK_release = sendCompletedEvents$IdentitySDK_release();
        c02741.I$0 = iIntValue;
        c02741.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 sendOldEvents(List<TelemetryEvent> events) {
        p0 p0Var = this.senderScope;
        return kotlinx.coroutines.i.c(p0Var, p0Var.getCoroutineContext(), r0.LAZY, new C02751(events, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TelemetryEvent tagDegradedStateIfNeeded(TelemetryEvent event) {
        return Identity.INSTANCE.getState().getValue() == IdentityState.DEGRADED ? TelemetryEvent.updateEvent$default(event, null, null, null, null, TelemetryTag.DEGRADED_STATE.getValue(), 15, null) : event;
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public f2 appendEventCodes(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info, String scope, String tags) {
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        return kotlinx.coroutines.i.d(this.telemetryScope, (CoroutineContext) null, (r0) null, new C02691(telemetryEventKey, errorCategory, errorCode, info, scope, tags, null), 3, (Object) null);
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public void close() {
        getEventDatabase$IdentitySDK_release().close();
        q0.f(this.telemetryScope, (CancellationException) null, 1, (Object) null);
        q0.f(this.senderScope, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public f2 finishEvent(TelemetryEventKey eventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info, boolean disableThrottle, String scope, long endTime) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        return kotlinx.coroutines.i.d(this.telemetryScope, (CoroutineContext) null, (r0) null, new C02711(eventKey, errorCategory, errorCode, info, scope, disableThrottle, endTime, null), 3, (Object) null);
    }

    public final TelemetryDatabase getEventDatabase$IdentitySDK_release() {
        TelemetryDatabase telemetryDatabase = this.eventDatabase;
        if (telemetryDatabase != null) {
            return telemetryDatabase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventDatabase");
        return null;
    }

    public final RegisteredDeviceHolder getRegisteredDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDeviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDeviceHolder");
        return null;
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public AtomicReference<String> getSdkInstallId() {
        return this.sdkInstallId;
    }

    public final Sender getSender$IdentitySDK_release() {
        Sender sender = this.sender;
        if (sender != null) {
            return sender;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sender");
        return null;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final f2 sendCompletedEvents$IdentitySDK_release() {
        p0 p0Var = this.senderScope;
        return kotlinx.coroutines.i.c(p0Var, p0Var.getCoroutineContext(), r0.LAZY, new TelemetryEventQueue$sendCompletedEvents$1(this, null));
    }

    public final void setEventDatabase$IdentitySDK_release(TelemetryDatabase telemetryDatabase) {
        Intrinsics.checkNotNullParameter(telemetryDatabase, "<set-?>");
        this.eventDatabase = telemetryDatabase;
    }

    public final void setRegisteredDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDeviceHolder = registeredDeviceHolder;
    }

    public final void setSender$IdentitySDK_release(Sender sender) {
        Intrinsics.checkNotNullParameter(sender, "<set-?>");
        this.sender = sender;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public f2 startEvent(TelemetryEvent event, boolean finishImmediately, long endTime) {
        Intrinsics.checkNotNullParameter(event, "event");
        return kotlinx.coroutines.i.d(this.telemetryScope, (CoroutineContext) null, (r0) null, new C02761(finishImmediately, this, event, endTime, null), 3, (Object) null);
    }
}
