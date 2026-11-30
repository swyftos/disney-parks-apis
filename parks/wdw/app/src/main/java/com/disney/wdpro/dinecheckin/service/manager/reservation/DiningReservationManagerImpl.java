package com.disney.wdpro.dinecheckin.service.manager.reservation;

import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.commons.monitor.TimeExtKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.dining.DiningItem;
import gp.v;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManagerImpl;", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "dineReservationDataProvider", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "checkInApiManager", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "diningReservationWalkUpManager", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "walkUpListDataStorageManager", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "reservation", "", "userSwid", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;", "validateReservationTTL", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "", "shouldDisplayCheckInCta", "(Ljava/lang/String;)Z", "getCheckInCtaLink", "(Ljava/lang/String;)Ljava/lang/String;", "fetchWalkUpReservation", "()Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiningReservationManagerImpl implements DiningReservationManager {
    private static final int ALLOWED_TIME_IN_MINUTES = 120;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CheckInApiManager checkInApiManager;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DineReservationDataProvider dineReservationDataProvider;

    @NotNull
    private final DiningReservationWalkUpManager diningReservationWalkUpManager;

    @NotNull
    private final p facilityManager;

    @NotNull
    private final x time;

    @NotNull
    private final DineWalkUpListDataStorageManager walkUpListDataStorageManager;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$fetchWalkUpReservation$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$fetchWalkUpReservation$1", f = "DiningReservationManagerImpl.kt", i = {0, 1, 1, 2, 2, 2}, l = {85, 92, 93}, m = "invokeSuspend", n = {"userSwid", "userSwid", "cachedReservations", "userSwid", "cachedReservations", "walkUpReservationsResponse"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super DiningReservationWalkUpCard>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationManagerImpl.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
        public final Object invokeSuspend(Object obj) {
            String strA;
            List list;
            Reservation reservation;
            WalkUpReservationsResponse walkUpReservationsResponse;
            DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager;
            ArrayList<Reservation> reservations;
            WalkUpReservationsResponse walkUpReservationsResponse2;
            ArrayList<Reservation> reservations2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    strA = a.a(DiningReservationManagerImpl.this.authenticationManager);
                    DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager2 = DiningReservationManagerImpl.this.walkUpListDataStorageManager;
                    this.L$0 = strA;
                    this.label = 1;
                    obj = dineWalkUpListDataStorageManager2.readList(strA, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    strA = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        List list2 = (List) this.L$1;
                        String str = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        list = list2;
                        strA = str;
                        walkUpReservationsResponse = (WalkUpReservationsResponse) obj;
                        dineWalkUpListDataStorageManager = DiningReservationManagerImpl.this.walkUpListDataStorageManager;
                        reservations = walkUpReservationsResponse.getReservations();
                        this.L$0 = strA;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$2 = walkUpReservationsResponse;
                        this.label = 3;
                        if (dineWalkUpListDataStorageManager.writeList(reservations, strA, this) != coroutine_suspended) {
                            walkUpReservationsResponse2 = walkUpReservationsResponse;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    walkUpReservationsResponse2 = (WalkUpReservationsResponse) this.L$2;
                    strA = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                reservations2 = walkUpReservationsResponse2.getReservations();
                if (reservations2 != null && !reservations2.isEmpty()) {
                    reservation = (Reservation) CollectionsKt.first(walkUpReservationsResponse2.getReservations());
                    return DiningReservationManagerImpl.this.validateReservationTTL(reservation, strA);
                }
                return null;
                List list3 = (List) obj;
                List list4 = list3;
                if (list4 == null || list4.isEmpty()) {
                    if (list3 == null) {
                        DiningReservationWalkUpManager diningReservationWalkUpManager = DiningReservationManagerImpl.this.diningReservationWalkUpManager;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                        this.L$0 = strA;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list3);
                        this.label = 2;
                        Object walkUpReservations = diningReservationWalkUpManager.getWalkUpReservations(strA, boolBoxBoolean, this);
                        if (walkUpReservations != coroutine_suspended) {
                            list = list3;
                            obj = walkUpReservations;
                            walkUpReservationsResponse = (WalkUpReservationsResponse) obj;
                            dineWalkUpListDataStorageManager = DiningReservationManagerImpl.this.walkUpListDataStorageManager;
                            reservations = walkUpReservationsResponse.getReservations();
                            this.L$0 = strA;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$2 = walkUpReservationsResponse;
                            this.label = 3;
                            if (dineWalkUpListDataStorageManager.writeList(reservations, strA, this) != coroutine_suspended) {
                                walkUpReservationsResponse2 = walkUpReservationsResponse;
                                reservations2 = walkUpReservationsResponse2.getReservations();
                                if (reservations2 != null) {
                                    reservation = (Reservation) CollectionsKt.first(walkUpReservationsResponse2.getReservations());
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    return null;
                }
                reservation = (Reservation) CollectionsKt.first(list3);
                return DiningReservationManagerImpl.this.validateReservationTTL(reservation, strA);
            } catch (Exception unused) {
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super DiningReservationWalkUpCard> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$getCheckInCtaLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$getCheckInCtaLink$1", f = "DiningReservationManagerImpl.kt", i = {0, 0, 0}, l = {61}, m = "invokeSuspend", n = {"$this$runBlocking", "confirmationNumberWithType", "diningItem"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C00511 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ String $confirmationNumber;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ DiningReservationManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00511(String str, DiningReservationManagerImpl diningReservationManagerImpl, Continuation<? super C00511> continuation) {
            super(2, continuation);
            this.$confirmationNumber = str;
            this.this$0 = diningReservationManagerImpl;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00511 c00511 = new C00511(this.$confirmationNumber, this.this$0, continuation);
            c00511.L$0 = obj;
            return c00511;
        }

        public final Object invokeSuspend(Object obj) {
            DiningItem diningItem;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String strAddTypeDining = StringExtKt.addTypeDining(this.$confirmationNumber);
                    DiningItem diningItem2 = this.this$0.dineReservationDataProvider.retrieveReservationDiningItem(strAddTypeDining).get();
                    if (diningItem2 == null) {
                        return null;
                    }
                    CheckInApiManager checkInApiManager = this.this$0.checkInApiManager;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(strAddTypeDining);
                    this.L$2 = diningItem2;
                    this.label = 1;
                    obj = checkInApiManager.getCheckInStatus(strAddTypeDining, diningItem2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    diningItem = diningItem2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    diningItem = (DiningItem) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                boolean checkinEnabled = ((CheckInStatusResponse) obj).getCheckinDetails().getCheckinEnabled();
                x xVar = this.this$0.time;
                Date startDateTime = diningItem.getStartDateTime();
                Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
                boolean zIsWithinMinutes = TimeExtKt.isWithinMinutes(xVar, startDateTime, 15);
                if (checkinEnabled && zIsWithinMinutes) {
                    return "dining/dashboard_check_in?facilityId=" + diningItem.getFacilityId();
                }
            } catch (Exception unused) {
            }
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$shouldDisplayCheckInCta$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$shouldDisplayCheckInCta$1", f = "DiningReservationManagerImpl.kt", i = {0}, l = {44}, m = "invokeSuspend", n = {"diningItem"}, s = {"L$0"}, v = 1)
    static final class C00521 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $confirmationNumber;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00521(String str, Continuation<? super C00521> continuation) {
            super(2, continuation);
            this.$confirmationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationManagerImpl.this.new C00521(this.$confirmationNumber, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiningItem diningItem = DiningReservationManagerImpl.this.dineReservationDataProvider.retrieveReservationDiningItem(this.$confirmationNumber).get();
                    if (diningItem == null) {
                        return Boxing.boxBoolean(false);
                    }
                    CheckInApiManager checkInApiManager = DiningReservationManagerImpl.this.checkInApiManager;
                    String str = this.$confirmationNumber;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(diningItem);
                    this.label = 1;
                    obj = checkInApiManager.getCheckInStatus(str, diningItem, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(((CheckInStatusResponse) obj).getCheckinDetails().getCheckinEnabled());
            } catch (Exception unused) {
                return Boxing.boxBoolean(false);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$validateReservationTTL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl$validateReservationTTL$1", f = "DiningReservationManagerImpl.kt", i = {0}, l = {125}, m = "invokeSuspend", n = {"reservationTime"}, s = {"L$0"}, v = 1)
    static final class C00531 extends SuspendLambda implements Function2<p0, Continuation<? super DiningReservationWalkUpCard>, Object> {
        final /* synthetic */ Reservation $reservation;
        final /* synthetic */ String $userSwid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00531(Reservation reservation, String str, Continuation<? super C00531> continuation) {
            super(2, continuation);
            this.$reservation = reservation;
            this.$userSwid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningReservationManagerImpl.this.new C00531(this.$reservation, this.$userSwid, continuation);
        }

        public final Object invokeSuspend(Object obj) throws ParseException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Date date = TimeExtKt.getWalkUpReservationServiceFormatter(DiningReservationManagerImpl.this.time).parse(this.$reservation.getReservationCreationDateTime());
                if (date == null) {
                    return null;
                }
                if (TimeExtKt.isWithinMinutes(DiningReservationManagerImpl.this.time, date, DiningReservationManagerImpl.ALLOWED_TIME_IN_MINUTES)) {
                    v vVar = (v) DiningReservationManagerImpl.this.facilityManager.j(StringExtKt.addEntityType(this.$reservation.getRestaurantId(), Facility.FacilityDataType.DINING)).get();
                    if (vVar == null) {
                        return null;
                    }
                    String name = vVar.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    return new DiningReservationWalkUpCard(name, DiningReservationManagerImpl.this.copyProvider.cardReservationWaitTime(this.$reservation.getWaitTime().getRoundedWaitTime()), DiningReservationManagerImpl.this.copyProvider.cardReservationCreatedDateTime(this.$reservation.getReservationCreationDateTime()), "dining/cancel_walk_up?facilityId=" + vVar.getId() + "&confirmationNumber=" + this.$reservation.getConfirmationNumber(), DiningReservationManagerImpl.this.copyProvider.getCardCancelWalUpCta());
                }
                DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager = DiningReservationManagerImpl.this.walkUpListDataStorageManager;
                String str = this.$userSwid;
                this.L$0 = SpillingKt.nullOutSpilledVariable(date);
                this.label = 1;
                if (dineWalkUpListDataStorageManager.deleteData(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super DiningReservationWalkUpCard> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DiningReservationManagerImpl(@NotNull DineReservationDataProvider dineReservationDataProvider, @NotNull CheckInApiManager checkInApiManager, @NotNull DiningReservationWalkUpManager diningReservationWalkUpManager, @NotNull p pVar, @NotNull AuthenticationManager authenticationManager, @NotNull x xVar, @NotNull DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        Intrinsics.checkNotNullParameter(dineReservationDataProvider, "dineReservationDataProvider");
        Intrinsics.checkNotNullParameter(checkInApiManager, "checkInApiManager");
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "diningReservationWalkUpManager");
        Intrinsics.checkNotNullParameter(pVar, "facilityManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(dineWalkUpListDataStorageManager, "walkUpListDataStorageManager");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        this.dineReservationDataProvider = dineReservationDataProvider;
        this.checkInApiManager = checkInApiManager;
        this.diningReservationWalkUpManager = diningReservationWalkUpManager;
        this.facilityManager = pVar;
        this.authenticationManager = authenticationManager;
        this.time = xVar;
        this.walkUpListDataStorageManager = dineWalkUpListDataStorageManager;
        this.copyProvider = dineCheckInCopyProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DiningReservationWalkUpCard validateReservationTTL(Reservation reservation, String userSwid) {
        return (DiningReservationWalkUpCard) i.f((CoroutineContext) null, new C00531(reservation, userSwid, null), 1, (Object) null);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager
    @Nullable
    public DiningReservationWalkUpCard fetchWalkUpReservation() {
        if (this.authenticationManager.isUserAuthenticated()) {
            return (DiningReservationWalkUpCard) i.f((CoroutineContext) null, new AnonymousClass1(null), 1, (Object) null);
        }
        return null;
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager
    @Nullable
    public String getCheckInCtaLink(@NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        return (String) i.f((CoroutineContext) null, new C00511(confirmationNumber, this, null), 1, (Object) null);
    }

    @Override // com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager
    @Deprecated(message = "Method deprecated, this is going to be removed after REF stop using it", replaceWith = @ReplaceWith(expression = "getCheckInCtaLink(confirmationNumber)", imports = {}))
    public boolean shouldDisplayCheckInCta(@NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        return ((Boolean) i.f((CoroutineContext) null, new C00521(confirmationNumber, null), 1, (Object) null)).booleanValue();
    }
}
