package com.disney.wdpro.dinecheckin.service.manager;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.CancelWalkUpReservationResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u0014J.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u00020\u001d2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001e\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManagerImpl;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "walkUpApiClient", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClient;", "checkInApiClient", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClient;Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;)V", "getWaitTimeForLocation", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWalkUpReservations", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", CheckInServiceConstantsKt.PROPERTY_SWID, "activeOnly", "", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelWalkUpReservation", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/CancelWalkUpReservationResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "requesterId", "checkInFlowEntryPoint", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addWalkUp", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "request", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiningReservationWalkUpManagerImpl implements DiningReservationWalkUpManager {
    public static final int $stable = 0;

    @NotNull
    private final CheckInApiClient checkInApiClient;

    @NotNull
    private final WalkUpApiClient walkUpApiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$addWalkUp$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$addWalkUp$2", f = "DiningReservationWalkUpManagerImpl.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super AddWalkUpResponse>, Object> {
        final /* synthetic */ SubmitCheckInRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SubmitCheckInRequest submitCheckInRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = submitCheckInRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationWalkUpManagerImpl.this.new AnonymousClass2(this.$request, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WalkUpApiClient walkUpApiClient = DiningReservationWalkUpManagerImpl.this.walkUpApiClient;
                SubmitCheckInRequest submitCheckInRequest = this.$request;
                this.label = 1;
                obj = walkUpApiClient.addWalkUpReservation(submitCheckInRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (AddWalkUpResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super AddWalkUpResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$cancelWalkUpReservation$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/CancelWalkUpReservationResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/walkup/model/CancelWalkUpReservationResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$cancelWalkUpReservation$2", f = "DiningReservationWalkUpManagerImpl.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00362 extends SuspendLambda implements Function2<p0, Continuation<? super CancelWalkUpReservationResponse>, Object> {
        final /* synthetic */ CheckInFlowEntryPoint $checkInFlowEntryPoint;
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $requesterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00362(String str, String str2, String str3, CheckInFlowEntryPoint checkInFlowEntryPoint, Continuation<? super C00362> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$confirmationNumber = str2;
            this.$requesterId = str3;
            this.$checkInFlowEntryPoint = checkInFlowEntryPoint;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationWalkUpManagerImpl.this.new C00362(this.$facilityId, this.$confirmationNumber, this.$requesterId, this.$checkInFlowEntryPoint, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WalkUpApiClient walkUpApiClient = DiningReservationWalkUpManagerImpl.this.walkUpApiClient;
                String str = this.$facilityId;
                String str2 = this.$confirmationNumber;
                String str3 = this.$requesterId;
                CheckInFlowEntryPoint checkInFlowEntryPoint = this.$checkInFlowEntryPoint;
                this.label = 1;
                obj = walkUpApiClient.cancelWalkUpReservation(str, str2, str3, checkInFlowEntryPoint, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (CancelWalkUpReservationResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super CancelWalkUpReservationResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$getLocationSettings$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$getLocationSettings$2", f = "DiningReservationWalkUpManagerImpl.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00372 extends SuspendLambda implements Function2<p0, Continuation<? super LocationSettingsResponse>, Object> {
        final /* synthetic */ boolean $checkForAffiliation;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00372(String str, boolean z, Continuation<? super C00372> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$checkForAffiliation = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationWalkUpManagerImpl.this.new C00372(this.$facilityId, this.$checkForAffiliation, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInApiClient checkInApiClient = DiningReservationWalkUpManagerImpl.this.checkInApiClient;
                String str = this.$facilityId;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(this.$checkForAffiliation);
                this.label = 1;
                obj = checkInApiClient.getLocationSettings(str, boolBoxBoolean, boolBoxBoolean2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (LocationSettingsResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super LocationSettingsResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$getWaitTimeForLocation$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$getWaitTimeForLocation$2", f = "DiningReservationWalkUpManagerImpl.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00382 extends SuspendLambda implements Function2<p0, Continuation<? super WaitTimesResponse>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ Integer $partySize;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00382(String str, Integer num, Continuation<? super C00382> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$partySize = num;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationWalkUpManagerImpl.this.new C00382(this.$facilityId, this.$partySize, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WalkUpApiClient walkUpApiClient = DiningReservationWalkUpManagerImpl.this.walkUpApiClient;
                String str = this.$facilityId;
                Integer num = this.$partySize;
                this.label = 1;
                obj = walkUpApiClient.getWaitTimes(str, num, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (WaitTimesResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super WaitTimesResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$getWalkUpReservations$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl$getWalkUpReservations$2", f = "DiningReservationWalkUpManagerImpl.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00392 extends SuspendLambda implements Function2<p0, Continuation<? super WalkUpReservationsResponse>, Object> {
        final /* synthetic */ Boolean $activeOnly;
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00392(String str, Boolean bool, Continuation<? super C00392> continuation) {
            super(2, continuation);
            this.$swid = str;
            this.$activeOnly = bool;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationWalkUpManagerImpl.this.new C00392(this.$swid, this.$activeOnly, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WalkUpApiClient walkUpApiClient = DiningReservationWalkUpManagerImpl.this.walkUpApiClient;
                String str = this.$swid;
                Boolean bool = this.$activeOnly;
                this.label = 1;
                obj = walkUpApiClient.getWalkUpReservations(str, bool, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (WalkUpReservationsResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super WalkUpReservationsResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DiningReservationWalkUpManagerImpl(@NotNull WalkUpApiClient walkUpApiClient, @NotNull CheckInApiClient checkInApiClient) {
        Intrinsics.checkNotNullParameter(walkUpApiClient, "walkUpApiClient");
        Intrinsics.checkNotNullParameter(checkInApiClient, "checkInApiClient");
        this.walkUpApiClient = walkUpApiClient;
        this.checkInApiClient = checkInApiClient;
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager
    @Nullable
    public Object addWalkUp(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super AddWalkUpResponse> continuation) {
        return i.g(g1.b(), new AnonymousClass2(submitCheckInRequest, null), continuation);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager
    @Nullable
    public Object cancelWalkUpReservation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @NotNull Continuation<? super CancelWalkUpReservationResponse> continuation) {
        return i.g(g1.b(), new C00362(str, str2, str3, checkInFlowEntryPoint, null), continuation);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager
    @Nullable
    public Object getLocationSettings(@Nullable String str, boolean z, @NotNull Continuation<? super LocationSettingsResponse> continuation) {
        return i.g(g1.b(), new C00372(str, z, null), continuation);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager
    @Nullable
    public Object getWaitTimeForLocation(@NotNull String str, @Nullable Integer num, @NotNull Continuation<? super WaitTimesResponse> continuation) {
        return i.g(g1.b(), new C00382(str, num, null), continuation);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager
    @Nullable
    public Object getWalkUpReservations(@NotNull String str, @Nullable Boolean bool, @NotNull Continuation<? super WalkUpReservationsResponse> continuation) {
        return i.g(g1.b(), new C00392(str, bool, null), continuation);
    }
}
