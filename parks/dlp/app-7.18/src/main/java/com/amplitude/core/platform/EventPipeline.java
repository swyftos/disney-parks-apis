package com.amplitude.core.platform;

import ch.qos.logback.core.joran.action.Action;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.Amplitude;
import com.amplitude.core.Storage;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.utilities.http.HttpClient;
import com.amplitude.core.utilities.http.HttpClientInterface;
import com.amplitude.core.utilities.http.ResponseHandler;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 D2\u00020\u0001:\u0001DB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u00106\u001a\u000207J\b\u00108\u001a\u00020\u0014H\u0002J\b\u00109\u001a\u00020\u000eH\u0002J\u000e\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<J\b\u0010=\u001a\u000207H\u0002J\b\u0010>\u001a\u00020?H\u0002J\u0006\u0010@\u001a\u000207J\u0006\u0010A\u001a\u000207J\b\u0010B\u001a\u00020?H\u0002J\b\u0010C\u001a\u00020?H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\nR\u001e\u0010'\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\nR\u0014\u0010)\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020302X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020502X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/amplitude/core/platform/EventPipeline;", "", "amplitude", "Lcom/amplitude/core/Amplitude;", "(Lcom/amplitude/core/Amplitude;)V", "eventCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "exceededRetries", "", "getExceededRetries", "()Z", "setExceededRetries", "(Z)V", "flushInterval", "", "getFlushInterval", "()J", "setFlushInterval", "(J)V", "flushQueueSize", "", "getFlushQueueSize", "()I", "setFlushQueueSize", "(I)V", "flushSizeDivider", "getFlushSizeDivider", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setFlushSizeDivider", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "httpClient", "Lcom/amplitude/core/utilities/http/HttpClientInterface;", "responseHandler", "Lcom/amplitude/core/utilities/http/ResponseHandler;", "getResponseHandler", "()Lcom/amplitude/core/utilities/http/ResponseHandler;", "<set-?>", "running", "getRunning", "scheduled", "getScheduled", Action.SCOPE_ATTRIBUTE, "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "storage", "Lcom/amplitude/core/Storage;", "getStorage", "()Lcom/amplitude/core/Storage;", "uploadChannel", "Lkotlinx/coroutines/channels/Channel;", "", "writeChannel", "Lcom/amplitude/core/platform/WriteQueueMessage;", "flush", "", "getFlushCount", "getFlushIntervalInMillis", "put", DatabaseConstants.EVENT_FIELD, "Lcom/amplitude/core/events/BaseEvent;", "registerShutdownHook", "schedule", "Lkotlinx/coroutines/Job;", "start", "stop", "upload", "write", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventPipeline.kt\ncom/amplitude/core/platform/EventPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
public final class EventPipeline {

    @NotNull
    public static final String UPLOAD_SIG = "#!upload";
    private final Amplitude amplitude;
    private final AtomicInteger eventCount;
    private boolean exceededRetries;
    private long flushInterval;
    private int flushQueueSize;
    private AtomicInteger flushSizeDivider;
    private final HttpClientInterface httpClient;
    private final ResponseHandler responseHandler;
    private boolean running;
    private boolean scheduled;
    private final Channel uploadChannel;
    private final Channel writeChannel;

