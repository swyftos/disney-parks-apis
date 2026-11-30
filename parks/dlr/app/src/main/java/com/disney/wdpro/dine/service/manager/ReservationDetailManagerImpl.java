package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.mvvm.common.model.ProfileExtensionsKt;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningReservationDetails;
import java.util.Calendar;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b&\u0010\"J\u0012\u0010)\u001a\u0004\u0018\u00010(H\u0096@¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/ReservationDetailManagerImpl;", "Lcom/disney/wdpro/dine/service/manager/ReservationDetailManager;", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "dineFacilityManager", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineBookingManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "", "finderItemId", "Lro/x;", "getFinderItem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facilityId", "", "isFacilityPrepaid", "(Ljava/lang/String;)Z", "facilityName", "mealPeriodId", "Ljava/util/Calendar;", "calendarDateTime", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/dine/service/manager/FinderItemMealPeriodResponse;", "getFinderItemAndMealPeriod", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;)Ljava/util/concurrent/Future;", "confirmationNumber", "Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;", "getReservationDetails", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager$FetchReservationDetailsCancelEvent;", "cancelReservation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/service/model/Profile;", "retrieveProfileInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailManagerImpl.kt\ncom/disney/wdpro/dine/service/manager/ReservationDetailManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class ReservationDetailManagerImpl implements ReservationDetailManager {

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineFacilityManager dineFacilityManager;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n syncFacilityManager;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl$getFinderItem$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl", f = "ReservationDetailManagerImpl.kt", i = {0, 0}, l = {31}, m = "getFinderItem", n = {"finderItemId", "result"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReservationDetailManagerImpl.this.getFinderItem(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl$getFinderItem$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl$getFinderItem$2", f = "ReservationDetailManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $finderItemId;
        final /* synthetic */ Ref.ObjectRef<x> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Ref.ObjectRef<x> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$finderItemId = str;
            this.$result = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationDetailManagerImpl.this.new AnonymousClass2(this.$finderItemId, this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.facilityui.manager.n.d dVarN = ReservationDetailManagerImpl.this.syncFacilityManager.n(this.$finderItemId);
            if (dVarN.isSuccess()) {
                this.$result.element = dVarN.getPayload();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl$retrieveProfileInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl", f = "ReservationDetailManagerImpl.kt", i = {0}, l = {102}, m = "retrieveProfileInfo", n = {"result"}, s = {"L$0"}, v = 1)
    static final class C01971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01971(Continuation<? super C01971> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReservationDetailManagerImpl.this.retrieveProfileInfo(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl$retrieveProfileInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dine.service.manager.ReservationDetailManagerImpl$retrieveProfileInfo$2", f = "ReservationDetailManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01982 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Profile> $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01982(Ref.ObjectRef<Profile> objectRef, Continuation<? super C01982> continuation) {
            super(2, continuation);
            this.$result = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReservationDetailManagerImpl.this.new C01982(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ReservationDetailManagerImpl.this.authenticationManager.isUserAuthenticated()) {
                this.$result.element = ProfileExtensionsKt.getProfile(ReservationDetailManagerImpl.this.profileManager);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ReservationDetailManagerImpl(@Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull DineFacilityManager dineFacilityManager, @NotNull DineBookingManager dineBookingManager, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(nVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(dineFacilityManager, "dineFacilityManager");
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        this.syncFacilityManager = nVar;
        this.dineFacilityManager = dineFacilityManager;
        this.dineBookingManager = dineBookingManager;
        this.authenticationManager = fVar;
        this.profileManager = profileManager;
    }

    @Override // com.disney.wdpro.dine.service.manager.ReservationDetailManager
    @NotNull
    public Future<DineBookingManager.FetchReservationDetailsCancelEvent> cancelReservation(@Nullable DiningItem diningItem) throws Throwable {
        if (diningItem == null) {
            throw new Throwable("diningItem can not be null");
        }
        DineBookingManager.FetchReservationDetailsCancelEvent diningReservationDetailsAndCancelSync = this.dineBookingManager.getDiningReservationDetailsAndCancelSync(diningItem);
        if (!diningReservationDetailsAndCancelSync.isSuccess()) {
            throw new Throwable(diningReservationDetailsAndCancelSync.getThrowable());
        }
        com.google.common.util.concurrent.p pVarE = com.google.common.util.concurrent.i.e(diningReservationDetailsAndCancelSync);
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.dine.service.manager.ReservationDetailManager
    @Nullable
    public Object getFinderItem(@NotNull String str, @NotNull Continuation<? super x> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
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
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            l0 l0VarB = g1.b();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, objectRef2, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = objectRef2;
            anonymousClass1.label = 1;
            if (kotlinx.coroutines.i.g(l0VarB, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) anonymousClass1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        return objectRef.element;
    }

    @Override // com.disney.wdpro.dine.service.manager.ReservationDetailManager
    @NotNull
    public Future<FinderItemMealPeriodResponse> getFinderItemAndMealPeriod(@NotNull String facilityName, @NotNull String finderItemId, @NotNull String mealPeriodId, @NotNull Calendar calendarDateTime) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(finderItemId, "finderItemId");
        Intrinsics.checkNotNullParameter(mealPeriodId, "mealPeriodId");
        Intrinsics.checkNotNullParameter(calendarDateTime, "calendarDateTime");
        com.disney.wdpro.facilityui.manager.n.d dVarN = this.syncFacilityManager.n(finderItemId);
        if (!dVarN.isSuccess()) {
            com.google.common.util.concurrent.p pVarE = com.google.common.util.concurrent.i.e(new FinderItemMealPeriodResponse(null, null));
            Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
            return pVarE;
        }
        DineFacilityManager.MealPeriodRetrieveEvent mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync = this.dineFacilityManager.retrieveMealPeriodForFacilityDateTimeMealPeriodIdSync(finderItemId, mealPeriodId, calendarDateTime);
        com.google.common.util.concurrent.p pVarE2 = com.google.common.util.concurrent.i.e(new FinderItemMealPeriodResponse((x) dVarN.getPayload(), mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync.isSuccess() ? mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync.getPayload() : null));
        Intrinsics.checkNotNullExpressionValue(pVarE2, "immediateFuture(...)");
        return pVarE2;
    }

    @Override // com.disney.wdpro.dine.service.manager.ReservationDetailManager
    @NotNull
    public Future<DiningReservationDetails> getReservationDetails(@Nullable String confirmationNumber) throws Throwable {
        if (confirmationNumber == null) {
            throw new Throwable("confirmation number cannot be null");
        }
        DineBookingManager.DiningReservationDetailsEvent reservationDetailsSync = this.dineBookingManager.getReservationDetailsSync(confirmationNumber);
        if (!reservationDetailsSync.isSuccess()) {
            throw new Throwable(reservationDetailsSync.getThrowable());
        }
        com.google.common.util.concurrent.p pVarE = com.google.common.util.concurrent.i.e(reservationDetailsSync.getPayload());
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }

    @Override // com.disney.wdpro.dine.service.manager.ReservationDetailManager
    public boolean isFacilityPrepaid(@NotNull String facilityId) {
        Facility facility;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        com.disney.wdpro.facilityui.manager.n.e eVarJ = this.syncFacilityManager.j(facilityId);
        if (!eVarJ.isSuccess() || (facility = (Facility) eVarJ.getPayload()) == null) {
            return false;
        }
        return facility.isPrePaid();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.dine.service.manager.ReservationDetailManager
    @Nullable
    public Object retrieveProfileInfo(@NotNull Continuation<? super Profile> continuation) {
        C01971 c01971;
        Ref.ObjectRef objectRef;
        if (continuation instanceof C01971) {
            c01971 = (C01971) continuation;
            int i = c01971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01971.label = i - Integer.MIN_VALUE;
            } else {
                c01971 = new C01971(continuation);
            }
        } else {
            c01971 = new C01971(continuation);
        }
        Object obj = c01971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01971.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) c01971.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return objectRef.element;
            } catch (Exception unused) {
                return objectRef.element;
            } catch (Throwable unused2) {
                return objectRef.element;
            }
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            l0 l0VarB = g1.b();
            C01982 c01982 = new C01982(objectRef2, null);
            c01971.L$0 = objectRef2;
            c01971.label = 1;
            if (kotlinx.coroutines.i.g(l0VarB, c01982, c01971) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            return objectRef.element;
        } catch (Exception unused3) {
            objectRef = objectRef2;
            return objectRef.element;
        } catch (Throwable unused4) {
            objectRef = objectRef2;
            return objectRef.element;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.ReservationDetailManager
    @NotNull
    public Future<DineBookingManager.FetchReservationDetailsCancelEvent> cancelReservation(@Nullable String confirmationNumber) throws Throwable {
        if (confirmationNumber != null) {
            DineBookingManager.FetchReservationDetailsCancelEvent fetchReservationDetailsCancelEventCancelReservationSync = this.dineBookingManager.cancelReservationSync(confirmationNumber);
            if (fetchReservationDetailsCancelEventCancelReservationSync.isSuccess()) {
                com.google.common.util.concurrent.p pVarE = com.google.common.util.concurrent.i.e(fetchReservationDetailsCancelEventCancelReservationSync);
                Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
                return pVarE;
            }
            throw new Throwable(fetchReservationDetailsCancelEventCancelReservationSync.getThrowable());
        }
        throw new Throwable("confirmationNumber cannot be null");
    }
}
