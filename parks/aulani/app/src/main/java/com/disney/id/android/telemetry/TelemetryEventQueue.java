package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.httpclient.HttpStatus;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: TelemetryEventQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 `2\u00020\u0001:\u0001`B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J.\u00108\u001a\u00020/2\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u000105H\u0016J\u0018\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020:H\u0082@¢\u0006\u0002\u0010CJ \u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020A2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0016J\u0016\u0010J\u001a\u00020K2\u0006\u0010E\u001a\u00020AH\u0082@¢\u0006\u0002\u0010LJ>\u0010M\u001a\u00020/2\u0006\u0010B\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u0001052\u0006\u0010N\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0016J(\u0010O\u001a\u00020A2\u0006\u0010P\u001a\u00020A2\b\b\u0002\u0010N\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0082@¢\u0006\u0002\u0010QJ\u001a\u0010R\u001a\u0004\u0018\u0001052\u0006\u0010P\u001a\u00020A2\u0006\u0010N\u001a\u00020GH\u0002J\f\u0010S\u001a\u00020A*\u00020AH\u0002J\u0016\u0010T\u001a\u00020/2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020A0VH\u0002J\u0010\u0010W\u001a\u00020A2\u0006\u0010E\u001a\u00020AH\u0002J\r\u0010X\u001a\u00020/H\u0000¢\u0006\u0002\bYJ\u001e\u0010Z\u001a\u00020K2\u0006\u0010E\u001a\u00020A2\u0006\u0010[\u001a\u00020\\H\u0082@¢\u0006\u0002\u0010]J\u0016\u0010^\u001a\u00020K2\u0006\u0010E\u001a\u00020AH\u0082@¢\u0006\u0002\u0010LJ\b\u0010_\u001a\u00020KH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010504X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006a"}, d2 = {"Lcom/disney/id/android/telemetry/TelemetryEventQueue;", "Lcom/disney/id/android/telemetry/EventQueue;", "telemetryScope", "Lkotlinx/coroutines/CoroutineScope;", "senderScope", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineScope;)V", "sender", "Lcom/disney/id/android/telemetry/Sender;", "getSender$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Sender;", "setSender$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Sender;)V", "eventDatabase", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "getEventDatabase$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "setEventDatabase$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release$annotations", "()V", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "telemetryQueue", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/Job;", "telemetryObserver", "senderQueue", "senderObserver", "sdkInstallId", "Ljava/util/concurrent/atomic/AtomicReference;", "", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "appendEventCodes", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, "Lcom/disney/id/android/error/TelemetryErrorCategory;", NewRelicUtils.CODE_KEY, "Lcom/disney/id/android/error/TelemetryErrorCode;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "getEvent", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "eventKey", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startEvent", "event", "finishImmediately", "", "endTime", "", "insertEvent", "", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishEvent", "disableThrottle", "finishedEventInfo", "telemetryEvent", "(Lcom/disney/id/android/telemetry/TelemetryEvent;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "determineThrottleLevel", "lastChanceDataCheck", "sendOldEvents", "events", "", "finishedEventInfoOldEvent", "sendCompletedEvents", "sendCompletedEvents$IdentitySDK_release", "handleSendResult", "result", "Lcom/disney/id/android/telemetry/Sender$SenderResponse;", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lcom/disney/id/android/telemetry/Sender$SenderResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEvent", "close", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TelemetryEventQueue implements EventQueue {
    private static final int INVALID_TIMESTAMP_VALUE = -1;
    private static final long OLD_EVENTS_RETENTION_DAYS = 7;
    private static final String TAG = "TelemetryEventQueue";

    @Inject
    public TelemetryDatabase eventDatabase;

    @Inject
    public RegisteredDeviceHolder registeredDeviceHolder;
    private final AtomicReference<String> sdkInstallId;

    @Inject
    public Sender sender;
    private final Job senderObserver;
    private MutableSharedFlow<Job> senderQueue;
    private final CoroutineScope senderScope;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;
    private final Job telemetryObserver;
    private MutableSharedFlow<Job> telemetryQueue;
    private final CoroutineScope telemetryScope;

    @Inject
    public LocalStorage unsecureStorage;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$finishedEventInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue", f = "TelemetryEventQueue.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {173}, m = "finishedEventInfo", n = {"telemetryEvent", "throttleLevel", "it", "disableThrottle", "endTime", "processTime", "$i$a$-also-TelemetryEventQueue$finishedEventInfo$2"}, s = {"L$0", "L$1", "L$3", "Z$0", "J$0", "J$1", "I$0"})
    static final class C01261 extends ContinuationImpl {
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

        C01261(Continuation<? super C01261> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TelemetryEventQueue.this.finishedEventInfo(null, false, 0L, (Continuation) this);
        }
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    public TelemetryEventQueue(CoroutineScope coroutineScope, CoroutineScope coroutineScope2) {
        Intrinsics.checkNotNullParameter(coroutineScope, "telemetryScope");
        Intrinsics.checkNotNullParameter(coroutineScope2, "senderScope");
        this.telemetryScope = coroutineScope;
        this.senderScope = coroutineScope2;
        this.telemetryQueue = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this.senderQueue = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this.sdkInstallId = new AtomicReference<>(null);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        List list = (List) BuildersKt.runBlocking(coroutineScope2.getCoroutineContext(), new TelemetryEventQueue$events$1(this, null));
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "old event count: " + list.size(), null, null, 12, null);
        this.senderObserver = BuildersKt.launch$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(list, null), 3, (Object) null);
        this.telemetryObserver = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
    }

    public final Sender getSender$IdentitySDK_release() {
        Sender sender = this.sender;
        if (sender != null) {
            return sender;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sender");
        return null;
    }

    public final void setSender$IdentitySDK_release(Sender sender) {
        Intrinsics.checkNotNullParameter(sender, "<set-?>");
        this.sender = sender;
    }

    public final TelemetryDatabase getEventDatabase$IdentitySDK_release() {
        TelemetryDatabase telemetryDatabase = this.eventDatabase;
        if (telemetryDatabase != null) {
            return telemetryDatabase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventDatabase");
        return null;
    }

    public final void setEventDatabase$IdentitySDK_release(TelemetryDatabase telemetryDatabase) {
        Intrinsics.checkNotNullParameter(telemetryDatabase, "<set-?>");
        this.eventDatabase = telemetryDatabase;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    public final RegisteredDeviceHolder getRegisteredDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDeviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDeviceHolder");
        return null;
    }

    public final void setRegisteredDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDeviceHolder = registeredDeviceHolder;
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public AtomicReference<String> getSdkInstallId() {
        return this.sdkInstallId;
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$1", f = "TelemetryEventQueue.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new AnonymousClass1(continuation);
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
                SharedFlow sharedFlowAsSharedFlow = FlowKt.asSharedFlow(TelemetryEventQueue.this.senderQueue);
                final TelemetryEventQueue telemetryEventQueue = TelemetryEventQueue.this;
                this.label = 1;
                if (sharedFlowAsSharedFlow.collect(new FlowCollector() { // from class: com.disney.id.android.telemetry.TelemetryEventQueue.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Job) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Job job, Continuation<? super Unit> continuation) {
                        Stumper.i$default(telemetryEventQueue.getStumper$IdentitySDK_release(), TelemetryEventQueue.TAG, "Sender event received", null, null, 12, null);
                        job.start();
                        Object objJoin = job.join(continuation);
                        return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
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

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$2, reason: invalid class name */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$2", f = "TelemetryEventQueue.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TelemetryEventQueue.this.senderQueue.emit(TelemetryEventQueue.this.sendOldEvents(this.$events), (Continuation) this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$3, reason: invalid class name */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$3", f = "TelemetryEventQueue.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new AnonymousClass3(continuation);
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
                SharedFlow sharedFlowAsSharedFlow = FlowKt.asSharedFlow(TelemetryEventQueue.this.telemetryQueue);
                final TelemetryEventQueue telemetryEventQueue = TelemetryEventQueue.this;
                this.label = 1;
                if (sharedFlowAsSharedFlow.collect(new FlowCollector() { // from class: com.disney.id.android.telemetry.TelemetryEventQueue.3.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Job) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Job job, Continuation<? super Unit> continuation) {
                        Stumper.i$default(telemetryEventQueue.getStumper$IdentitySDK_release(), TelemetryEventQueue.TAG, "Telemetry event received", null, null, 12, null);
                        job.start();
                        Object objJoin = job.join(continuation);
                        return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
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

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$appendEventCodes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$appendEventCodes$1", f = "TelemetryEventQueue.kt", i = {0}, l = {114}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class C01241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryErrorCategory $errorCategory;
        final /* synthetic */ TelemetryErrorCode $errorCode;
        final /* synthetic */ String $info;
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01241(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, Continuation<? super C01241> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
            this.$errorCategory = telemetryErrorCategory;
            this.$errorCode = telemetryErrorCode;
            this.$info = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new C01241(this.$telemetryEventKey, this.$errorCategory, this.$errorCode, this.$info, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job jobLaunch = BuildersKt.launch(TelemetryEventQueue.this.telemetryScope, TelemetryEventQueue.this.telemetryScope.getCoroutineContext(), CoroutineStart.LAZY, new TelemetryEventQueue$appendEventCodes$1$job$1(TelemetryEventQueue.this, this.$telemetryEventKey, this.$errorCategory, this.$errorCode, this.$info, null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(jobLaunch);
                this.label = 1;
                if (TelemetryEventQueue.this.telemetryQueue.emit(jobLaunch, (Continuation) this) == coroutine_suspended) {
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
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public Job appendEventCodes(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info) {
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        return BuildersKt.launch$default(this.telemetryScope, (CoroutineContext) null, (CoroutineStart) null, new C01241(telemetryEventKey, errorCategory, errorCode, info, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getEvent(TelemetryEventKey telemetryEventKey, Continuation<? super TelemetryEvent> continuation) {
        return getEventDatabase$IdentitySDK_release().telemetryDao().getEvent(telemetryEventKey.getId(), continuation);
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$startEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$startEvent$1", f = "TelemetryEventQueue.kt", i = {1, 1}, l = {123, 134}, m = "invokeSuspend", n = {"startEvent", "job"}, s = {"L$0", "L$1"})
    static final class C01281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $endTime;
        final /* synthetic */ TelemetryEvent $event;
        final /* synthetic */ boolean $finishImmediately;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ TelemetryEventQueue this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01281(boolean z, TelemetryEventQueue telemetryEventQueue, TelemetryEvent telemetryEvent, long j, Continuation<? super C01281> continuation) {
            super(2, continuation);
            this.$finishImmediately = z;
            this.this$0 = telemetryEventQueue;
            this.$event = telemetryEvent;
            this.$endTime = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01281(this.$finishImmediately, this.this$0, this.$event, this.$endTime, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r13 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0084, code lost:
        
            if (r12.this$0.telemetryQueue.emit(r1, (kotlin.coroutines.Continuation) r12) == r0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            TelemetryEvent telemetryEvent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$finishImmediately) {
                    this.label = 1;
                    obj = TelemetryEventQueue.finishedEventInfo$default(this.this$0, this.$event, false, this.$endTime, (Continuation) this, 2, null);
                } else {
                    telemetryEvent = this.$event;
                    Job jobLaunch = BuildersKt.launch(this.this$0.telemetryScope, this.this$0.telemetryScope.getCoroutineContext(), CoroutineStart.LAZY, new TelemetryEventQueue$startEvent$1$job$1(this.this$0, telemetryEvent, this.$finishImmediately, null));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(jobLaunch);
                    this.label = 2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            telemetryEvent = (TelemetryEvent) obj;
            Job jobLaunch2 = BuildersKt.launch(this.this$0.telemetryScope, this.this$0.telemetryScope.getCoroutineContext(), CoroutineStart.LAZY, new TelemetryEventQueue$startEvent$1$job$1(this.this$0, telemetryEvent, this.$finishImmediately, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            this.L$1 = SpillingKt.nullOutSpilledVariable(jobLaunch2);
            this.label = 2;
        }
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public Job startEvent(TelemetryEvent event, boolean finishImmediately, long endTime) {
        Intrinsics.checkNotNullParameter(event, "event");
        return BuildersKt.launch$default(this.telemetryScope, (CoroutineContext) null, (CoroutineStart) null, new C01281(finishImmediately, this, event, endTime, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object insertEvent(TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation) {
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "start event insert", null, null, 12, null);
        Object objInsert = getEventDatabase$IdentitySDK_release().telemetryDao().insert(telemetryEvent, continuation);
        return objInsert == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsert : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$finishEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$finishEvent$1", f = "TelemetryEventQueue.kt", i = {0}, l = {159}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class C01251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $disableThrottle;
        final /* synthetic */ long $endTime;
        final /* synthetic */ TelemetryErrorCategory $errorCategory;
        final /* synthetic */ TelemetryErrorCode $errorCode;
        final /* synthetic */ TelemetryEventKey $eventKey;
        final /* synthetic */ String $info;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01251(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, boolean z, long j, Continuation<? super C01251> continuation) {
            super(2, continuation);
            this.$eventKey = telemetryEventKey;
            this.$errorCategory = telemetryErrorCategory;
            this.$errorCode = telemetryErrorCode;
            this.$info = str;
            this.$disableThrottle = z;
            this.$endTime = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryEventQueue.this.new C01251(this.$eventKey, this.$errorCategory, this.$errorCode, this.$info, this.$disableThrottle, this.$endTime, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job jobLaunch = BuildersKt.launch(TelemetryEventQueue.this.telemetryScope, TelemetryEventQueue.this.telemetryScope.getCoroutineContext(), CoroutineStart.LAZY, new TelemetryEventQueue$finishEvent$1$job$1(TelemetryEventQueue.this, this.$eventKey, this.$errorCategory, this.$errorCode, this.$info, this.$disableThrottle, this.$endTime, null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(jobLaunch);
                this.label = 1;
                if (TelemetryEventQueue.this.telemetryQueue.emit(jobLaunch, (Continuation) this) == coroutine_suspended) {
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
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public Job finishEvent(TelemetryEventKey eventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info, boolean disableThrottle, long endTime) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        return BuildersKt.launch$default(this.telemetryScope, (CoroutineContext) null, (CoroutineStart) null, new C01251(eventKey, errorCategory, errorCode, info, disableThrottle, endTime, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object finishedEventInfo(TelemetryEvent telemetryEvent, boolean z, long j, Continuation<? super TelemetryEvent> continuation) {
        C01261 c01261;
        if (continuation instanceof C01261) {
            c01261 = (C01261) continuation;
            if ((c01261.label & Integer.MIN_VALUE) != 0) {
                c01261.label -= Integer.MIN_VALUE;
            } else {
                c01261 = new C01261(continuation);
            }
        } else {
            c01261 = new C01261(continuation);
        }
        Object obj = c01261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01261.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c01261.I$0;
            long j2 = c01261.J$1;
            long j3 = c01261.J$0;
            boolean z2 = c01261.Z$0;
            TelemetryEvent telemetryEvent2 = (TelemetryEvent) c01261.L$2;
            ResultKt.throwOnFailure(obj);
            return telemetryEvent2;
        }
        ResultKt.throwOnFailure(obj);
        String timestamp = telemetryEvent.getTimestamp();
        long jMax = Math.max(j - (timestamp != null ? Long.parseLong(timestamp) : 0L), -1L);
        String strDetermineThrottleLevel = determineThrottleLevel(telemetryEvent, z);
        TelemetryEvent telemetryEventCopy$default = TelemetryEvent.copy$default(lastChanceDataCheck(telemetryEvent), null, false, null, null, null, null, null, null, null, null, null, String.valueOf(j), null, null, null, null, null, String.valueOf(jMax), null, null, null, strDetermineThrottleLevel, null, null, true, null, null, null, 249427967, null);
        c01261.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
        c01261.L$1 = SpillingKt.nullOutSpilledVariable(strDetermineThrottleLevel);
        c01261.L$2 = telemetryEventCopy$default;
        c01261.L$3 = SpillingKt.nullOutSpilledVariable(telemetryEventCopy$default);
        c01261.Z$0 = z;
        c01261.J$0 = j;
        c01261.J$1 = jMax;
        c01261.I$0 = 0;
        c01261.label = 1;
        return insertEvent(telemetryEventCopy$default, c01261) == coroutine_suspended ? coroutine_suspended : telemetryEventCopy$default;
    }

    static /* synthetic */ Object finishedEventInfo$default(TelemetryEventQueue telemetryEventQueue, TelemetryEvent telemetryEvent, boolean z, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return telemetryEventQueue.finishedEventInfo(telemetryEvent, z, j, continuation);
    }

    private final String determineThrottleLevel(TelemetryEvent telemetryEvent, boolean disableThrottle) {
        String errorCategory;
        String throttleLevel = telemetryEvent.getThrottleLevel();
        return (disableThrottle || !((errorCategory = telemetryEvent.getErrorCategory()) == null || StringsKt.isBlank(errorCategory))) ? "overridden(was " + throttleLevel + ")" : throttleLevel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TelemetryEvent lastChanceDataCheck(TelemetryEvent telemetryEvent) {
        String detectedCountry;
        String str;
        String sdkInstallId = telemetryEvent.getSdkInstallId();
        String str2 = (sdkInstallId != null || (str = getSdkInstallId().get()) == null) ? sdkInstallId : str;
        String detectedCountry2 = telemetryEvent.getDetectedCountry();
        String str3 = (detectedCountry2 != null || (detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry()) == null) ? detectedCountry2 : detectedCountry;
        String deviceId = telemetryEvent.getDeviceId();
        if (deviceId == null) {
            RegisteredDevice registeredDevice = getRegisteredDeviceHolder$IdentitySDK_release().get();
            deviceId = registeredDevice != null ? registeredDevice.getDeviceId() : null;
        }
        String str4 = deviceId;
        String browser = telemetryEvent.getBrowser();
        String str5 = browser;
        if (str5 == null || StringsKt.isBlank(str5)) {
            browser = (String) getUnsecureStorage$IdentitySDK_release().getOptional(IdentityTelemetry.BROWSER_AGENT_KEY, null, String.class, null);
        }
        return TelemetryEvent.copy$default(telemetryEvent, null, false, browser, null, null, null, null, str3, str4, null, null, null, null, null, null, null, null, null, str2, null, null, null, null, null, false, null, null, null, 268172923, null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.TelemetryEventQueue$sendOldEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TelemetryEventQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$sendOldEvents$1", f = "TelemetryEventQueue.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3}, l = {219, HttpStatus.SC_SEE_OTHER, 219, 220}, m = "invokeSuspend", n = {"event", "times$iv", "delay$iv", "$i$f$withSenderRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withSenderRetry$default-TelemetryEventQueue$sendOldEvents$1$result$1", "event", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withSenderRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "event", "times$iv", "delay$iv", "$i$f$withSenderRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withSenderRetry$default-TelemetryEventQueue$sendOldEvents$1$result$1", "event", "result"}, s = {"L$1", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$1", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$1", "L$2"})
    static final class C01271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<TelemetryEvent> $events;
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ TelemetryEventQueue this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01271(List<TelemetryEvent> list, TelemetryEventQueue telemetryEventQueue, Continuation<? super C01271> continuation) {
            super(2, continuation);
            this.$events = list;
            this.this$0 = telemetryEventQueue;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01271(this.$events, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:24:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:27:0x0114  */
        /* JADX WARN: Code duplicated, block: B:29:0x0120  */
        /* JADX WARN: Code duplicated, block: B:31:0x0165  */
        /* JADX WARN: Code duplicated, block: B:32:0x0168  */
        /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0173 -> B:19:0x00c9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x01d8 -> B:16:0x00b1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 478
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.telemetry.TelemetryEventQueue.C01271.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Job sendOldEvents(List<TelemetryEvent> events) {
        CoroutineScope coroutineScope = this.senderScope;
        return BuildersKt.launch(coroutineScope, coroutineScope.getCoroutineContext(), CoroutineStart.LAZY, new C01271(events, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TelemetryEvent finishedEventInfoOldEvent(TelemetryEvent event) {
        return TelemetryEvent.copy$default(lastChanceDataCheck(!event.getEventCompleted() ? TelemetryEvent.copy$default(TelemetryEvent.updateEvent$default(event, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE.getDescription(), TelemetryErrorCode.ERROR_CODE_EVENT_NOT_CLOSED.getDescription(), null, 4, null), null, false, null, null, null, null, null, null, null, null, null, "-1", null, null, null, null, null, "-1", null, null, null, null, null, null, false, null, null, null, 268302335, null) : event), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, determineThrottleLevel(event, false), null, null, false, null, null, null, 266338303, null);
    }

    public final Job sendCompletedEvents$IdentitySDK_release() {
        CoroutineScope coroutineScope = this.senderScope;
        return BuildersKt.launch(coroutineScope, coroutineScope.getCoroutineContext(), CoroutineStart.LAZY, new TelemetryEventQueue$sendCompletedEvents$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object handleSendResult(TelemetryEvent telemetryEvent, Sender.SenderResponse senderResponse, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        if (senderResponse instanceof Sender.SenderResponse.Success) {
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Success sending event " + telemetryEvent.getEventId() + " (" + telemetryEvent.getActionName() + ")", null, null, 12, null);
            Object objDeleteEvent = deleteEvent(telemetryEvent, continuation);
            return objDeleteEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteEvent : Unit.INSTANCE;
        }
        if (!(senderResponse instanceof Sender.SenderResponse.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Failure sending event " + telemetryEvent.getEventId() + " (" + telemetryEvent.getActionName() + ")", null, null, 12, null);
        long time = new Date().getTime();
        String timestamp = telemetryEvent.getTimestamp();
        if (time - (timestamp != null ? Long.parseLong(timestamp) : 0L) >= TimeUnit.DAYS.toMillis(OLD_EVENTS_RETENTION_DAYS)) {
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Deleting event " + telemetryEvent.getEventId() + " (retention limit: 7 days)", null, null, 12, null);
            Object objDeleteEvent2 = deleteEvent(telemetryEvent, continuation);
            return objDeleteEvent2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteEvent2 : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteEvent(TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation) {
        Object objDelete = getEventDatabase$IdentitySDK_release().telemetryDao().delete(telemetryEvent, continuation);
        return objDelete == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelete : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.EventQueue
    public void close() {
        getEventDatabase$IdentitySDK_release().close();
        CoroutineScopeKt.cancel$default(this.telemetryScope, (CancellationException) null, 1, (Object) null);
        CoroutineScopeKt.cancel$default(this.senderScope, (CancellationException) null, 1, (Object) null);
    }
}