    public EventPipeline(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        this.amplitude = amplitude;
        this.eventCount = new AtomicInteger(0);
        HttpClientInterface httpClient = amplitude.getConfiguration().getHttpClient();
        this.httpClient = httpClient == null ? new HttpClient(amplitude.getConfiguration()) : httpClient;
        this.flushInterval = amplitude.getConfiguration().getFlushIntervalMillis();
        this.flushQueueSize = amplitude.getConfiguration().getFlushQueueSize();
        this.flushSizeDivider = new AtomicInteger(1);
        this.running = false;
        this.scheduled = false;
        this.writeChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.uploadChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        registerShutdownHook();
        this.responseHandler = getStorage().getResponseHandler(this, amplitude.getConfiguration(), getScope(), amplitude.getRetryDispatcher());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Storage getStorage() {
        return this.amplitude.getStorage();
    }

    private final CoroutineScope getScope() {
        return this.amplitude.getAmplitudeScope();
    }

    public final long getFlushInterval() {
        return this.flushInterval;
    }

    public final void setFlushInterval(long j) {
        this.flushInterval = j;
    }

    public final int getFlushQueueSize() {
        return this.flushQueueSize;
    }

    public final void setFlushQueueSize(int i) {
        this.flushQueueSize = i;
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final boolean getScheduled() {
        return this.scheduled;
    }

    @NotNull
    public final AtomicInteger getFlushSizeDivider() {
        return this.flushSizeDivider;
    }

    public final void setFlushSizeDivider(@NotNull AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.flushSizeDivider = atomicInteger;
    }

    public final boolean getExceededRetries() {
        return this.exceededRetries;
    }

    public final void setExceededRetries(boolean z) {
        this.exceededRetries = z;
    }

    @NotNull
    public final ResponseHandler getResponseHandler() {
        return this.responseHandler;
    }

    public final void put(@NotNull BaseEvent event) {
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        event.setAttempts$core(event.getAttempts() + 1);
        this.writeChannel.trySend-JP2dKIU(new WriteQueueMessage(WriteQueueMessageType.EVENT, event));
    }

    public final void flush() {
        this.writeChannel.trySend-JP2dKIU(new WriteQueueMessage(WriteQueueMessageType.FLUSH, null));
    }

    public final void start() {
        this.running = true;
        write();
        upload();
    }

    public final void stop() {
        ReceiveChannel.DefaultImpls.cancel$default(this.uploadChannel, (CancellationException) null, 1, (Object) null);
        ReceiveChannel.DefaultImpls.cancel$default(this.writeChannel, (CancellationException) null, 1, (Object) null);
        this.running = false;
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.EventPipeline$write$1, reason: invalid class name and case insensitive filesystem */
    static final class C01081 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        C01081(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return EventPipeline.this.new C01081(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x005d  */
        /* JADX WARN: Code duplicated, block: B:24:0x005f  */
        /* JADX WARN: Code duplicated, block: B:26:0x0062  */
        /* JADX WARN: Code duplicated, block: B:30:0x007e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:38:0x00bc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0066 -> B:31:0x007f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007c -> B:31:0x007f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0081 -> B:31:0x007f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amplitude.core.platform.EventPipeline.C01081.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Job write() {
        return BuildersKt.launch$default(getScope(), this.amplitude.getStorageIODispatcher(), (CoroutineStart) null, new C01081(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.EventPipeline$upload$1, reason: invalid class name and case insensitive filesystem */
    static final class C01071 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        C01071(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return EventPipeline.this.new C01071(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006d A[Catch: all -> 0x0029, PHI: r1 r8 r15
  0x006d: PHI (r1v6 kotlinx.coroutines.channels.ChannelIterator) = (r1v1 kotlinx.coroutines.channels.ChannelIterator), (r1v7 kotlinx.coroutines.channels.ChannelIterator) binds: [B:25:0x0069, B:37:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x006d: PHI (r8v6 kotlinx.coroutines.channels.ReceiveChannel) = (r8v1 kotlinx.coroutines.channels.ReceiveChannel), (r8v7 kotlinx.coroutines.channels.ReceiveChannel) binds: [B:25:0x0069, B:37:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x006d: PHI (r15v21 com.amplitude.core.platform.EventPipeline) = (r15v3 com.amplitude.core.platform.EventPipeline), (r15v23 com.amplitude.core.platform.EventPipeline) binds: [B:25:0x0069, B:37:0x00c0] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x00e3, B:36:0x00bc, B:26:0x006d, B:30:0x0083, B:32:0x008b, B:35:0x00ad, B:38:0x00c2, B:39:0x00c6, B:53:0x0112, B:54:0x0120, B:56:0x0126, B:46:0x00ec, B:19:0x0049, B:22:0x005a, B:25:0x0069), top: B:64:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:28:0x007f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x0080  */
        /* JADX WARN: Code duplicated, block: B:32:0x008b A[Catch: all -> 0x0029, TryCatch #4 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x00e3, B:36:0x00bc, B:26:0x006d, B:30:0x0083, B:32:0x008b, B:35:0x00ad, B:38:0x00c2, B:39:0x00c6, B:53:0x0112, B:54:0x0120, B:56:0x0126, B:46:0x00ec, B:19:0x0049, B:22:0x005a, B:25:0x0069), top: B:64:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x00ad A[Catch: all -> 0x0029, TryCatch #4 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x00e3, B:36:0x00bc, B:26:0x006d, B:30:0x0083, B:32:0x008b, B:35:0x00ad, B:38:0x00c2, B:39:0x00c6, B:53:0x0112, B:54:0x0120, B:56:0x0126, B:46:0x00ec, B:19:0x0049, B:22:0x005a, B:25:0x0069), top: B:64:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00c2 A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #4 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x00e3, B:36:0x00bc, B:26:0x006d, B:30:0x0083, B:32:0x008b, B:35:0x00ad, B:38:0x00c2, B:39:0x00c6, B:53:0x0112, B:54:0x0120, B:56:0x0126, B:46:0x00ec, B:19:0x0049, B:22:0x005a, B:25:0x0069), top: B:64:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00dc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00dd -> B:43:0x00e3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0124 -> B:48:0x0108). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0126 -> B:48:0x0108). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 335
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amplitude.core.platform.EventPipeline.C01071.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Job upload() {
        return BuildersKt.launch$default(getScope(), this.amplitude.getNetworkIODispatcher(), (CoroutineStart) null, new C01071(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getFlushCount() {
        Integer numValueOf = Integer.valueOf(this.flushQueueSize / this.flushSizeDivider.get());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getFlushIntervalInMillis, reason: from getter */
    public final long getFlushInterval() {
        return this.flushInterval;
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.EventPipeline$schedule$1, reason: invalid class name and case insensitive filesystem */
    static final class C01061 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        C01061(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            C01061 c01061 = EventPipeline.this.new C01061(continuation);
            c01061.L$0 = obj;
            return c01061;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (CoroutineScopeKt.isActive((CoroutineScope) this.L$0) && EventPipeline.this.getRunning() && !EventPipeline.this.getScheduled() && !EventPipeline.this.getExceededRetries()) {
                    EventPipeline.this.scheduled = true;
                    long flushInterval = EventPipeline.this.getFlushInterval();
                    this.label = 1;
                    if (DelayKt.delay(flushInterval, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EventPipeline.this.flush();
            EventPipeline.this.scheduled = false;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Job schedule() {
        return BuildersKt.launch$default(getScope(), this.amplitude.getStorageIODispatcher(), (CoroutineStart) null, new C01061(null), 2, (Object) null);
    }

    private final void registerShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread() { // from class: com.amplitude.core.platform.EventPipeline.registerShutdownHook.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                EventPipeline.this.stop();
            }
        });
    }
}
