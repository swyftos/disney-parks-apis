package com.amplitude.core.platform.intercept;

import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.common.Logger;
import com.amplitude.core.Amplitude;
import com.amplitude.core.Configuration;
import com.amplitude.core.Constants;
import com.amplitude.core.Storage;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.events.IdentifyOperation;
import com.amplitude.core.platform.plugins.AmplitudeDestination;
import com.amplitude.core.utilities.LoggerExtensionsKt;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0011\u0010\u0015\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\u001c\u0010\"\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\u0019\u0010(\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\b\u0010)\u001a\u00020*H\u0002J\u0011\u0010+\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, d2 = {"Lcom/amplitude/core/platform/intercept/IdentifyInterceptor;", "", "storage", "Lcom/amplitude/core/Storage;", "amplitude", "Lcom/amplitude/core/Amplitude;", "logger", "Lcom/amplitude/common/Logger;", "configuration", "Lcom/amplitude/core/Configuration;", "plugin", "Lcom/amplitude/core/platform/plugins/AmplitudeDestination;", "(Lcom/amplitude/core/Storage;Lcom/amplitude/core/Amplitude;Lcom/amplitude/common/Logger;Lcom/amplitude/core/Configuration;Lcom/amplitude/core/platform/plugins/AmplitudeDestination;)V", "deviceId", "", "identifySet", "Ljava/util/concurrent/atomic/AtomicBoolean;", "storageHandler", "Lcom/amplitude/core/platform/intercept/IdentifyInterceptStorageHandler;", "transferScheduled", "userId", "clearIdentifyIntercepts", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransferIdentifyEvent", "Lcom/amplitude/core/events/BaseEvent;", "intercept", DatabaseConstants.EVENT_FIELD, "(Lcom/amplitude/core/events/BaseEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isActionOnly", "", "action", "Lcom/amplitude/core/events/IdentifyOperation;", "isClearAll", "isIdUpdated", DatabaseConstants.ID_FIELD, "updateId", "isIdentityUpdated", "isSetGroups", "isSetOnly", "saveIdentifyProperties", "scheduleTransfer", "Lkotlinx/coroutines/Job;", "transferInterceptedIdentify", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IdentifyInterceptor {
    private final Amplitude amplitude;
    private final Configuration configuration;
    private String deviceId;
    private final AtomicBoolean identifySet;
    private final Logger logger;
    private final AmplitudeDestination plugin;
    private final Storage storage;
    private final IdentifyInterceptStorageHandler storageHandler;
    private AtomicBoolean transferScheduled;
    private String userId;

    /* JADX INFO: renamed from: com.amplitude.core.platform.intercept.IdentifyInterceptor$intercept$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentifyInterceptor.this.intercept(null, this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.intercept.IdentifyInterceptor$saveIdentifyProperties$1, reason: invalid class name and case insensitive filesystem */
    static final class C01111 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01111(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentifyInterceptor.this.saveIdentifyProperties(null, this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.intercept.IdentifyInterceptor$transferInterceptedIdentify$1, reason: invalid class name and case insensitive filesystem */
    static final class C01131 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01131(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentifyInterceptor.this.transferInterceptedIdentify(this);
        }
    }

    public IdentifyInterceptor(@NotNull Storage storage, @NotNull Amplitude amplitude, @NotNull Logger logger, @NotNull Configuration configuration, @NotNull AmplitudeDestination amplitudeDestination) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(amplitudeDestination, "plugin");
        this.storage = storage;
        this.amplitude = amplitude;
        this.logger = logger;
        this.configuration = configuration;
        this.plugin = amplitudeDestination;
        this.transferScheduled = new AtomicBoolean(false);
        this.identifySet = new AtomicBoolean(false);
        this.storageHandler = IdentifyInterceptStorageHandler.INSTANCE.getIdentifyInterceptStorageHandler(storage, logger, amplitude);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object intercept(@NotNull BaseEvent baseEvent, @NotNull Continuation<? super BaseEvent> continuation) {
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
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.storageHandler == null) {
                return baseEvent;
            }
            if (isIdentityUpdated(baseEvent)) {
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = baseEvent;
                anonymousClass1.label = 1;
                if (transferInterceptedIdentify(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 == 1) {
                baseEvent = (BaseEvent) anonymousClass1.L$1;
                this = (IdentifyInterceptor) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        BaseEvent baseEvent2 = (BaseEvent) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj);
                        return baseEvent2;
                    }
                    if (i2 == 4) {
                        BaseEvent baseEvent3 = (BaseEvent) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj);
                        return baseEvent3;
                    }
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    BaseEvent baseEvent4 = (BaseEvent) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    return baseEvent4;
                }
                this = (IdentifyInterceptor) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.scheduleTransfer();
            return null;
        }
        String eventType = baseEvent.getEventType();
        if (Intrinsics.areEqual(eventType, Constants.IDENTIFY_EVENT)) {
            if (this.isSetOnly(baseEvent) && !this.isSetGroups(baseEvent)) {
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                if (this.saveIdentifyProperties(baseEvent, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.scheduleTransfer();
                return null;
            }
            if (this.isClearAll(baseEvent)) {
                anonymousClass1.L$0 = baseEvent;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                return this.clearIdentifyIntercepts(anonymousClass1) == coroutine_suspended ? coroutine_suspended : baseEvent;
            }
            anonymousClass1.L$0 = baseEvent;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 4;
            return this.transferInterceptedIdentify(anonymousClass1) == coroutine_suspended ? coroutine_suspended : baseEvent;
        }
        if (Intrinsics.areEqual(eventType, Constants.GROUP_IDENTIFY_EVENT)) {
            return baseEvent;
        }
        anonymousClass1.L$0 = baseEvent;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 5;
        return this.transferInterceptedIdentify(anonymousClass1) == coroutine_suspended ? coroutine_suspended : baseEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearIdentifyIntercepts(Continuation continuation) {
        IdentifyInterceptStorageHandler identifyInterceptStorageHandler = this.storageHandler;
        Intrinsics.checkNotNull(identifyInterceptStorageHandler);
        Object objClearIdentifyIntercepts = identifyInterceptStorageHandler.clearIdentifyIntercepts(continuation);
        return objClearIdentifyIntercepts == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClearIdentifyIntercepts : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object transferInterceptedIdentify(@NotNull Continuation<? super Unit> continuation) {
        C01131 c01131;
        if (continuation instanceof C01131) {
            c01131 = (C01131) continuation;
            int i = c01131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01131.label = i - Integer.MIN_VALUE;
            } else {
                c01131 = new C01131(continuation);
            }
        } else {
            c01131 = new C01131(continuation);
        }
        Object transferIdentifyEvent = c01131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(transferIdentifyEvent);
            c01131.L$0 = this;
            c01131.label = 1;
            transferIdentifyEvent = getTransferIdentifyEvent(c01131);
            if (transferIdentifyEvent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (IdentifyInterceptor) c01131.L$0;
            ResultKt.throwOnFailure(transferIdentifyEvent);
        }
        BaseEvent baseEvent = (BaseEvent) transferIdentifyEvent;
        if (baseEvent != null) {
            this.plugin.enqueuePipeline(baseEvent);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getTransferIdentifyEvent(Continuation continuation) {
        IdentifyInterceptStorageHandler identifyInterceptStorageHandler = this.storageHandler;
        Intrinsics.checkNotNull(identifyInterceptStorageHandler);
        return identifyInterceptStorageHandler.getTransferIdentifyEvent(continuation);
    }

    /* JADX INFO: renamed from: com.amplitude.core.platform.intercept.IdentifyInterceptor$scheduleTransfer$1, reason: invalid class name and case insensitive filesystem */
    static final class C01121 extends SuspendLambda implements Function2 {
        int label;

        C01121(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return IdentifyInterceptor.this.new C01121(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                IdentifyInterceptor.this.transferScheduled.getAndSet(false);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (!IdentifyInterceptor.this.transferScheduled.get()) {
                IdentifyInterceptor.this.transferScheduled.getAndSet(true);
                long identifyBatchIntervalMillis = IdentifyInterceptor.this.configuration.getIdentifyBatchIntervalMillis();
                this.label = 1;
                if (DelayKt.delay(identifyBatchIntervalMillis, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
            IdentifyInterceptor identifyInterceptor = IdentifyInterceptor.this;
            this.label = 2;
            if (identifyInterceptor.transferInterceptedIdentify(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            IdentifyInterceptor.this.transferScheduled.getAndSet(false);
            return Unit.INSTANCE;
        }
    }

    private final Job scheduleTransfer() {
        return BuildersKt.launch$default(this.amplitude.getAmplitudeScope(), this.amplitude.getStorageIODispatcher(), (CoroutineStart) null, new C01121(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object saveIdentifyProperties(BaseEvent baseEvent, Continuation continuation) {
        C01111 c01111;
        if (continuation instanceof C01111) {
            c01111 = (C01111) continuation;
            int i = c01111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01111.label = i - Integer.MIN_VALUE;
            } else {
                c01111 = new C01111(continuation);
            }
        } else {
            c01111 = new C01111(continuation);
        }
        Object obj = c01111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01111.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Storage storage = this.storage;
                c01111.L$0 = this;
                c01111.label = 1;
                Object objWriteEvent = storage.writeEvent(baseEvent, c01111);
                this = objWriteEvent;
                if (objWriteEvent == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                IdentifyInterceptor identifyInterceptor = (IdentifyInterceptor) c01111.L$0;
                ResultKt.throwOnFailure(obj);
                this = identifyInterceptor;
            }
        } catch (Exception e) {
            LoggerExtensionsKt.logWithStackTrace(e, this.logger, "Error when intercepting identifies");
        }
        return Unit.INSTANCE;
    }

    private final boolean isClearAll(BaseEvent event) {
        return isActionOnly(event, IdentifyOperation.CLEAR_ALL);
    }

    private final boolean isSetOnly(BaseEvent event) {
        return isActionOnly(event, IdentifyOperation.SET);
    }

    private final boolean isActionOnly(BaseEvent event, IdentifyOperation action) {
        Map<String, Object> userProperties = event.getUserProperties();
        return userProperties != null && userProperties.size() == 1 && userProperties.containsKey(action.getOperationType());
    }

    private final boolean isSetGroups(BaseEvent event) {
        if (event.getGroups() != null) {
            Map<String, Object> groups = event.getGroups();
            Intrinsics.checkNotNull(groups);
            if (!groups.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final boolean isIdentityUpdated(BaseEvent event) {
        boolean z;
        if (!this.identifySet.getAndSet(true)) {
            this.userId = event.getUserId();
            this.deviceId = event.getDeviceId();
            return true;
        }
        if (isIdUpdated(this.userId, event.getUserId())) {
            this.userId = event.getUserId();
            z = true;
        } else {
            z = false;
        }
        if (!isIdUpdated(this.deviceId, event.getDeviceId())) {
            return z;
        }
        this.deviceId = event.getDeviceId();
        return true;
    }

    private final boolean isIdUpdated(String id, String updateId) {
        if (id == null && updateId == null) {
            return false;
        }
        return id == null || updateId == null || !Intrinsics.areEqual(id, updateId);
    }
}
