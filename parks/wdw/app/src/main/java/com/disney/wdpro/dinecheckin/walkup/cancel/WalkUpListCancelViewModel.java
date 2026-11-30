package com.disney.wdpro.dinecheckin.walkup.cancel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up.DineCheckInCancelWalkUpEventRecorder;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.dinecheckin.walkup.cancel.model.WalkUpListCancelFragmentState;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import oo.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 H\u0000¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b%\u0010\u001fJ\r\u0010&\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010/R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00100R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020!038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00106R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00106¨\u00067"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "diningReservationWalkUpManager", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/commons/n;", "appConfiguration", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "walkUpAnalyticsHelper", "Lcom/disney/wdpro/facilityui/manager/p;", "syncFacilityManager", "Loo/a0;", "mealPeriodRepository", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "walkUpCacheManager", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "dispatcherProvider", "Lcom/disney/wdpro/dinecheckin/monitoring/cancel_walk_up/DineCheckInCancelWalkUpEventRecorder;", "eventRecorder", "<init>", "(Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;Lcom/disney/wdpro/facilityui/manager/p;Loo/a0;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;Lcom/disney/wdpro/dinecheckin/monitoring/cancel_walk_up/DineCheckInCancelWalkUpEventRecorder;)V", "", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "", "trackAnalyticsActionCancel", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;", "getStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/m0;", "getStateLiveData", "startFlow", "cancelWalkUp", "()V", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "Lcom/disney/wdpro/facilityui/manager/p;", "Loo/a0;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Lcom/disney/wdpro/dinecheckin/monitoring/cancel_walk_up/DineCheckInCancelWalkUpEventRecorder;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "stateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpListCancelViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final n appConfiguration;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private String confirmationNumber;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DiningReservationWalkUpManager diningReservationWalkUpManager;

    @NotNull
    private final DispatcherProvider dispatcherProvider;

    @NotNull
    private final DineCheckInCancelWalkUpEventRecorder eventRecorder;

    @NotNull
    private String facilityId;

    @NotNull
    private final a0 mealPeriodRepository;

    @NotNull
    private final SingleLiveEventMediator<WalkUpListCancelFragmentState> stateLiveData;

    @NotNull
    private final p syncFacilityManager;

    @NotNull
    private final x time;

    @NotNull
    private final WalkUpAnalyticsHelper walkUpAnalyticsHelper;

    @NotNull
    private final DineWalkUpListDataStorageManager walkUpCacheManager;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelViewModel$cancelWalkUp$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelViewModel$cancelWalkUp$1", f = "WalkUpListCancelViewModel.kt", i = {}, l = {86, 92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WalkUpListCancelViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
        
            if (r10.deleteData(r11, r9) == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            AnonymousClass1 anonymousClass1;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                try {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                    }
                    WalkUpListCancelViewModel.this.eventRecorder.cancelWalkUp(new DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Success(null, null, WalkUpListCancelViewModel.this.facilityId, WalkUpListCancelViewModel.this.confirmationNumber, 3, null));
                    WalkUpListCancelViewModel.this.stateLiveData.postValue(WalkUpListCancelFragmentState.Dismiss.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    anonymousClass1 = this;
                    WalkUpListCancelViewModel.this.eventRecorder.cancelWalkUp(new DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Failure(null, null, WalkUpListCancelViewModel.this.facilityId, WalkUpListCancelViewModel.this.confirmationNumber, th, 3, null));
                    WalkUpListCancelViewModel.this.stateLiveData.postValue(new WalkUpListCancelFragmentState.ShowErrorBanner(WalkUpListCancelViewModel.this.copyProvider.getWalkUpCancelErrorBannerTitle(), WalkUpListCancelViewModel.this.copyProvider.getWalkUpCancelErrorBannerMessage()));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            try {
                DiningReservationWalkUpManager diningReservationWalkUpManager = WalkUpListCancelViewModel.this.diningReservationWalkUpManager;
                String str = WalkUpListCancelViewModel.this.facilityId;
                String str2 = WalkUpListCancelViewModel.this.confirmationNumber;
                String strBuildRequesterId = GeneralExtKt.buildRequesterId(WalkUpListCancelViewModel.this.appConfiguration);
                CheckInFlowEntryPoint checkInFlowEntryPoint = CheckInFlowEntryPoint.MOBILE_APP;
                this.label = 1;
                anonymousClass1 = this;
                try {
                    if (diningReservationWalkUpManager.cancelWalkUpReservation(str, str2, strBuildRequesterId, checkInFlowEntryPoint, anonymousClass1) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th2 = th4;
                    th = th2;
                    WalkUpListCancelViewModel.this.eventRecorder.cancelWalkUp(new DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Failure(null, null, WalkUpListCancelViewModel.this.facilityId, WalkUpListCancelViewModel.this.confirmationNumber, th, 3, null));
                    WalkUpListCancelViewModel.this.stateLiveData.postValue(new WalkUpListCancelFragmentState.ShowErrorBanner(WalkUpListCancelViewModel.this.copyProvider.getWalkUpCancelErrorBannerTitle(), WalkUpListCancelViewModel.this.copyProvider.getWalkUpCancelErrorBannerMessage()));
                }
            } catch (Throwable th5) {
                th2 = th5;
                anonymousClass1 = this;
                th = th2;
                WalkUpListCancelViewModel.this.eventRecorder.cancelWalkUp(new DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Failure(null, null, WalkUpListCancelViewModel.this.facilityId, WalkUpListCancelViewModel.this.confirmationNumber, th, 3, null));
                WalkUpListCancelViewModel.this.stateLiveData.postValue(new WalkUpListCancelFragmentState.ShowErrorBanner(WalkUpListCancelViewModel.this.copyProvider.getWalkUpCancelErrorBannerTitle(), WalkUpListCancelViewModel.this.copyProvider.getWalkUpCancelErrorBannerMessage()));
            }
            DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager = WalkUpListCancelViewModel.this.walkUpCacheManager;
            String strA = com.disney.wdpro.fnb.commons.util.a.a(WalkUpListCancelViewModel.this.authenticationManager);
            anonymousClass1.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelViewModel$trackAnalyticsActionCancel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelViewModel$trackAnalyticsActionCancel$1", f = "WalkUpListCancelViewModel.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00541 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00541(String str, String str2, Continuation<? super C00541> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$confirmationNumber = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WalkUpListCancelViewModel.this.new C00541(this.$facilityId, this.$confirmationNumber, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Facility facility;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiningReservationWalkUpManager diningReservationWalkUpManager = WalkUpListCancelViewModel.this.diningReservationWalkUpManager;
                    String strA = com.disney.wdpro.fnb.commons.util.a.a(WalkUpListCancelViewModel.this.authenticationManager);
                    Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                    this.label = 1;
                    obj = diningReservationWalkUpManager.getWalkUpReservations(strA, boolBoxBoolean, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WalkUpReservationsResponse walkUpReservationsResponse = (WalkUpReservationsResponse) obj;
                p.e eVarB = WalkUpListCancelViewModel.this.syncFacilityManager.b(this.$facilityId);
                List<MealPeriod> listEmptyList = CollectionsKt.emptyList();
                if (eVarB.isSuccess()) {
                    facility = (Facility) eVarB.getPayload();
                    listEmptyList = WalkUpListCancelViewModel.this.mealPeriodRepository.b(this.$facilityId, WalkUpListCancelViewModel.this.time.i());
                    Intrinsics.checkNotNullExpressionValue(listEmptyList, "findByFacilityIdAndDateTime(...)");
                } else {
                    facility = null;
                }
                WalkUpListCancelViewModel.this.walkUpAnalyticsHelper.trackActionCancelWalkUpConfirm(facility, listEmptyList, this.$confirmationNumber, walkUpReservationsResponse);
            } catch (Throwable unused) {
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public WalkUpListCancelViewModel(@NotNull DiningReservationWalkUpManager diningReservationWalkUpManager, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull n nVar, @NotNull WalkUpAnalyticsHelper walkUpAnalyticsHelper, @Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull p pVar, @NotNull a0 a0Var, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, @NotNull DispatcherProvider dispatcherProvider, @NotNull DineCheckInCancelWalkUpEventRecorder dineCheckInCancelWalkUpEventRecorder) {
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "diningReservationWalkUpManager");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(nVar, "appConfiguration");
        Intrinsics.checkNotNullParameter(walkUpAnalyticsHelper, "walkUpAnalyticsHelper");
        Intrinsics.checkNotNullParameter(pVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(a0Var, "mealPeriodRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dineWalkUpListDataStorageManager, "walkUpCacheManager");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(dineCheckInCancelWalkUpEventRecorder, "eventRecorder");
        this.diningReservationWalkUpManager = diningReservationWalkUpManager;
        this.copyProvider = dineCheckInCopyProvider;
        this.appConfiguration = nVar;
        this.walkUpAnalyticsHelper = walkUpAnalyticsHelper;
        this.syncFacilityManager = pVar;
        this.mealPeriodRepository = a0Var;
        this.time = xVar;
        this.authenticationManager = authenticationManager;
        this.walkUpCacheManager = dineWalkUpListDataStorageManager;
        this.dispatcherProvider = dispatcherProvider;
        this.eventRecorder = dineCheckInCancelWalkUpEventRecorder;
        this.stateLiveData = new SingleLiveEventMediator<>();
        this.facilityId = "";
        this.confirmationNumber = "";
    }

    private final void trackAnalyticsActionCancel(String facilityId, String confirmationNumber) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00541(facilityId, confirmationNumber, null), 2, (Object) null);
    }

    public final void cancelWalkUp() {
        if (StringsKt.isBlank(this.facilityId) || StringsKt.isBlank(this.confirmationNumber)) {
            return;
        }
        this.eventRecorder.cancelWalkUp(new DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Begin(null, null, this.facilityId, this.confirmationNumber, 3, null));
        this.stateLiveData.setValue(WalkUpListCancelFragmentState.ShowLoading.INSTANCE);
        trackAnalyticsActionCancel(this.facilityId, this.confirmationNumber);
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    @NotNull
    public final m0<WalkUpListCancelFragmentState> getStateLiveData$dinecheckin_release() {
        return this.stateLiveData;
    }

    public final void startFlow(@NotNull String facilityId, @NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        this.facilityId = facilityId;
        this.confirmationNumber = confirmationNumber;
        this.stateLiveData.setValue(new WalkUpListCancelFragmentState.ShowAlertCancelWalkUp(this.copyProvider.getWalkUpCancelAlertTitle(), this.copyProvider.getWalkUpCancelAlertMessage(), this.copyProvider.getWalkUpCancelAlertPositiveOption(), this.copyProvider.getWalkUpCancelAlertPositiveOptionAccessibility(), this.copyProvider.getWalkUpCancelAlertNegativeOption(), this.copyProvider.getWalkUpCancelAlertNegativeOptionAccessibility()));
    }
}
