package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.manager.event.GetLinkedGuestsEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.GetPositionsEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.GetQueuesEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.JoinQueueEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.LeaveQueueEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.UpdateAnonymousPartySizeEvent;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.LeaveQueueData;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetQueuesResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponse;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ.\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\nJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ$\u0010 \u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u001e\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManagerImpl;", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "api", "Lcom/disney/wdpro/virtualqueue/service/VirtualQueueServiceApi;", "vqRegions", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/VirtualQueueServiceApi;Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;)V", "getAllQueues", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetQueuesEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedGuests", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetLinkedGuestsEvent;", VirtualQueueConstants.QUEUE_ID_PARAM, "", "applyPlanningPartyFilter", "", "requestType", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;", "includeTripParty", "(Ljava/lang/String;ZLcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPositions", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;", "joinAnonymousQueue", "Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;", "guestCount", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinQueue", "guestIds", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", LeaveQueueData.KEY, "Lcom/disney/wdpro/virtualqueue/core/manager/event/LeaveQueueEvent;", "updateAnonymousPartySize", "Lcom/disney/wdpro/virtualqueue/core/manager/event/UpdateAnonymousPartySizeEvent;", AnonymousPartySizeAdapter.PARTY_SIZE, "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueManagerImpl implements VirtualQueueManager {
    public static final int $stable = 8;
    private final VirtualQueueServiceApi api;
    private final VirtualQueueRegions vqRegions;

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$getAllQueues$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetQueuesEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/virtualqueue/core/manager/event/GetQueuesEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$getAllQueues$2", f = "VirtualQueueManagerImpl.kt", i = {0}, l = {26}, m = "invokeSuspend", n = {"event"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super GetQueuesEvent>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueManagerImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            GetQueuesEvent getQueuesEvent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GetQueuesEvent getQueuesEvent2 = new GetQueuesEvent();
                VirtualQueueRegions virtualQueueRegions = VirtualQueueManagerImpl.this.vqRegions;
                this.L$0 = getQueuesEvent2;
                this.label = 1;
                if (virtualQueueRegions.getRegions(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                getQueuesEvent = getQueuesEvent2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                getQueuesEvent = (GetQueuesEvent) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                f0<GetQueuesResponse> queues = VirtualQueueManagerImpl.this.api.getQueues();
                getQueuesEvent.setHeaders(queues.b());
                if (queues.d() == 200) {
                    getQueuesEvent.setResult(queues.c());
                    return getQueuesEvent;
                }
                getQueuesEvent.setResult(false);
                return getQueuesEvent;
            } catch (Throwable unused) {
                getQueuesEvent.setResult(false);
                return getQueuesEvent;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super GetQueuesEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$getLinkedGuests$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetLinkedGuestsEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/virtualqueue/core/manager/event/GetLinkedGuestsEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$getLinkedGuests$2", f = "VirtualQueueManagerImpl.kt", i = {0}, l = {49}, m = "invokeSuspend", n = {"event"}, s = {"L$0"}, v = 1)
    static final class C01292 extends SuspendLambda implements Function2<p0, Continuation<? super GetLinkedGuestsEvent>, Object> {
        final /* synthetic */ boolean $applyPlanningPartyFilter;
        final /* synthetic */ boolean $includeTripParty;
        final /* synthetic */ String $queueId;
        final /* synthetic */ GetLinkedGuestsRequestType $requestType;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01292(String str, boolean z, GetLinkedGuestsRequestType getLinkedGuestsRequestType, boolean z2, Continuation<? super C01292> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$applyPlanningPartyFilter = z;
            this.$requestType = getLinkedGuestsRequestType;
            this.$includeTripParty = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueManagerImpl.this.new C01292(this.$queueId, this.$applyPlanningPartyFilter, this.$requestType, this.$includeTripParty, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            GetLinkedGuestsEvent getLinkedGuestsEvent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GetLinkedGuestsEvent getLinkedGuestsEvent2 = new GetLinkedGuestsEvent();
                VirtualQueueRegions virtualQueueRegions = VirtualQueueManagerImpl.this.vqRegions;
                this.L$0 = getLinkedGuestsEvent2;
                this.label = 1;
                if (virtualQueueRegions.getRegions(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                getLinkedGuestsEvent = getLinkedGuestsEvent2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                getLinkedGuestsEvent = (GetLinkedGuestsEvent) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                f0<GetLinkedGuestsResponse> linkedGuests = VirtualQueueManagerImpl.this.api.getLinkedGuests(this.$queueId, this.$applyPlanningPartyFilter, this.$requestType, this.$includeTripParty);
                getLinkedGuestsEvent.setHeaders(linkedGuests.b());
                if (linkedGuests.d() == 200) {
                    getLinkedGuestsEvent.setResult(linkedGuests.c());
                    return getLinkedGuestsEvent;
                }
                getLinkedGuestsEvent.setResult(false);
                return getLinkedGuestsEvent;
            } catch (Throwable unused) {
                getLinkedGuestsEvent.setResult(false);
                return getLinkedGuestsEvent;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super GetLinkedGuestsEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$getPositions$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$getPositions$2", f = "VirtualQueueManagerImpl.kt", i = {0}, l = {70}, m = "invokeSuspend", n = {"event"}, s = {"L$0"}, v = 1)
    static final class C01302 extends SuspendLambda implements Function2<p0, Continuation<? super GetPositionsEvent>, Object> {
        Object L$0;
        int label;

        C01302(Continuation<? super C01302> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueManagerImpl.this.new C01302(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            GetPositionsEvent getPositionsEvent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GetPositionsEvent getPositionsEvent2 = new GetPositionsEvent();
                VirtualQueueRegions virtualQueueRegions = VirtualQueueManagerImpl.this.vqRegions;
                this.L$0 = getPositionsEvent2;
                this.label = 1;
                if (virtualQueueRegions.getRegions(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                getPositionsEvent = getPositionsEvent2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                getPositionsEvent = (GetPositionsEvent) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                f0<GetPositionsResponse> positions = VirtualQueueManagerImpl.this.api.getPositions();
                getPositionsEvent.setHeaders(positions.b());
                if (positions.d() == 200) {
                    getPositionsEvent.setResult(positions.c());
                    return getPositionsEvent;
                }
                getPositionsEvent.setResult(false);
                return getPositionsEvent;
            } catch (Throwable unused) {
                getPositionsEvent.setResult(false);
                return getPositionsEvent;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super GetPositionsEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$joinAnonymousQueue$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$joinAnonymousQueue$2", f = "VirtualQueueManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01312 extends SuspendLambda implements Function2<p0, Continuation<? super JoinQueueEvent>, Object> {
        final /* synthetic */ int $guestCount;
        final /* synthetic */ String $queueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01312(String str, int i, Continuation<? super C01312> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$guestCount = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueManagerImpl.this.new C01312(this.$queueId, this.$guestCount, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JoinQueueEvent joinQueueEvent = new JoinQueueEvent();
            try {
                f0<GetPositionsResponse> f0VarJoinAnonymousQueue = VirtualQueueManagerImpl.this.api.joinAnonymousQueue(this.$queueId, this.$guestCount);
                if (f0VarJoinAnonymousQueue.d() == 200) {
                    joinQueueEvent.setSuccessResponse((GetPositionsResponse) f0VarJoinAnonymousQueue.c());
                    return joinQueueEvent;
                }
            } catch (i0 e) {
                JoinQueueErrorResponse joinQueueErrorResponse = (JoinQueueErrorResponse) e.b();
                joinQueueErrorResponse.setHttpStatus(e.c());
                joinQueueEvent.setErrorResponse(joinQueueErrorResponse);
            } catch (Throwable unused) {
                joinQueueEvent.setErrorResponse(new JoinQueueErrorResponse(null, null, null, null, null, null, null, 0, 255, null));
            }
            return joinQueueEvent;
        }

        public final Object invoke(p0 p0Var, Continuation<? super JoinQueueEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$joinQueue$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$joinQueue$2", f = "VirtualQueueManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01322 extends SuspendLambda implements Function2<p0, Continuation<? super JoinQueueEvent>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $queueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01322(String str, List<String> list, Continuation<? super C01322> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueManagerImpl.this.new C01322(this.$queueId, this.$guestIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JoinQueueEvent joinQueueEvent = new JoinQueueEvent();
            try {
                f0<GetPositionsResponse> f0VarJoinQueue = VirtualQueueManagerImpl.this.api.joinQueue(this.$queueId, this.$guestIds);
                if (f0VarJoinQueue.d() == 200) {
                    joinQueueEvent.setSuccessResponse((GetPositionsResponse) f0VarJoinQueue.c());
                    return joinQueueEvent;
                }
            } catch (i0 e) {
                JoinQueueErrorResponse joinQueueErrorResponse = (JoinQueueErrorResponse) e.b();
                joinQueueErrorResponse.setHttpStatus(e.c());
                joinQueueEvent.setErrorResponse(joinQueueErrorResponse);
            } catch (Throwable unused) {
                joinQueueEvent.setErrorResponse(new JoinQueueErrorResponse(null, null, null, null, null, null, null, 0, 255, null));
            }
            return joinQueueEvent;
        }

        public final Object invoke(p0 p0Var, Continuation<? super JoinQueueEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$leaveQueue$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/LeaveQueueEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/virtualqueue/core/manager/event/LeaveQueueEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$leaveQueue$2", f = "VirtualQueueManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01332 extends SuspendLambda implements Function2<p0, Continuation<? super LeaveQueueEvent>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $queueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01332(String str, List<String> list, Continuation<? super C01332> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueManagerImpl.this.new C01332(this.$queueId, this.$guestIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LeaveQueueEvent leaveQueueEvent = new LeaveQueueEvent();
            try {
                int iD = VirtualQueueManagerImpl.this.api.leaveQueue(this.$queueId, this.$guestIds).d();
                if (iD == 200 || iD == 204) {
                    leaveQueueEvent.setResult(true);
                    return leaveQueueEvent;
                }
                leaveQueueEvent.setResult(false);
                return leaveQueueEvent;
            } catch (Exception unused) {
                leaveQueueEvent.setResult(false);
                return leaveQueueEvent;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super LeaveQueueEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$updateAnonymousPartySize$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/UpdateAnonymousPartySizeEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/virtualqueue/core/manager/event/UpdateAnonymousPartySizeEvent;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManagerImpl$updateAnonymousPartySize$2", f = "VirtualQueueManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01342 extends SuspendLambda implements Function2<p0, Continuation<? super UpdateAnonymousPartySizeEvent>, Object> {
        final /* synthetic */ int $partySize;
        final /* synthetic */ String $queueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01342(String str, int i, Continuation<? super C01342> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$partySize = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueManagerImpl.this.new C01342(this.$queueId, this.$partySize, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpdateAnonymousPartySizeEvent updateAnonymousPartySizeEvent = new UpdateAnonymousPartySizeEvent();
            try {
                int iD = VirtualQueueManagerImpl.this.api.updateAnonymousPartySize(this.$queueId, this.$partySize).d();
                if (iD == 200 || iD == 204) {
                    updateAnonymousPartySizeEvent.setResult(true);
                    return updateAnonymousPartySizeEvent;
                }
                updateAnonymousPartySizeEvent.setResult(false);
                return updateAnonymousPartySizeEvent;
            } catch (Exception unused) {
                updateAnonymousPartySizeEvent.setResult(false);
                return updateAnonymousPartySizeEvent;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super UpdateAnonymousPartySizeEvent> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public VirtualQueueManagerImpl(VirtualQueueServiceApi virtualQueueServiceApi, VirtualQueueRegions virtualQueueRegions) {
        Intrinsics.checkNotNullParameter(virtualQueueServiceApi, "api");
        Intrinsics.checkNotNullParameter(virtualQueueRegions, "vqRegions");
        this.api = virtualQueueServiceApi;
        this.vqRegions = virtualQueueRegions;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager
    public Object getAllQueues(Continuation<? super GetQueuesEvent> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager
    public Object getLinkedGuests(String str, boolean z, GetLinkedGuestsRequestType getLinkedGuestsRequestType, boolean z2, Continuation<? super GetLinkedGuestsEvent> continuation) {
        return i.g(g1.b(), new C01292(str, z, getLinkedGuestsRequestType, z2, null), continuation);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager
    public Object getPositions(Continuation<? super GetPositionsEvent> continuation) {
        return i.g(g1.b(), new C01302(null), continuation);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager
    public Object joinAnonymousQueue(String str, int i, Continuation<? super JoinQueueEvent> continuation) {
        return i.g(g1.b(), new C01312(str, i, null), continuation);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager
    public Object joinQueue(String str, List<String> list, Continuation<? super JoinQueueEvent> continuation) {
        return i.g(g1.b(), new C01322(str, list, null), continuation);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager
    public Object leaveQueue(String str, List<String> list, Continuation<? super LeaveQueueEvent> continuation) {
        return i.g(g1.b(), new C01332(str, list, null), continuation);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager
    public Object updateAnonymousPartySize(String str, int i, Continuation<? super UpdateAnonymousPartySizeEvent> continuation) {
        return i.g(g1.b(), new C01342(str, i, null), continuation);
    }
}
