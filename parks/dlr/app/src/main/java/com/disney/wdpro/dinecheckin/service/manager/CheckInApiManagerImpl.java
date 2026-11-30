package com.disney.wdpro.dinecheckin.service.manager;

import com.disney.wdpro.commons.monitor.TimeExtKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInResponse;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManagerImpl;", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;", "checkInApiClient", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;Lcom/disney/wdpro/commons/x;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "getCheckInStatus", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "getLocationSettings", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "getReservationDetails", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "request", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInResponse;", "submitCheckIn", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;", "Lcom/disney/wdpro/commons/x;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInApiManagerImpl implements CheckInApiManager {
    public static final int $stable = 8;

    @NotNull
    private final CheckInApiClient checkInApiClient;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$getCheckInStatus$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$getCheckInStatus$2", f = "CheckInApiManagerImpl.kt", i = {0}, l = {33}, m = "invokeSuspend", n = {"reservationDateTime"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super CheckInStatusResponse>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ DiningItem $diningItem;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DiningItem diningItem, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$diningItem = diningItem;
            this.$confirmationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInApiManagerImpl.this.new AnonymousClass2(this.$diningItem, this.$confirmationNumber, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    str = TimeExtKt.getCheckInStatusDateTimeFormatter(CheckInApiManagerImpl.this.time).format(this.$diningItem.getStartDateTime());
                } catch (Error unused) {
                    str = null;
                }
                CheckInApiClient checkInApiClient = CheckInApiManagerImpl.this.checkInApiClient;
                String str2 = this.$confirmationNumber;
                String facilityId = this.$diningItem.getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                obj = checkInApiClient.getCheckInStatus(str2, facilityId, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (CheckInStatusResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super CheckInStatusResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$getLocationSettings$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$getLocationSettings$2", f = "CheckInApiManagerImpl.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00332 extends SuspendLambda implements Function2<p0, Continuation<? super LocationSettingsResponse>, Object> {
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00332(String str, Continuation<? super C00332> continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInApiManagerImpl.this.new C00332(this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInApiClient checkInApiClient = CheckInApiManagerImpl.this.checkInApiClient;
                String str = this.$facilityId;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                obj = CheckInApiClient.getLocationSettings$default(checkInApiClient, str, boolBoxBoolean, null, this, 4, null);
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

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$getReservationDetails$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$getReservationDetails$2", f = "CheckInApiManagerImpl.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00342 extends SuspendLambda implements Function2<p0, Continuation<? super SearchDiningReservationResponse>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00342(String str, String str2, Continuation<? super C00342> continuation) {
            super(2, continuation);
            this.$confirmationNumber = str;
            this.$facilityId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInApiManagerImpl.this.new C00342(this.$confirmationNumber, this.$facilityId, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInApiClient checkInApiClient = CheckInApiManagerImpl.this.checkInApiClient;
                String str = this.$confirmationNumber;
                String str2 = this.$facilityId;
                this.label = 1;
                obj = checkInApiClient.searchDiningReservation(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (SearchDiningReservationResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super SearchDiningReservationResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$submitCheckIn$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl$submitCheckIn$2", f = "CheckInApiManagerImpl.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00352 extends SuspendLambda implements Function2<p0, Continuation<? super SubmitCheckInResponse>, Object> {
        final /* synthetic */ SubmitCheckInRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00352(SubmitCheckInRequest submitCheckInRequest, Continuation<? super C00352> continuation) {
            super(2, continuation);
            this.$request = submitCheckInRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInApiManagerImpl.this.new C00352(this.$request, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInApiClient checkInApiClient = CheckInApiManagerImpl.this.checkInApiClient;
                SubmitCheckInRequest submitCheckInRequest = this.$request;
                this.label = 1;
                obj = checkInApiClient.submitCheckIn(submitCheckInRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (SubmitCheckInResponse) obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super SubmitCheckInResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CheckInApiManagerImpl(@NotNull CheckInApiClient checkInApiClient, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(checkInApiClient, "checkInApiClient");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.checkInApiClient = checkInApiClient;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager
    @Nullable
    public Object getCheckInStatus(@NotNull String str, @NotNull DiningItem diningItem, @NotNull Continuation<? super CheckInStatusResponse> continuation) {
        return i.g(g1.b(), new AnonymousClass2(diningItem, str, null), continuation);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager
    @Nullable
    public Object getLocationSettings(@Nullable String str, @NotNull Continuation<? super LocationSettingsResponse> continuation) {
        return i.g(g1.b(), new C00332(str, null), continuation);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager
    @Nullable
    public Object getReservationDetails(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super SearchDiningReservationResponse> continuation) {
        return i.g(g1.b(), new C00342(str, str2, null), continuation);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager
    @Nullable
    public Object submitCheckIn(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super SubmitCheckInResponse> continuation) {
        return i.g(g1.b(), new C00352(submitCheckInRequest, null), continuation);
    }
}
