package com.amplitude.core.platform.intercept;

import ch.qos.logback.core.joran.action.Action;
import com.amplitude.common.Logger;
import com.amplitude.core.Amplitude;
import com.amplitude.core.utilities.EventsFileStorage;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/amplitude/core/platform/intercept/IdentifyInterceptFileStorageHandler;", "Lcom/amplitude/core/platform/intercept/IdentifyInterceptStorageHandler;", "storage", "Lcom/amplitude/core/utilities/EventsFileStorage;", "logger", "Lcom/amplitude/common/Logger;", "amplitude", "Lcom/amplitude/core/Amplitude;", "(Lcom/amplitude/core/utilities/EventsFileStorage;Lcom/amplitude/common/Logger;Lcom/amplitude/core/Amplitude;)V", "clearIdentifyIntercepts", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransferIdentifyEvent", "Lcom/amplitude/core/events/BaseEvent;", "removeFile", Action.FILE_ATTRIBUTE, "", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentifyInterceptFileStorageHandler implements IdentifyInterceptStorageHandler {
    private final Amplitude amplitude;
    private final Logger logger;
    private final EventsFileStorage storage;

    /* JADX INFO: renamed from: com.amplitude.core.platform.intercept.IdentifyInterceptFileStorageHandler$clearIdentifyIntercepts$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentifyInterceptFileStorageHandler.this.clearIdentifyIntercepts(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.intercept.IdentifyInterceptFileStorageHandler$getTransferIdentifyEvent$1, reason: invalid class name and case insensitive filesystem */
    static final class C01091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01091(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentifyInterceptFileStorageHandler.this.getTransferIdentifyEvent(this);
        }
    }

    public IdentifyInterceptFileStorageHandler(@NotNull EventsFileStorage eventsFileStorage, @NotNull Logger logger, @NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(eventsFileStorage, "storage");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        this.storage = eventsFileStorage;
        this.logger = logger;
        this.amplitude = amplitude;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[Catch: Exception -> 0x0041, TryCatch #2 {Exception -> 0x0041, blocks: (B:13:0x003d, B:38:0x009b, B:40:0x00a3, B:35:0x0086, B:41:0x00ad, B:43:0x00bc, B:45:0x00c8, B:54:0x00fc, B:56:0x0104, B:57:0x0107), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad A[Catch: Exception -> 0x0041, TryCatch #2 {Exception -> 0x0041, blocks: (B:13:0x003d, B:38:0x009b, B:40:0x00a3, B:35:0x0086, B:41:0x00ad, B:43:0x00bc, B:45:0x00c8, B:54:0x00fc, B:56:0x0104, B:57:0x0107), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc A[Catch: Exception -> 0x0041, TryCatch #2 {Exception -> 0x0041, blocks: (B:13:0x003d, B:38:0x009b, B:40:0x00a3, B:35:0x0086, B:41:0x00ad, B:43:0x00bc, B:45:0x00c8, B:54:0x00fc, B:56:0x0104, B:57:0x0107), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8 A[Catch: Exception -> 0x0041, TRY_LEAVE, TryCatch #2 {Exception -> 0x0041, blocks: (B:13:0x003d, B:38:0x009b, B:40:0x00a3, B:35:0x0086, B:41:0x00ad, B:43:0x00bc, B:45:0x00c8, B:54:0x00fc, B:56:0x0104, B:57:0x0107), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7 A[Catch: Exception -> 0x00e2, TryCatch #1 {Exception -> 0x00e2, blocks: (B:46:0x00cf, B:48:0x00d7, B:52:0x00e6), top: B:71:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x0104 A[Catch: Exception -> 0x0041, TryCatch #2 {Exception -> 0x0041, blocks: (B:13:0x003d, B:38:0x009b, B:40:0x00a3, B:35:0x0086, B:41:0x00ad, B:43:0x00bc, B:45:0x00c8, B:54:0x00fc, B:56:0x0104, B:57:0x0107), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0098 -> B:38:0x009b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.amplitude.core.platform.intercept.IdentifyInterceptStorageHandler
    @org.jetbrains.annotations.Nullable
    public java.lang.Object getTransferIdentifyEvent(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.amplitude.core.events.BaseEvent> r14) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amplitude.core.platform.intercept.IdentifyInterceptFileStorageHandler.getTransferIdentifyEvent(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amplitude.core.platform.intercept.IdentifyInterceptStorageHandler
    @Nullable
    public Object clearIdentifyIntercepts(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                EventsFileStorage eventsFileStorage = this.storage;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                if (eventsFileStorage.rollover(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (IdentifyInterceptFileStorageHandler) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List<Object> eventsContent = this.storage.readEventsContent();
            if (eventsContent.isEmpty()) {
                return Unit.INSTANCE;
            }
            for (Object obj2 : eventsContent) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                this.removeFile((String) obj2);
            }
            return Unit.INSTANCE;
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null) {
                this.logger.warn("Event storage file not found: " + message);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.intercept.IdentifyInterceptFileStorageHandler$removeFile$1, reason: invalid class name and case insensitive filesystem */
    static final class C01101 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $file;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01101(String str, Continuation continuation) {
            super(2, continuation);
            this.$file = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return IdentifyInterceptFileStorageHandler.this.new C01101(this.$file, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                IdentifyInterceptFileStorageHandler.this.storage.removeFile(this.$file);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void removeFile(String file) {
        BuildersKt.launch$default(this.amplitude.getAmplitudeScope(), this.amplitude.getStorageIODispatcher(), (CoroutineStart) null, new C01101(file, null), 2, (Object) null);
    }
}
