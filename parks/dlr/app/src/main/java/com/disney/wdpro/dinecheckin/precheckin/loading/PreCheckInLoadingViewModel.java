package com.disney.wdpro.dinecheckin.precheckin.loading;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.CheckInDiningItemExtKt;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.DefaultDispatcherProvider;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.precheckin.PreCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivityNavigator;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInNavigator;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import com.disney.wdpro.dinecheckin.services.checkin.model.DynamicContent;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.ReservationDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.google.common.base.y;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001:\u0001UBs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010%\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b%\u0010&J6\u0010'\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0082@¢\u0006\u0004\b'\u0010(J4\u0010+\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020$H\u0082@¢\u0006\u0004\b-\u0010.J$\u00101\u001a\u00020$2\u0006\u00100\u001a\u00020/2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001eH\u0082@¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0002032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b4\u00105J\u001b\u00107\u001a\u0002032\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b7\u00105J\u0017\u00108\u001a\u0002032\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0002032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u0002032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u0002032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b=\u0010;J-\u0010?\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b?\u0010@J3\u0010C\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bC\u0010DJ7\u0010E\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bE\u0010&J\r\u0010F\u001a\u00020\u001e¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010KR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010LR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010MR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010NR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010OR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010PR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010QR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010RR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010SR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010T¨\u0006V"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;", "navigator", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "dineReservationDataProvider", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "checkInApiManager", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "dispatchers", "Lcom/disney/wdpro/commons/n;", "appConfiguration", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/monitoring/precheckin/PreCheckInEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "eventRecorderResourceWrapper", "<init>", "(Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/monitoring/precheckin/PreCheckInEventRecorder;Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "checkInFlowEntryPoint", "versionForQR", "", "validateDestination", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;)V", "reservationNotFound", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "upcomingReservation", "reservationFound", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Lcom/disney/wdpro/service/model/dining/DiningItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigateToLocationServices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingViewModel$NavigateToQuestionnaireData;", "navigateToQuestionnaireData", "navigateToQuestionnaireFlow", "(Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingViewModel$NavigateToQuestionnaireData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/f2;", "navigateToRestaurantDetailOrError", "(Ljava/lang/String;)Lkotlinx/coroutines/f2;", "errorMessage", "navigateToError", "navigateToReservation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Lkotlinx/coroutines/f2;", "navigateToWalkUpFlow", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Lkotlinx/coroutines/f2;", "navigateToRestaurantDetailsFlow", "navigateToCheckInFlow", "entryPoint", "getUpcomingReservation", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/dining/DiningItem;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "checkInStatus", "trackEntryPointState", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "startFlow", "loadingDescription", "()Ljava/lang/String;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/monitoring/precheckin/PreCheckInEventRecorder;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "NavigateToQuestionnaireData", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreCheckInLoadingViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final CheckInAnalyticsHelper analyticsHelper;

    @NotNull
    private final n appConfiguration;

    @NotNull
    private final CheckInApiManager checkInApiManager;

    @NotNull
    private final CheckInSession checkInSession;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DineCheckInConfiguration dineCheckInConfiguration;

    @NotNull
    private final DineReservationDataProvider dineReservationDataProvider;

    @NotNull
    private final DispatcherProvider dispatchers;

    @NotNull
    private final PreCheckInEventRecorder eventRecorder;

    @NotNull
    private final DineCheckInEventRecorderResourceWrapper eventRecorderResourceWrapper;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final DinePreCheckInActivityNavigator navigator;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckInFlowEntryPoint.values().length];
            try {
                iArr[CheckInFlowEntryPoint.PUSH_NOTIFICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckInFlowEntryPoint.QR_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckInFlowEntryPoint.MOBILE_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToCheckInFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToCheckInFlow$1", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CheckInSession $checkInSession;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CheckInSession checkInSession, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$checkInSession = checkInSession;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreCheckInLoadingViewModel.this.new AnonymousClass1(this.$checkInSession, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PreCheckInLoadingViewModel.this.navigator.navigateToCheckInFlow(this.$checkInSession);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToError$1", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00231 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $errorMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00231(String str, Continuation<? super C00231> continuation) {
            super(2, continuation);
            this.$errorMessage = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreCheckInLoadingViewModel.this.new C00231(this.$errorMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PreCheckInLoadingViewModel.this.navigator.navigateToError(this.$errorMessage);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToLocationServices$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {242}, m = "navigateToLocationServices", n = {}, s = {}, v = 1)
    static final class C00241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00241(Continuation<? super C00241> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PreCheckInLoadingViewModel.this.navigateToLocationServices(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToLocationServices$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToLocationServices$2", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocationSettingsResponse $locationSettingsWithoutFacilityResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LocationSettingsResponse locationSettingsResponse, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$locationSettingsWithoutFacilityResponse = locationSettingsResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreCheckInLoadingViewModel.this.new AnonymousClass2(this.$locationSettingsWithoutFacilityResponse, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String locationPermissionDisabledHeader;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DinePreCheckInActivityNavigator dinePreCheckInActivityNavigator = PreCheckInLoadingViewModel.this.navigator;
            DynamicContent dynamicContent = this.$locationSettingsWithoutFacilityResponse.getDynamicContent();
            if (dynamicContent == null || (locationPermissionDisabledHeader = dynamicContent.getLocationServicesTurnedOffTitle()) == null) {
                locationPermissionDisabledHeader = PreCheckInLoadingViewModel.this.copyProvider.getLocationPermissionDisabledHeader();
            }
            dinePreCheckInActivityNavigator.navigateToLocationServices(null, locationPermissionDisabledHeader, PreCheckInLoadingViewModel.this.copyProvider.getLocationServicesDisabledSubtitle(), PreCheckInLoadingViewModel.this.copyProvider.getLocationPermissionDisabledHeader());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToQuestionnaireFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel", f = "PreCheckInLoadingViewModel.kt", i = {0, 0, 0, 0, 0}, l = {259}, m = "navigateToQuestionnaireFlow", n = {"navigateToQuestionnaireData", "versionForQR", "$this$navigateToQuestionnaireFlow_u24lambda_u240", CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS, "$i$a$-with-PreCheckInLoadingViewModel$navigateToQuestionnaireFlow$2"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class C00251 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00251(Continuation<? super C00251> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PreCheckInLoadingViewModel.this.navigateToQuestionnaireFlow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToReservation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToReservation$1", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00261 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ DiningItem $upcomingReservation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00261(DiningItem diningItem, Continuation<? super C00261> continuation) {
            super(2, continuation);
            this.$upcomingReservation = diningItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreCheckInLoadingViewModel.this.new C00261(this.$upcomingReservation, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PreCheckInLoadingViewModel.this.navigator.navigateToReservation(this.$upcomingReservation);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToRestaurantDetailOrError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToRestaurantDetailOrError$1", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00271 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        int label;
        final /* synthetic */ PreCheckInLoadingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00271(String str, PreCheckInLoadingViewModel preCheckInLoadingViewModel, Continuation<? super C00271> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.this$0 = preCheckInLoadingViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00271(this.$facilityId, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$facilityId != null) {
                this.this$0.navigator.navigateToRestaurantDetail(this.$facilityId);
            } else {
                DinePreCheckInNavigator.navigateToError$default(this.this$0.navigator, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToRestaurantDetailsFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToRestaurantDetailsFlow$1", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00281 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CheckInSession $checkInSession;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00281(CheckInSession checkInSession, Continuation<? super C00281> continuation) {
            super(2, continuation);
            this.$checkInSession = checkInSession;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreCheckInLoadingViewModel.this.new C00281(this.$checkInSession, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PreCheckInLoadingViewModel.this.navigator.navigateToRestaurantDetailsFlow(this.$checkInSession);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToWalkUpFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$navigateToWalkUpFlow$1", f = "PreCheckInLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00291 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CheckInSession $checkInSession;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00291(CheckInSession checkInSession, Continuation<? super C00291> continuation) {
            super(2, continuation);
            this.$checkInSession = checkInSession;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreCheckInLoadingViewModel.this.new C00291(this.$checkInSession, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PreCheckInLoadingViewModel.this.navigator.navigateToWalkUpFlow(this.$checkInSession);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$reservationFound$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel", f = "PreCheckInLoadingViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, l = {161, 188, 192, 199, 218}, m = "reservationFound", n = {CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "upcomingReservation", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "upcomingReservation", "checkInStatus", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "upcomingReservation", "checkInStatus", "locationSettingsResponse", "finderItem", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "upcomingReservation", "checkInStatus", "locationSettingsResponse", "finderItem", "profile", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "upcomingReservation", "checkInStatus", "locationSettingsResponse", "finderItem", "profile"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 1)
    static final class C00301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C00301(Continuation<? super C00301> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PreCheckInLoadingViewModel.this.reservationFound(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$reservationNotFound$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel", f = "PreCheckInLoadingViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {126, 130, 131}, m = "reservationNotFound", n = {CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "versionForQR", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "versionForQR", "locationSettingsResponse", "finderItem", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "checkInFlowEntryPoint", "versionForQR", "locationSettingsResponse", "finderItem", "profile"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 1)
    static final class C00311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00311(Continuation<? super C00311> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PreCheckInLoadingViewModel.this.reservationNotFound(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$validateDestination$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.precheckin.loading.PreCheckInLoadingViewModel$validateDestination$1", f = "PreCheckInLoadingViewModel.kt", i = {0, 1}, l = {96, 103, 111}, m = "invokeSuspend", n = {"upcomingReservation", "upcomingReservation"}, s = {"L$0", "L$0"}, v = 1)
    static final class C00321 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CheckInFlowEntryPoint $checkInFlowEntryPoint;
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $reservationId;
        final /* synthetic */ String $versionForQR;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00321(CheckInFlowEntryPoint checkInFlowEntryPoint, String str, String str2, String str3, Continuation<? super C00321> continuation) {
            super(2, continuation);
            this.$checkInFlowEntryPoint = checkInFlowEntryPoint;
            this.$facilityId = str;
            this.$reservationId = str2;
            this.$versionForQR = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreCheckInLoadingViewModel.this.new C00321(this.$checkInFlowEntryPoint, this.$facilityId, this.$reservationId, this.$versionForQR, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
        
            if (r0.navigateToLocationServices(r10) == r6) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (PreCheckInLoadingViewModel.this.navigator.isLocationPermissionGranted()) {
                        DiningItem upcomingReservation = PreCheckInLoadingViewModel.this.getUpcomingReservation(this.$checkInFlowEntryPoint, this.$facilityId, this.$reservationId);
                        if (upcomingReservation == null) {
                            PreCheckInLoadingViewModel preCheckInLoadingViewModel = PreCheckInLoadingViewModel.this;
                            String str = this.$facilityId;
                            String str2 = this.$reservationId;
                            CheckInFlowEntryPoint checkInFlowEntryPoint = this.$checkInFlowEntryPoint;
                            String str3 = this.$versionForQR;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(upcomingReservation);
                            this.label = 1;
                            if (preCheckInLoadingViewModel.reservationNotFound(str, str2, checkInFlowEntryPoint, str3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            PreCheckInLoadingViewModel preCheckInLoadingViewModel2 = PreCheckInLoadingViewModel.this;
                            String str4 = this.$facilityId;
                            String str5 = this.$reservationId;
                            CheckInFlowEntryPoint checkInFlowEntryPoint2 = this.$checkInFlowEntryPoint;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(upcomingReservation);
                            this.label = 2;
                            if (preCheckInLoadingViewModel2.reservationFound(str4, str5, checkInFlowEntryPoint2, upcomingReservation, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        PreCheckInLoadingViewModel preCheckInLoadingViewModel3 = PreCheckInLoadingViewModel.this;
                        this.label = 3;
                    }
                    return Unit.INSTANCE;
                }
                if (i == 1 || i == 2) {
                } else if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused) {
                PreCheckInLoadingViewModel.navigateToError$default(PreCheckInLoadingViewModel.this, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PreCheckInLoadingViewModel(@NotNull DinePreCheckInActivityNavigator dinePreCheckInActivityNavigator, @NotNull DineReservationDataProvider dineReservationDataProvider, @NotNull l lVar, @NotNull CheckInApiManager checkInApiManager, @NotNull DispatcherProvider dispatcherProvider, @NotNull n nVar, @NotNull CheckInAnalyticsHelper checkInAnalyticsHelper, @NotNull x xVar, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull CheckInSession checkInSession, @NotNull PreCheckInEventRecorder preCheckInEventRecorder, @NotNull DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(dinePreCheckInActivityNavigator, "navigator");
        Intrinsics.checkNotNullParameter(dineReservationDataProvider, "dineReservationDataProvider");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(checkInApiManager, "checkInApiManager");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatchers");
        Intrinsics.checkNotNullParameter(nVar, "appConfiguration");
        Intrinsics.checkNotNullParameter(checkInAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(preCheckInEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorderResourceWrapper, "eventRecorderResourceWrapper");
        this.navigator = dinePreCheckInActivityNavigator;
        this.dineReservationDataProvider = dineReservationDataProvider;
        this.locationMonitor = lVar;
        this.checkInApiManager = checkInApiManager;
        this.dispatchers = dispatcherProvider;
        this.appConfiguration = nVar;
        this.analyticsHelper = checkInAnalyticsHelper;
        this.time = xVar;
        this.dineCheckInConfiguration = dineCheckInConfiguration;
        this.copyProvider = dineCheckInCopyProvider;
        this.checkInSession = checkInSession;
        this.eventRecorder = preCheckInEventRecorder;
        this.eventRecorderResourceWrapper = dineCheckInEventRecorderResourceWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final DiningItem getUpcomingReservation(CheckInFlowEntryPoint entryPoint, String facilityId, String reservationId) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()];
        if (i == 1) {
            if (reservationId != null) {
                return this.dineReservationDataProvider.retrieveReservationDiningItem(reservationId).get();
            }
            return null;
        }
        if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (facilityId != null) {
            return this.dineReservationDataProvider.retrieveNextReservationForFacility(facilityId).get();
        }
        return null;
    }

    private final f2 navigateToCheckInFlow(CheckInSession checkInSession) {
        return i.d(s1.a(this), this.dispatchers.main(), (r0) null, new AnonymousClass1(checkInSession, null), 2, (Object) null);
    }

    private final f2 navigateToError(String errorMessage) {
        return i.d(s1.a(this), this.dispatchers.main(), (r0) null, new C00231(errorMessage, null), 2, (Object) null);
    }

    static /* synthetic */ f2 navigateToError$default(PreCheckInLoadingViewModel preCheckInLoadingViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return preCheckInLoadingViewModel.navigateToError(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object navigateToLocationServices(Continuation<? super Unit> continuation) {
        C00241 c00241;
        if (continuation instanceof C00241) {
            c00241 = (C00241) continuation;
            int i = c00241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00241.label = i - Integer.MIN_VALUE;
            } else {
                c00241 = new C00241(continuation);
            }
        } else {
            c00241 = new C00241(continuation);
        }
        Object locationSettings$default = c00241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(locationSettings$default);
            CheckInApiManager checkInApiManager = this.checkInApiManager;
            c00241.label = 1;
            locationSettings$default = CheckInApiManager.getLocationSettings$default(checkInApiManager, null, c00241, 1, null);
            if (locationSettings$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(locationSettings$default);
        }
        i.d(s1.a(this), this.dispatchers.main(), (r0) null, new AnonymousClass2((LocationSettingsResponse) locationSettings$default, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7 A[Catch: IllegalStateException -> 0x0126, TryCatch #2 {IllegalStateException -> 0x0126, blocks: (B:31:0x00a3, B:33:0x00e7, B:35:0x00f2, B:37:0x00fa, B:38:0x0107, B:40:0x010c, B:43:0x0113, B:45:0x011a, B:46:0x0120), top: B:55:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2 A[Catch: IllegalStateException -> 0x0126, TryCatch #2 {IllegalStateException -> 0x0126, blocks: (B:31:0x00a3, B:33:0x00e7, B:35:0x00f2, B:37:0x00fa, B:38:0x0107, B:40:0x010c, B:43:0x0113, B:45:0x011a, B:46:0x0120), top: B:55:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa A[Catch: IllegalStateException -> 0x0126, TryCatch #2 {IllegalStateException -> 0x0126, blocks: (B:31:0x00a3, B:33:0x00e7, B:35:0x00f2, B:37:0x00fa, B:38:0x0107, B:40:0x010c, B:43:0x0113, B:45:0x011a, B:46:0x0120), top: B:55:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x010a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120 A[Catch: IllegalStateException -> 0x0126, TRY_LEAVE, TryCatch #2 {IllegalStateException -> 0x0126, blocks: (B:31:0x00a3, B:33:0x00e7, B:35:0x00f2, B:37:0x00fa, B:38:0x0107, B:40:0x010c, B:43:0x0113, B:45:0x011a, B:46:0x0120), top: B:55:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object navigateToQuestionnaireFlow(NavigateToQuestionnaireData navigateToQuestionnaireData, String str, Continuation<? super Unit> continuation) {
        C00251 c00251;
        Ref.ObjectRef objectRef;
        String str2;
        Ref.ObjectRef objectRef2;
        NavigateToQuestionnaireData navigateToQuestionnaireData2;
        Ref.ObjectRef objectRef3;
        CheckInStatusResponse checkInStatus;
        if (continuation instanceof C00251) {
            c00251 = (C00251) continuation;
            int i = c00251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00251.label = i - Integer.MIN_VALUE;
            } else {
                c00251 = new C00251(continuation);
            }
        } else {
            c00251 = new C00251(continuation);
        }
        Object obj = c00251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00251.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                objectRef = new Ref.ObjectRef();
                if (navigateToQuestionnaireData.getQuestionnaireType() == QuestionnaireType.CHECK_IN && navigateToQuestionnaireData.getUpcomingReservation() != null) {
                    try {
                        CheckInApiManager checkInApiManager = this.checkInApiManager;
                        String confirmationNumber = navigateToQuestionnaireData.getUpcomingReservation().getConfirmationNumber();
                        Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
                        String facilityId = navigateToQuestionnaireData.getUpcomingReservation().getFacilityId();
                        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                        c00251.L$0 = SpillingKt.nullOutSpilledVariable(navigateToQuestionnaireData);
                        c00251.L$1 = str;
                        c00251.L$2 = navigateToQuestionnaireData;
                        c00251.L$3 = objectRef;
                        c00251.L$4 = objectRef;
                        c00251.I$0 = 0;
                        c00251.label = 1;
                        Object reservationDetails = checkInApiManager.getReservationDetails(confirmationNumber, facilityId, c00251);
                        if (reservationDetails == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        navigateToQuestionnaireData2 = navigateToQuestionnaireData;
                        str2 = str;
                        objectRef3 = objectRef;
                        objectRef2 = objectRef3;
                        obj = reservationDetails;
                    } catch (j0 unused) {
                        str2 = str;
                        objectRef2 = objectRef;
                        objectRef = objectRef2;
                    }
                }
                CheckInSession checkInSession = this.checkInSession;
                checkInSession.setDiningItem(navigateToQuestionnaireData.getUpcomingReservation());
                checkInSession.setWaitTimesResponse(null);
                checkInSession.setWaitTime(null);
                checkInSession.setWalkUpDistanceInMeters(null);
                checkInSession.setProfile(navigateToQuestionnaireData.getProfile());
                checkInSession.setRequestId(GeneralExtKt.buildRequesterId(this.appConfiguration));
                checkInSession.setEntryPoint(navigateToQuestionnaireData.getCheckInFlowEntryPoint());
                checkInSession.init(navigateToQuestionnaireData.getFinderItem(), navigateToQuestionnaireData.getLocationSettingsResponse(), (SearchDiningReservationResponse) objectRef.element, navigateToQuestionnaireData.getQuestionnaireType());
                if (navigateToQuestionnaireData.getQuestionnaireType() == QuestionnaireType.CHECK_IN) {
                    navigateToCheckInFlow(this.checkInSession);
                    checkInStatus = navigateToQuestionnaireData.getCheckInStatus();
                    if (checkInStatus != null) {
                        if (navigateToQuestionnaireData.getCheckInFlowEntryPoint() != CheckInFlowEntryPoint.MOBILE_APP) {
                            trackEntryPointState(navigateToQuestionnaireData.getFacilityId(), navigateToQuestionnaireData.getReservationId(), checkInStatus, this.checkInSession);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } else if (str != null || str.length() == 0 || Integer.parseInt(str) < 2) {
                    navigateToWalkUpFlow(this.checkInSession);
                } else {
                    navigateToRestaurantDetailsFlow(this.checkInSession);
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef3 = (Ref.ObjectRef) c00251.L$4;
            objectRef2 = (Ref.ObjectRef) c00251.L$3;
            navigateToQuestionnaireData2 = (NavigateToQuestionnaireData) c00251.L$2;
            str2 = (String) c00251.L$1;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (j0 unused2) {
                navigateToQuestionnaireData = navigateToQuestionnaireData2;
                objectRef = objectRef2;
            }
            CheckInSession checkInSession2 = this.checkInSession;
            checkInSession2.setDiningItem(navigateToQuestionnaireData.getUpcomingReservation());
            checkInSession2.setWaitTimesResponse(null);
            checkInSession2.setWaitTime(null);
            checkInSession2.setWalkUpDistanceInMeters(null);
            checkInSession2.setProfile(navigateToQuestionnaireData.getProfile());
            checkInSession2.setRequestId(GeneralExtKt.buildRequesterId(this.appConfiguration));
            checkInSession2.setEntryPoint(navigateToQuestionnaireData.getCheckInFlowEntryPoint());
            checkInSession2.init(navigateToQuestionnaireData.getFinderItem(), navigateToQuestionnaireData.getLocationSettingsResponse(), (SearchDiningReservationResponse) objectRef.element, navigateToQuestionnaireData.getQuestionnaireType());
            if (navigateToQuestionnaireData.getQuestionnaireType() == QuestionnaireType.CHECK_IN) {
                navigateToCheckInFlow(this.checkInSession);
                checkInStatus = navigateToQuestionnaireData.getCheckInStatus();
                if (checkInStatus != null) {
                    if (navigateToQuestionnaireData.getCheckInFlowEntryPoint() != CheckInFlowEntryPoint.MOBILE_APP) {
                        trackEntryPointState(navigateToQuestionnaireData.getFacilityId(), navigateToQuestionnaireData.getReservationId(), checkInStatus, this.checkInSession);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            } else if (str != null) {
                navigateToWalkUpFlow(this.checkInSession);
            } else {
                navigateToWalkUpFlow(this.checkInSession);
            }
        } catch (IllegalStateException unused3) {
            navigateToError$default(this, null, 1, null);
        }
        objectRef3.element = obj;
        objectRef = objectRef2;
        navigateToQuestionnaireData = navigateToQuestionnaireData2;
        str = str2;
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object navigateToQuestionnaireFlow$default(PreCheckInLoadingViewModel preCheckInLoadingViewModel, NavigateToQuestionnaireData navigateToQuestionnaireData, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return preCheckInLoadingViewModel.navigateToQuestionnaireFlow(navigateToQuestionnaireData, str, continuation);
    }

    private final f2 navigateToReservation(DiningItem upcomingReservation) {
        return i.d(s1.a(this), this.dispatchers.main(), (r0) null, new C00261(upcomingReservation, null), 2, (Object) null);
    }

    private final f2 navigateToRestaurantDetailOrError(String facilityId) {
        return i.d(s1.a(this), this.dispatchers.main(), (r0) null, new C00271(facilityId, this, null), 2, (Object) null);
    }

    private final f2 navigateToRestaurantDetailsFlow(CheckInSession checkInSession) {
        return i.d(s1.a(this), this.dispatchers.main(), (r0) null, new C00281(checkInSession, null), 2, (Object) null);
    }

    private final f2 navigateToWalkUpFlow(CheckInSession checkInSession) {
        return i.d(s1.a(this), this.dispatchers.main(), (r0) null, new C00291(checkInSession, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0307  */
    /* JADX WARN: Code duplicated, block: B:102:0x030b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    /* JADX WARN: Code duplicated, block: B:50:0x0158  */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0209  */
    /* JADX WARN: Code duplicated, block: B:78:0x020e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0218  */
    /* JADX WARN: Code duplicated, block: B:82:0x022c  */
    /* JADX WARN: Code duplicated, block: B:89:0x029c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ff  */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0279, code lost:
    
        if (navigateToQuestionnaireFlow$default(r24, r12, null, r4, 2, null) == r7) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02f3, code lost:
    
        if (navigateToQuestionnaireFlow$default(r24, r12, null, r4, 2, null) == r7) goto L94;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reservationFound(String str, String str2, CheckInFlowEntryPoint checkInFlowEntryPoint, DiningItem diningItem, Continuation<? super Unit> continuation) {
        C00301 c00301;
        String str3;
        String str4;
        CheckInFlowEntryPoint checkInFlowEntryPoint2;
        String str5;
        CheckInFlowEntryPoint checkInFlowEntryPoint3;
        String str6;
        CheckInStatusResponse checkInStatusResponse;
        String str7;
        Object locationSettings;
        CheckInStatusResponse checkInStatusResponse2;
        DiningItem diningItem2;
        CheckInFlowEntryPoint checkInFlowEntryPoint4;
        String str8;
        String str9;
        String str10;
        ReservationDetails reservationDetails;
        String strName;
        String str11;
        DineTimeStatus status;
        LocationSettingsResponse locationSettingsResponse;
        ro.x finderItem;
        Object objRetrieveProfileInfo;
        LocationSettingsResponse locationSettingsResponse2;
        String str12;
        String str13;
        ro.x xVar;
        CheckInStatusResponse checkInStatusResponse3;
        CheckInFlowEntryPoint checkInFlowEntryPoint5;
        DiningItem diningItem3;
        Profile profile;
        String str14;
        CheckInStatusResponse checkInStatusResponse4;
        LocationSettingsResponse locationSettingsResponse3;
        DiningItem diningItem4 = diningItem;
        if (continuation instanceof C00301) {
            c00301 = (C00301) continuation;
            int i = c00301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00301.label = i - Integer.MIN_VALUE;
            } else {
                c00301 = new C00301(continuation);
            }
        } else {
            c00301 = new C00301(continuation);
        }
        C00301 c00302 = c00301;
        Object checkInStatus = c00302.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00302.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    checkInStatusResponse2 = (CheckInStatusResponse) c00302.L$4;
                    DiningItem diningItem5 = (DiningItem) c00302.L$3;
                    CheckInFlowEntryPoint checkInFlowEntryPoint6 = (CheckInFlowEntryPoint) c00302.L$2;
                    String str15 = (String) c00302.L$1;
                    String str16 = (String) c00302.L$0;
                    ResultKt.throwOnFailure(checkInStatus);
                    str9 = str16;
                    str8 = str15;
                    checkInFlowEntryPoint4 = checkInFlowEntryPoint6;
                    diningItem2 = diningItem5;
                    locationSettingsResponse = (LocationSettingsResponse) checkInStatus;
                    if (locationSettingsResponse.getCheckinEnabled()) {
                        DineReservationDataProvider dineReservationDataProvider = this.dineReservationDataProvider;
                        String facilityId = diningItem2.getFacilityId();
                        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                        finderItem = dineReservationDataProvider.getFinderItem(facilityId);
                        if (finderItem != null) {
                            DineReservationDataProvider dineReservationDataProvider2 = this.dineReservationDataProvider;
                            c00302.L$0 = str9;
                            c00302.L$1 = str8;
                            c00302.L$2 = checkInFlowEntryPoint4;
                            c00302.L$3 = diningItem2;
                            c00302.L$4 = checkInStatusResponse2;
                            c00302.L$5 = locationSettingsResponse;
                            c00302.L$6 = finderItem;
                            c00302.label = 3;
                            objRetrieveProfileInfo = dineReservationDataProvider2.retrieveProfileInfo(c00302);
                            if (objRetrieveProfileInfo != coroutine_suspended) {
                                locationSettingsResponse2 = locationSettingsResponse;
                                str12 = str8;
                                str13 = str9;
                                xVar = finderItem;
                                checkInStatusResponse3 = checkInStatusResponse2;
                                checkInStatus = objRetrieveProfileInfo;
                                checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                                diningItem3 = diningItem2;
                                profile = (Profile) checkInStatus;
                                if (checkInStatusResponse3 == null) {
                                    navigateToError$default(this, null, 1, null);
                                } else {
                                    if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                                        locationSettingsResponse3 = locationSettingsResponse2;
                                        locationSettingsResponse2 = locationSettingsResponse3;
                                        if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                                            CheckInStatusResponse checkInStatusResponse5 = checkInStatusResponse3;
                                            String str17 = str13;
                                            NavigateToQuestionnaireData navigateToQuestionnaireData = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str17, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse5);
                                            c00302.L$0 = SpillingKt.nullOutSpilledVariable(str17);
                                            c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                            c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                            c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                            c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse5);
                                            c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                            c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                            c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                            c00302.label = 4;
                                        }
                                    }
                                    str14 = str13;
                                    checkInStatusResponse4 = checkInStatusResponse3;
                                    if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                                        navigateToReservation(diningItem3);
                                    } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                                        NavigateToQuestionnaireData navigateToQuestionnaireData2 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                                        c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                        c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                        c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                        c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                        c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                                        c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                        c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                        c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                        c00302.label = 5;
                                    } else {
                                        DynamicContent dynamicContent = locationSettingsResponse2.getDynamicContent();
                                        navigateToError(dynamicContent != null ? dynamicContent.getWalkupListGenericErrorMessage() : null);
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        navigateToError$default(this, null, 1, null);
                    } else {
                        navigateToReservation(diningItem2);
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        ResultKt.throwOnFailure(checkInStatus);
                        return Unit.INSTANCE;
                    }
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(checkInStatus);
                    return Unit.INSTANCE;
                }
                ro.x xVar2 = (ro.x) c00302.L$6;
                LocationSettingsResponse locationSettingsResponse4 = (LocationSettingsResponse) c00302.L$5;
                CheckInStatusResponse checkInStatusResponse6 = (CheckInStatusResponse) c00302.L$4;
                diningItem2 = (DiningItem) c00302.L$3;
                checkInFlowEntryPoint4 = (CheckInFlowEntryPoint) c00302.L$2;
                String str18 = (String) c00302.L$1;
                String str19 = (String) c00302.L$0;
                ResultKt.throwOnFailure(checkInStatus);
                locationSettingsResponse2 = locationSettingsResponse4;
                str12 = str18;
                str13 = str19;
                xVar = xVar2;
                checkInStatusResponse3 = checkInStatusResponse6;
                checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                diningItem3 = diningItem2;
                profile = (Profile) checkInStatus;
                if (checkInStatusResponse3 == null) {
                    navigateToError$default(this, null, 1, null);
                } else {
                    if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                        locationSettingsResponse3 = locationSettingsResponse2;
                        locationSettingsResponse2 = locationSettingsResponse3;
                        if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                            CheckInStatusResponse checkInStatusResponse7 = checkInStatusResponse3;
                            String str110 = str13;
                            NavigateToQuestionnaireData navigateToQuestionnaireData3 = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str110, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse7);
                            c00302.L$0 = SpillingKt.nullOutSpilledVariable(str110);
                            c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                            c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                            c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                            c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse7);
                            c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                            c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                            c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                            c00302.label = 4;
                        }
                        return coroutine_suspended;
                    }
                    str14 = str13;
                    checkInStatusResponse4 = checkInStatusResponse3;
                    if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                        navigateToReservation(diningItem3);
                    } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                        NavigateToQuestionnaireData navigateToQuestionnaireData4 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                        c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                        c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                        c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                        c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                        c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                        c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                        c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                        c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                        c00302.label = 5;
                    } else {
                        DynamicContent dynamicContent2 = locationSettingsResponse2.getDynamicContent();
                        navigateToError(dynamicContent2 != null ? dynamicContent2.getWalkupListGenericErrorMessage() : null);
                    }
                }
                return Unit.INSTANCE;
            }
            diningItem4 = (DiningItem) c00302.L$3;
            checkInFlowEntryPoint3 = (CheckInFlowEntryPoint) c00302.L$2;
            str4 = (String) c00302.L$1;
            String str20 = (String) c00302.L$0;
            try {
                ResultKt.throwOnFailure(checkInStatus);
                str3 = str20;
                str10 = str4;
                try {
                    checkInStatusResponse = (CheckInStatusResponse) checkInStatus;
                    PreCheckInEventRecorder preCheckInEventRecorder = this.eventRecorder;
                    reservationDetails = checkInStatusResponse.getReservationDetails();
                    if (reservationDetails != null || (status = reservationDetails.getStatus()) == null) {
                        strName = null;
                    } else {
                        strName = status.name();
                    }
                    DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper = this.eventRecorderResourceWrapper;
                    if (str10 == null) {
                        str11 = "";
                    } else {
                        str11 = str10;
                    }
                    preCheckInEventRecorder.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Success(null, null, str3, str10, strName, dineCheckInEventRecorderResourceWrapper.getStatusCheckInSuccessDescription(str11), 3, null));
                    str7 = str10;
                } catch (Exception e) {
                    e = e;
                    str6 = str3;
                    str5 = str10;
                    this.eventRecorder.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Failure(null, null, PreCheckInEventRecorder.ErrorType.FetchCheckInStatus, z.a(e), str6, str5, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureDescription(), 3, null));
                    checkInStatusResponse = null;
                    str3 = str6;
                    str7 = str5;
                }
            } catch (Exception e2) {
                e = e2;
                str5 = str4;
                str6 = str20;
                this.eventRecorder.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Failure(null, null, PreCheckInEventRecorder.ErrorType.FetchCheckInStatus, z.a(e), str6, str5, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureDescription(), 3, null));
                checkInStatusResponse = null;
                str3 = str6;
                str7 = str5;
                CheckInApiManager checkInApiManager = this.checkInApiManager;
                String facilityId2 = diningItem4.getFacilityId();
                c00302.L$0 = str3;
                c00302.L$1 = str7;
                c00302.L$2 = checkInFlowEntryPoint3;
                c00302.L$3 = diningItem4;
                c00302.L$4 = checkInStatusResponse;
                c00302.label = 2;
                locationSettings = checkInApiManager.getLocationSettings(facilityId2, c00302);
                if (locationSettings != coroutine_suspended) {
                    DiningItem diningItem6 = diningItem4;
                    checkInStatusResponse2 = checkInStatusResponse;
                    checkInStatus = locationSettings;
                    diningItem2 = diningItem6;
                    checkInFlowEntryPoint4 = checkInFlowEntryPoint3;
                    str8 = str7;
                    str9 = str3;
                    locationSettingsResponse = (LocationSettingsResponse) checkInStatus;
                    if (locationSettingsResponse.getCheckinEnabled()) {
                        DineReservationDataProvider dineReservationDataProvider3 = this.dineReservationDataProvider;
                        String facilityId3 = diningItem2.getFacilityId();
                        Intrinsics.checkNotNullExpressionValue(facilityId3, "getFacilityId(...)");
                        finderItem = dineReservationDataProvider3.getFinderItem(facilityId3);
                        if (finderItem != null) {
                            DineReservationDataProvider dineReservationDataProvider4 = this.dineReservationDataProvider;
                            c00302.L$0 = str9;
                            c00302.L$1 = str8;
                            c00302.L$2 = checkInFlowEntryPoint4;
                            c00302.L$3 = diningItem2;
                            c00302.L$4 = checkInStatusResponse2;
                            c00302.L$5 = locationSettingsResponse;
                            c00302.L$6 = finderItem;
                            c00302.label = 3;
                            objRetrieveProfileInfo = dineReservationDataProvider4.retrieveProfileInfo(c00302);
                            if (objRetrieveProfileInfo != coroutine_suspended) {
                                locationSettingsResponse2 = locationSettingsResponse;
                                str12 = str8;
                                str13 = str9;
                                xVar = finderItem;
                                checkInStatusResponse3 = checkInStatusResponse2;
                                checkInStatus = objRetrieveProfileInfo;
                                checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                                diningItem3 = diningItem2;
                                profile = (Profile) checkInStatus;
                                if (checkInStatusResponse3 == null) {
                                    navigateToError$default(this, null, 1, null);
                                } else {
                                    if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                                        locationSettingsResponse3 = locationSettingsResponse2;
                                        locationSettingsResponse2 = locationSettingsResponse3;
                                        if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                                            CheckInStatusResponse checkInStatusResponse8 = checkInStatusResponse3;
                                            String str111 = str13;
                                            NavigateToQuestionnaireData navigateToQuestionnaireData5 = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str111, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse8);
                                            c00302.L$0 = SpillingKt.nullOutSpilledVariable(str111);
                                            c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                            c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                            c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                            c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse8);
                                            c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                            c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                            c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                            c00302.label = 4;
                                        }
                                    }
                                    str14 = str13;
                                    checkInStatusResponse4 = checkInStatusResponse3;
                                    if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                                        navigateToReservation(diningItem3);
                                    } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                                        NavigateToQuestionnaireData navigateToQuestionnaireData6 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                                        c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                        c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                        c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                        c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                        c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                                        c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                        c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                        c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                        c00302.label = 5;
                                    } else {
                                        DynamicContent dynamicContent3 = locationSettingsResponse2.getDynamicContent();
                                        navigateToError(dynamicContent3 != null ? dynamicContent3.getWalkupListGenericErrorMessage() : null);
                                    }
                                }
                            }
                        } else {
                            navigateToError$default(this, null, 1, null);
                        }
                    } else {
                        navigateToReservation(diningItem2);
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            CheckInApiManager checkInApiManager2 = this.checkInApiManager;
            String facilityId4 = diningItem4.getFacilityId();
            c00302.L$0 = str3;
            c00302.L$1 = str7;
            c00302.L$2 = checkInFlowEntryPoint3;
            c00302.L$3 = diningItem4;
            c00302.L$4 = checkInStatusResponse;
            c00302.label = 2;
            locationSettings = checkInApiManager2.getLocationSettings(facilityId4, c00302);
            if (locationSettings != coroutine_suspended) {
                DiningItem diningItem7 = diningItem4;
                checkInStatusResponse2 = checkInStatusResponse;
                checkInStatus = locationSettings;
                diningItem2 = diningItem7;
                checkInFlowEntryPoint4 = checkInFlowEntryPoint3;
                str8 = str7;
                str9 = str3;
                locationSettingsResponse = (LocationSettingsResponse) checkInStatus;
                if (locationSettingsResponse.getCheckinEnabled()) {
                    DineReservationDataProvider dineReservationDataProvider5 = this.dineReservationDataProvider;
                    String facilityId5 = diningItem2.getFacilityId();
                    Intrinsics.checkNotNullExpressionValue(facilityId5, "getFacilityId(...)");
                    finderItem = dineReservationDataProvider5.getFinderItem(facilityId5);
                    if (finderItem != null) {
                        DineReservationDataProvider dineReservationDataProvider6 = this.dineReservationDataProvider;
                        c00302.L$0 = str9;
                        c00302.L$1 = str8;
                        c00302.L$2 = checkInFlowEntryPoint4;
                        c00302.L$3 = diningItem2;
                        c00302.L$4 = checkInStatusResponse2;
                        c00302.L$5 = locationSettingsResponse;
                        c00302.L$6 = finderItem;
                        c00302.label = 3;
                        objRetrieveProfileInfo = dineReservationDataProvider6.retrieveProfileInfo(c00302);
                        if (objRetrieveProfileInfo != coroutine_suspended) {
                            locationSettingsResponse2 = locationSettingsResponse;
                            str12 = str8;
                            str13 = str9;
                            xVar = finderItem;
                            checkInStatusResponse3 = checkInStatusResponse2;
                            checkInStatus = objRetrieveProfileInfo;
                            checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                            diningItem3 = diningItem2;
                            profile = (Profile) checkInStatus;
                            if (checkInStatusResponse3 == null) {
                                navigateToError$default(this, null, 1, null);
                            } else {
                                if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                                    locationSettingsResponse3 = locationSettingsResponse2;
                                    locationSettingsResponse2 = locationSettingsResponse3;
                                    if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                                        CheckInStatusResponse checkInStatusResponse9 = checkInStatusResponse3;
                                        String str112 = str13;
                                        NavigateToQuestionnaireData navigateToQuestionnaireData7 = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str112, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse9);
                                        c00302.L$0 = SpillingKt.nullOutSpilledVariable(str112);
                                        c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                        c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                        c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                        c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse9);
                                        c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                        c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                        c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                        c00302.label = 4;
                                    }
                                }
                                str14 = str13;
                                checkInStatusResponse4 = checkInStatusResponse3;
                                if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                                    navigateToReservation(diningItem3);
                                } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                                    NavigateToQuestionnaireData navigateToQuestionnaireData8 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                                    c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                    c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                    c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                    c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                    c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                                    c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                    c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                    c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                    c00302.label = 5;
                                } else {
                                    DynamicContent dynamicContent4 = locationSettingsResponse2.getDynamicContent();
                                    navigateToError(dynamicContent4 != null ? dynamicContent4.getWalkupListGenericErrorMessage() : null);
                                }
                            }
                        }
                    } else {
                        navigateToError$default(this, null, 1, null);
                    }
                } else {
                    navigateToReservation(diningItem2);
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(checkInStatus);
        this.eventRecorder.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Begin(null, null, str, str2, this.eventRecorderResourceWrapper.getGetStatusCheckInBeginDescription(), 3, null));
        try {
            CheckInApiManager checkInApiManager3 = this.checkInApiManager;
            String confirmationNumber = diningItem4.getConfirmationNumber();
            Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
            str3 = str;
            try {
                c00302.L$0 = str3;
                str4 = str2;
                try {
                    c00302.L$1 = str4;
                    checkInFlowEntryPoint2 = checkInFlowEntryPoint;
                    try {
                        c00302.L$2 = checkInFlowEntryPoint2;
                        c00302.L$3 = diningItem4;
                        c00302.label = 1;
                        checkInStatus = checkInApiManager3.getCheckInStatus(confirmationNumber, diningItem4, c00302);
                        if (checkInStatus != coroutine_suspended) {
                            checkInFlowEntryPoint3 = checkInFlowEntryPoint2;
                            str10 = str4;
                            checkInStatusResponse = (CheckInStatusResponse) checkInStatus;
                            PreCheckInEventRecorder preCheckInEventRecorder2 = this.eventRecorder;
                            reservationDetails = checkInStatusResponse.getReservationDetails();
                            if (reservationDetails != null) {
                                strName = null;
                            } else {
                                strName = null;
                            }
                            DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper2 = this.eventRecorderResourceWrapper;
                            if (str10 == null) {
                                str11 = "";
                            } else {
                                str11 = str10;
                            }
                            preCheckInEventRecorder2.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Success(null, null, str3, str10, strName, dineCheckInEventRecorderResourceWrapper2.getStatusCheckInSuccessDescription(str11), 3, null));
                            str7 = str10;
                            CheckInApiManager checkInApiManager4 = this.checkInApiManager;
                            String facilityId6 = diningItem4.getFacilityId();
                            c00302.L$0 = str3;
                            c00302.L$1 = str7;
                            c00302.L$2 = checkInFlowEntryPoint3;
                            c00302.L$3 = diningItem4;
                            c00302.L$4 = checkInStatusResponse;
                            c00302.label = 2;
                            locationSettings = checkInApiManager4.getLocationSettings(facilityId6, c00302);
                            if (locationSettings != coroutine_suspended) {
                                DiningItem diningItem8 = diningItem4;
                                checkInStatusResponse2 = checkInStatusResponse;
                                checkInStatus = locationSettings;
                                diningItem2 = diningItem8;
                                checkInFlowEntryPoint4 = checkInFlowEntryPoint3;
                                str8 = str7;
                                str9 = str3;
                                locationSettingsResponse = (LocationSettingsResponse) checkInStatus;
                                if (locationSettingsResponse.getCheckinEnabled()) {
                                    DineReservationDataProvider dineReservationDataProvider7 = this.dineReservationDataProvider;
                                    String facilityId7 = diningItem2.getFacilityId();
                                    Intrinsics.checkNotNullExpressionValue(facilityId7, "getFacilityId(...)");
                                    finderItem = dineReservationDataProvider7.getFinderItem(facilityId7);
                                    if (finderItem != null) {
                                        DineReservationDataProvider dineReservationDataProvider8 = this.dineReservationDataProvider;
                                        c00302.L$0 = str9;
                                        c00302.L$1 = str8;
                                        c00302.L$2 = checkInFlowEntryPoint4;
                                        c00302.L$3 = diningItem2;
                                        c00302.L$4 = checkInStatusResponse2;
                                        c00302.L$5 = locationSettingsResponse;
                                        c00302.L$6 = finderItem;
                                        c00302.label = 3;
                                        objRetrieveProfileInfo = dineReservationDataProvider8.retrieveProfileInfo(c00302);
                                        if (objRetrieveProfileInfo != coroutine_suspended) {
                                            locationSettingsResponse2 = locationSettingsResponse;
                                            str12 = str8;
                                            str13 = str9;
                                            xVar = finderItem;
                                            checkInStatusResponse3 = checkInStatusResponse2;
                                            checkInStatus = objRetrieveProfileInfo;
                                            checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                                            diningItem3 = diningItem2;
                                            profile = (Profile) checkInStatus;
                                            if (checkInStatusResponse3 == null) {
                                                navigateToError$default(this, null, 1, null);
                                            } else {
                                                if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                                                    locationSettingsResponse3 = locationSettingsResponse2;
                                                    locationSettingsResponse2 = locationSettingsResponse3;
                                                    if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                                                        CheckInStatusResponse checkInStatusResponse10 = checkInStatusResponse3;
                                                        String str113 = str13;
                                                        NavigateToQuestionnaireData navigateToQuestionnaireData9 = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str113, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse10);
                                                        c00302.L$0 = SpillingKt.nullOutSpilledVariable(str113);
                                                        c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                                        c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                                        c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                                        c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse10);
                                                        c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                                        c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                                        c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                                        c00302.label = 4;
                                                    }
                                                }
                                                str14 = str13;
                                                checkInStatusResponse4 = checkInStatusResponse3;
                                                if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                                                    navigateToReservation(diningItem3);
                                                } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                                                    NavigateToQuestionnaireData navigateToQuestionnaireData10 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                                                    c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                                    c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                                    c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                                    c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                                    c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                                                    c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                                    c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                                    c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                                    c00302.label = 5;
                                                } else {
                                                    DynamicContent dynamicContent5 = locationSettingsResponse2.getDynamicContent();
                                                    navigateToError(dynamicContent5 != null ? dynamicContent5.getWalkupListGenericErrorMessage() : null);
                                                }
                                            }
                                        }
                                    } else {
                                        navigateToError$default(this, null, 1, null);
                                    }
                                } else {
                                    navigateToReservation(diningItem2);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str5 = str4;
                        checkInFlowEntryPoint3 = checkInFlowEntryPoint2;
                        str6 = str3;
                        this.eventRecorder.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Failure(null, null, PreCheckInEventRecorder.ErrorType.FetchCheckInStatus, z.a(e), str6, str5, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureDescription(), 3, null));
                        checkInStatusResponse = null;
                        str3 = str6;
                        str7 = str5;
                        CheckInApiManager checkInApiManager5 = this.checkInApiManager;
                        String facilityId8 = diningItem4.getFacilityId();
                        c00302.L$0 = str3;
                        c00302.L$1 = str7;
                        c00302.L$2 = checkInFlowEntryPoint3;
                        c00302.L$3 = diningItem4;
                        c00302.L$4 = checkInStatusResponse;
                        c00302.label = 2;
                        locationSettings = checkInApiManager5.getLocationSettings(facilityId8, c00302);
                        if (locationSettings != coroutine_suspended) {
                            DiningItem diningItem9 = diningItem4;
                            checkInStatusResponse2 = checkInStatusResponse;
                            checkInStatus = locationSettings;
                            diningItem2 = diningItem9;
                            checkInFlowEntryPoint4 = checkInFlowEntryPoint3;
                            str8 = str7;
                            str9 = str3;
                            locationSettingsResponse = (LocationSettingsResponse) checkInStatus;
                            if (locationSettingsResponse.getCheckinEnabled()) {
                                DineReservationDataProvider dineReservationDataProvider9 = this.dineReservationDataProvider;
                                String facilityId9 = diningItem2.getFacilityId();
                                Intrinsics.checkNotNullExpressionValue(facilityId9, "getFacilityId(...)");
                                finderItem = dineReservationDataProvider9.getFinderItem(facilityId9);
                                if (finderItem != null) {
                                    DineReservationDataProvider dineReservationDataProvider10 = this.dineReservationDataProvider;
                                    c00302.L$0 = str9;
                                    c00302.L$1 = str8;
                                    c00302.L$2 = checkInFlowEntryPoint4;
                                    c00302.L$3 = diningItem2;
                                    c00302.L$4 = checkInStatusResponse2;
                                    c00302.L$5 = locationSettingsResponse;
                                    c00302.L$6 = finderItem;
                                    c00302.label = 3;
                                    objRetrieveProfileInfo = dineReservationDataProvider10.retrieveProfileInfo(c00302);
                                    if (objRetrieveProfileInfo != coroutine_suspended) {
                                        locationSettingsResponse2 = locationSettingsResponse;
                                        str12 = str8;
                                        str13 = str9;
                                        xVar = finderItem;
                                        checkInStatusResponse3 = checkInStatusResponse2;
                                        checkInStatus = objRetrieveProfileInfo;
                                        checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                                        diningItem3 = diningItem2;
                                        profile = (Profile) checkInStatus;
                                        if (checkInStatusResponse3 == null) {
                                            navigateToError$default(this, null, 1, null);
                                        } else {
                                            if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                                                locationSettingsResponse3 = locationSettingsResponse2;
                                                locationSettingsResponse2 = locationSettingsResponse3;
                                                if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                                                    CheckInStatusResponse checkInStatusResponse11 = checkInStatusResponse3;
                                                    String str114 = str13;
                                                    NavigateToQuestionnaireData navigateToQuestionnaireData11 = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str114, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse11);
                                                    c00302.L$0 = SpillingKt.nullOutSpilledVariable(str114);
                                                    c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                                    c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                                    c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                                    c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse11);
                                                    c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                                    c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                                    c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                                    c00302.label = 4;
                                                }
                                            }
                                            str14 = str13;
                                            checkInStatusResponse4 = checkInStatusResponse3;
                                            if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                                                navigateToReservation(diningItem3);
                                            } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                                                NavigateToQuestionnaireData navigateToQuestionnaireData12 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                                                c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                                c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                                c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                                c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                                c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                                                c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                                c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                                c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                                c00302.label = 5;
                                            } else {
                                                DynamicContent dynamicContent6 = locationSettingsResponse2.getDynamicContent();
                                                navigateToError(dynamicContent6 != null ? dynamicContent6.getWalkupListGenericErrorMessage() : null);
                                            }
                                        }
                                    }
                                } else {
                                    navigateToError$default(this, null, 1, null);
                                }
                            } else {
                                navigateToReservation(diningItem2);
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                } catch (Exception e4) {
                    e = e4;
                    checkInFlowEntryPoint2 = checkInFlowEntryPoint;
                    str5 = str4;
                    checkInFlowEntryPoint3 = checkInFlowEntryPoint2;
                    str6 = str3;
                    this.eventRecorder.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Failure(null, null, PreCheckInEventRecorder.ErrorType.FetchCheckInStatus, z.a(e), str6, str5, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureDescription(), 3, null));
                    checkInStatusResponse = null;
                    str3 = str6;
                    str7 = str5;
                    CheckInApiManager checkInApiManager6 = this.checkInApiManager;
                    String facilityId10 = diningItem4.getFacilityId();
                    c00302.L$0 = str3;
                    c00302.L$1 = str7;
                    c00302.L$2 = checkInFlowEntryPoint3;
                    c00302.L$3 = diningItem4;
                    c00302.L$4 = checkInStatusResponse;
                    c00302.label = 2;
                    locationSettings = checkInApiManager6.getLocationSettings(facilityId10, c00302);
                    if (locationSettings != coroutine_suspended) {
                        DiningItem diningItem10 = diningItem4;
                        checkInStatusResponse2 = checkInStatusResponse;
                        checkInStatus = locationSettings;
                        diningItem2 = diningItem10;
                        checkInFlowEntryPoint4 = checkInFlowEntryPoint3;
                        str8 = str7;
                        str9 = str3;
                        locationSettingsResponse = (LocationSettingsResponse) checkInStatus;
                        if (locationSettingsResponse.getCheckinEnabled()) {
                            DineReservationDataProvider dineReservationDataProvider11 = this.dineReservationDataProvider;
                            String facilityId11 = diningItem2.getFacilityId();
                            Intrinsics.checkNotNullExpressionValue(facilityId11, "getFacilityId(...)");
                            finderItem = dineReservationDataProvider11.getFinderItem(facilityId11);
                            if (finderItem != null) {
                                DineReservationDataProvider dineReservationDataProvider12 = this.dineReservationDataProvider;
                                c00302.L$0 = str9;
                                c00302.L$1 = str8;
                                c00302.L$2 = checkInFlowEntryPoint4;
                                c00302.L$3 = diningItem2;
                                c00302.L$4 = checkInStatusResponse2;
                                c00302.L$5 = locationSettingsResponse;
                                c00302.L$6 = finderItem;
                                c00302.label = 3;
                                objRetrieveProfileInfo = dineReservationDataProvider12.retrieveProfileInfo(c00302);
                                if (objRetrieveProfileInfo != coroutine_suspended) {
                                    locationSettingsResponse2 = locationSettingsResponse;
                                    str12 = str8;
                                    str13 = str9;
                                    xVar = finderItem;
                                    checkInStatusResponse3 = checkInStatusResponse2;
                                    checkInStatus = objRetrieveProfileInfo;
                                    checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                                    diningItem3 = diningItem2;
                                    profile = (Profile) checkInStatus;
                                    if (checkInStatusResponse3 == null) {
                                        navigateToError$default(this, null, 1, null);
                                    } else {
                                        if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                                            locationSettingsResponse3 = locationSettingsResponse2;
                                            locationSettingsResponse2 = locationSettingsResponse3;
                                            if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                                                CheckInStatusResponse checkInStatusResponse12 = checkInStatusResponse3;
                                                String str115 = str13;
                                                NavigateToQuestionnaireData navigateToQuestionnaireData13 = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str115, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse12);
                                                c00302.L$0 = SpillingKt.nullOutSpilledVariable(str115);
                                                c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                                c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                                c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                                c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse12);
                                                c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                                c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                                c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                                c00302.label = 4;
                                            }
                                        }
                                        str14 = str13;
                                        checkInStatusResponse4 = checkInStatusResponse3;
                                        if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                                            navigateToReservation(diningItem3);
                                        } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                                            NavigateToQuestionnaireData navigateToQuestionnaireData14 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                                            c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                            c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                            c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                            c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                            c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                                            c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                            c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                            c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                            c00302.label = 5;
                                        } else {
                                            DynamicContent dynamicContent7 = locationSettingsResponse2.getDynamicContent();
                                            navigateToError(dynamicContent7 != null ? dynamicContent7.getWalkupListGenericErrorMessage() : null);
                                        }
                                    }
                                }
                            } else {
                                navigateToError$default(this, null, 1, null);
                            }
                        } else {
                            navigateToReservation(diningItem2);
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
            } catch (Exception e5) {
                e = e5;
                str4 = str2;
                checkInFlowEntryPoint2 = checkInFlowEntryPoint;
                str5 = str4;
                checkInFlowEntryPoint3 = checkInFlowEntryPoint2;
                str6 = str3;
                this.eventRecorder.getCheckInStatus(new PreCheckInEventRecorder.GetCheckInStatus.Failure(null, null, PreCheckInEventRecorder.ErrorType.FetchCheckInStatus, z.a(e), str6, str5, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureDescription(), 3, null));
                checkInStatusResponse = null;
                str3 = str6;
                str7 = str5;
                CheckInApiManager checkInApiManager7 = this.checkInApiManager;
                String facilityId12 = diningItem4.getFacilityId();
                c00302.L$0 = str3;
                c00302.L$1 = str7;
                c00302.L$2 = checkInFlowEntryPoint3;
                c00302.L$3 = diningItem4;
                c00302.L$4 = checkInStatusResponse;
                c00302.label = 2;
                locationSettings = checkInApiManager7.getLocationSettings(facilityId12, c00302);
                if (locationSettings != coroutine_suspended) {
                    DiningItem diningItem11 = diningItem4;
                    checkInStatusResponse2 = checkInStatusResponse;
                    checkInStatus = locationSettings;
                    diningItem2 = diningItem11;
                    checkInFlowEntryPoint4 = checkInFlowEntryPoint3;
                    str8 = str7;
                    str9 = str3;
                    locationSettingsResponse = (LocationSettingsResponse) checkInStatus;
                    if (locationSettingsResponse.getCheckinEnabled()) {
                        DineReservationDataProvider dineReservationDataProvider13 = this.dineReservationDataProvider;
                        String facilityId13 = diningItem2.getFacilityId();
                        Intrinsics.checkNotNullExpressionValue(facilityId13, "getFacilityId(...)");
                        finderItem = dineReservationDataProvider13.getFinderItem(facilityId13);
                        if (finderItem != null) {
                            DineReservationDataProvider dineReservationDataProvider14 = this.dineReservationDataProvider;
                            c00302.L$0 = str9;
                            c00302.L$1 = str8;
                            c00302.L$2 = checkInFlowEntryPoint4;
                            c00302.L$3 = diningItem2;
                            c00302.L$4 = checkInStatusResponse2;
                            c00302.L$5 = locationSettingsResponse;
                            c00302.L$6 = finderItem;
                            c00302.label = 3;
                            objRetrieveProfileInfo = dineReservationDataProvider14.retrieveProfileInfo(c00302);
                            if (objRetrieveProfileInfo != coroutine_suspended) {
                                locationSettingsResponse2 = locationSettingsResponse;
                                str12 = str8;
                                str13 = str9;
                                xVar = finderItem;
                                checkInStatusResponse3 = checkInStatusResponse2;
                                checkInStatus = objRetrieveProfileInfo;
                                checkInFlowEntryPoint5 = checkInFlowEntryPoint4;
                                diningItem3 = diningItem2;
                                profile = (Profile) checkInStatus;
                                if (checkInStatusResponse3 == null) {
                                    navigateToError$default(this, null, 1, null);
                                } else {
                                    if (checkInStatusResponse3.getCheckinDetails().getCheckinEnabled()) {
                                        locationSettingsResponse3 = locationSettingsResponse2;
                                        locationSettingsResponse2 = locationSettingsResponse3;
                                        if (CheckInDiningItemExtKt.isEligibleForCheckIn(diningItem3, checkInStatusResponse3, xVar, this.time, this.locationMonitor, this.dineCheckInConfiguration, locationSettingsResponse3)) {
                                            CheckInStatusResponse checkInStatusResponse13 = checkInStatusResponse3;
                                            String str116 = str13;
                                            NavigateToQuestionnaireData navigateToQuestionnaireData15 = new NavigateToQuestionnaireData(diningItem3, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str116, str12, QuestionnaireType.CHECK_IN, checkInStatusResponse13);
                                            c00302.L$0 = SpillingKt.nullOutSpilledVariable(str116);
                                            c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                            c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                            c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                            c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse13);
                                            c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                            c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                            c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                            c00302.label = 4;
                                        }
                                    }
                                    str14 = str13;
                                    checkInStatusResponse4 = checkInStatusResponse3;
                                    if (CheckInDiningItemExtKt.isWithinCheckInWindow(diningItem3, this.time, Boxing.boxInt(locationSettingsResponse2.getCheckinSettings().getWindowTimeBeforeInMinutes()))) {
                                        navigateToReservation(diningItem3);
                                    } else if (locationSettingsResponse2.getWalkupSettings().getWalkupEnabled()) {
                                        NavigateToQuestionnaireData navigateToQuestionnaireData16 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint5, str14, str12, QuestionnaireType.WALK_UP, null, 256, null);
                                        c00302.L$0 = SpillingKt.nullOutSpilledVariable(str14);
                                        c00302.L$1 = SpillingKt.nullOutSpilledVariable(str12);
                                        c00302.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint5);
                                        c00302.L$3 = SpillingKt.nullOutSpilledVariable(diningItem3);
                                        c00302.L$4 = SpillingKt.nullOutSpilledVariable(checkInStatusResponse4);
                                        c00302.L$5 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse2);
                                        c00302.L$6 = SpillingKt.nullOutSpilledVariable(xVar);
                                        c00302.L$7 = SpillingKt.nullOutSpilledVariable(profile);
                                        c00302.label = 5;
                                    } else {
                                        DynamicContent dynamicContent8 = locationSettingsResponse2.getDynamicContent();
                                        navigateToError(dynamicContent8 != null ? dynamicContent8.getWalkupListGenericErrorMessage() : null);
                                    }
                                }
                            }
                        } else {
                            navigateToError$default(this, null, 1, null);
                        }
                    } else {
                        navigateToReservation(diningItem2);
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
        } catch (Exception e6) {
            e = e6;
            str3 = str;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0133, code lost:
    
        if (navigateToQuestionnaireFlow(r12, r7, r3) == r4) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reservationNotFound(String str, String str2, CheckInFlowEntryPoint checkInFlowEntryPoint, String str3, Continuation<? super Unit> continuation) {
        C00311 c00311;
        String str4;
        CheckInFlowEntryPoint checkInFlowEntryPoint2;
        String str5;
        String str6;
        ro.x finderItem;
        LocationSettingsResponse locationSettingsResponse;
        String str7;
        CheckInFlowEntryPoint checkInFlowEntryPoint3;
        ro.x xVar;
        String str8;
        if (continuation instanceof C00311) {
            c00311 = (C00311) continuation;
            int i = c00311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00311.label = i - Integer.MIN_VALUE;
            } else {
                c00311 = new C00311(continuation);
            }
        } else {
            c00311 = new C00311(continuation);
        }
        Object locationSettings = c00311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00311.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(locationSettings);
            if (str != null) {
                CheckInApiManager checkInApiManager = this.checkInApiManager;
                c00311.L$0 = str;
                str4 = str2;
                c00311.L$1 = str4;
                checkInFlowEntryPoint2 = checkInFlowEntryPoint;
                c00311.L$2 = checkInFlowEntryPoint2;
                c00311.L$3 = str3;
                c00311.label = 1;
                locationSettings = checkInApiManager.getLocationSettings(str, c00311);
                if (locationSettings != coroutine_suspended) {
                    str5 = str;
                    str6 = str3;
                }
                return coroutine_suspended;
            }
            navigateToRestaurantDetailOrError(str);
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            str6 = (String) c00311.L$3;
            CheckInFlowEntryPoint checkInFlowEntryPoint4 = (CheckInFlowEntryPoint) c00311.L$2;
            String str9 = (String) c00311.L$1;
            str5 = (String) c00311.L$0;
            ResultKt.throwOnFailure(locationSettings);
            checkInFlowEntryPoint2 = checkInFlowEntryPoint4;
            str4 = str9;
        } else if (i2 == 2) {
            ro.x xVar2 = (ro.x) c00311.L$5;
            LocationSettingsResponse locationSettingsResponse2 = (LocationSettingsResponse) c00311.L$4;
            str8 = (String) c00311.L$3;
            CheckInFlowEntryPoint checkInFlowEntryPoint5 = (CheckInFlowEntryPoint) c00311.L$2;
            String str10 = (String) c00311.L$1;
            str5 = (String) c00311.L$0;
            ResultKt.throwOnFailure(locationSettings);
            xVar = xVar2;
            locationSettingsResponse = locationSettingsResponse2;
            checkInFlowEntryPoint3 = checkInFlowEntryPoint5;
            str7 = str10;
            String str11 = str5;
            Profile profile = (Profile) locationSettings;
            NavigateToQuestionnaireData navigateToQuestionnaireData = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse, profile, checkInFlowEntryPoint3, str11, str7, QuestionnaireType.WALK_UP, null, 256, null);
            c00311.L$0 = SpillingKt.nullOutSpilledVariable(str11);
            c00311.L$1 = SpillingKt.nullOutSpilledVariable(str7);
            c00311.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint3);
            c00311.L$3 = SpillingKt.nullOutSpilledVariable(str8);
            c00311.L$4 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse);
            c00311.L$5 = SpillingKt.nullOutSpilledVariable(xVar);
            c00311.L$6 = SpillingKt.nullOutSpilledVariable(profile);
            c00311.label = 3;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(locationSettings);
        }
        return Unit.INSTANCE;
        LocationSettingsResponse locationSettingsResponse3 = (LocationSettingsResponse) locationSettings;
        if (!locationSettingsResponse3.getWalkupSettings().getWalkupEnabled() || (finderItem = this.dineReservationDataProvider.getFinderItem(str5)) == null) {
            navigateToError$default(this, null, 1, null);
            return Unit.INSTANCE;
        }
        DineReservationDataProvider dineReservationDataProvider = this.dineReservationDataProvider;
        c00311.L$0 = str5;
        c00311.L$1 = str4;
        c00311.L$2 = checkInFlowEntryPoint2;
        c00311.L$3 = str6;
        c00311.L$4 = locationSettingsResponse3;
        c00311.L$5 = finderItem;
        c00311.label = 2;
        Object objRetrieveProfileInfo = dineReservationDataProvider.retrieveProfileInfo(c00311);
        if (objRetrieveProfileInfo != coroutine_suspended) {
            locationSettingsResponse = locationSettingsResponse3;
            str7 = str4;
            locationSettings = objRetrieveProfileInfo;
            checkInFlowEntryPoint3 = checkInFlowEntryPoint2;
            xVar = finderItem;
            str8 = str6;
            String str12 = str5;
            Profile profile2 = (Profile) locationSettings;
            NavigateToQuestionnaireData navigateToQuestionnaireData2 = new NavigateToQuestionnaireData(null, xVar, locationSettingsResponse, profile2, checkInFlowEntryPoint3, str12, str7, QuestionnaireType.WALK_UP, null, 256, null);
            c00311.L$0 = SpillingKt.nullOutSpilledVariable(str12);
            c00311.L$1 = SpillingKt.nullOutSpilledVariable(str7);
            c00311.L$2 = SpillingKt.nullOutSpilledVariable(checkInFlowEntryPoint3);
            c00311.L$3 = SpillingKt.nullOutSpilledVariable(str8);
            c00311.L$4 = SpillingKt.nullOutSpilledVariable(locationSettingsResponse);
            c00311.L$5 = SpillingKt.nullOutSpilledVariable(xVar);
            c00311.L$6 = SpillingKt.nullOutSpilledVariable(profile2);
            c00311.label = 3;
        }
        return coroutine_suspended;
    }

    public static /* synthetic */ void startFlow$default(PreCheckInLoadingViewModel preCheckInLoadingViewModel, String str, String str2, CheckInFlowEntryPoint checkInFlowEntryPoint, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            checkInFlowEntryPoint = CheckInFlowEntryPoint.MOBILE_APP;
        }
        if ((i & 8) != 0) {
            str3 = "";
        }
        preCheckInLoadingViewModel.startFlow(str, str2, checkInFlowEntryPoint, str3);
    }

    private final void trackEntryPointState(String facilityId, String reservationId, CheckInStatusResponse checkInStatus, CheckInSession checkInSession) {
        if (!y.b(facilityId)) {
            this.analyticsHelper.trackReadyForCheckInStateInPreCheckin(checkInStatus, checkInSession, true);
            this.analyticsHelper.trackCheckInState(checkInSession, true);
        }
        if (y.b(reservationId)) {
            return;
        }
        this.analyticsHelper.trackPushMessageState(checkInStatus);
    }

    private final void validateDestination(String facilityId, String reservationId, CheckInFlowEntryPoint checkInFlowEntryPoint, String versionForQR) {
        i.d(s1.a(this), this.dispatchers.io(), (r0) null, new C00321(checkInFlowEntryPoint, facilityId, reservationId, versionForQR, null), 2, (Object) null);
    }

    @NotNull
    public final String loadingDescription() {
        return this.copyProvider.getPreCheckInLoadingMessage();
    }

    public final void startFlow(@Nullable String facilityId, @Nullable String reservationId, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @Nullable String versionForQR) {
        Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "checkInFlowEntryPoint");
        validateDestination(facilityId, reservationId, checkInFlowEntryPoint, versionForQR);
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b$\u0010%Jt\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b(\u0010 J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010 R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b<\u0010 R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\b>\u0010#R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010%¨\u0006A"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingViewModel$NavigateToQuestionnaireData;", "", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "upcomingReservation", "Lro/x;", "finderItem", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettingsResponse", "Lcom/disney/wdpro/service/model/Profile;", "profile", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "checkInFlowEntryPoint", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "questionnaireType", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "checkInStatus", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;)V", "component1", "()Lcom/disney/wdpro/service/model/dining/DiningItem;", "component2", "()Lro/x;", "component3", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "component4", "()Lcom/disney/wdpro/service/model/Profile;", "component5", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "component6", "()Ljava/lang/String;", "component7", "component8", "()Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "component9", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "copy", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;)Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingViewModel$NavigateToQuestionnaireData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "getUpcomingReservation", "Lro/x;", "getFinderItem", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "getLocationSettingsResponse", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "getCheckInFlowEntryPoint", "Ljava/lang/String;", "getFacilityId", "getReservationId", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "getQuestionnaireType", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "getCheckInStatus", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateToQuestionnaireData {
        public static final int $stable = 8;

        @NotNull
        private final CheckInFlowEntryPoint checkInFlowEntryPoint;

        @Nullable
        private final CheckInStatusResponse checkInStatus;

        @Nullable
        private final String facilityId;

        @NotNull
        private final ro.x finderItem;

        @NotNull
        private final LocationSettingsResponse locationSettingsResponse;

        @Nullable
        private final Profile profile;

        @NotNull
        private final QuestionnaireType questionnaireType;

        @Nullable
        private final String reservationId;

        @Nullable
        private final DiningItem upcomingReservation;

        public NavigateToQuestionnaireData(@Nullable DiningItem diningItem, @NotNull ro.x xVar, @NotNull LocationSettingsResponse locationSettingsResponse, @Nullable Profile profile, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @Nullable String str, @Nullable String str2, @NotNull QuestionnaireType questionnaireType, @Nullable CheckInStatusResponse checkInStatusResponse) {
            Intrinsics.checkNotNullParameter(xVar, "finderItem");
            Intrinsics.checkNotNullParameter(locationSettingsResponse, "locationSettingsResponse");
            Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "checkInFlowEntryPoint");
            Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
            this.upcomingReservation = diningItem;
            this.finderItem = xVar;
            this.locationSettingsResponse = locationSettingsResponse;
            this.profile = profile;
            this.checkInFlowEntryPoint = checkInFlowEntryPoint;
            this.facilityId = str;
            this.reservationId = str2;
            this.questionnaireType = questionnaireType;
            this.checkInStatus = checkInStatusResponse;
        }

        public static /* synthetic */ NavigateToQuestionnaireData copy$default(NavigateToQuestionnaireData navigateToQuestionnaireData, DiningItem diningItem, ro.x xVar, LocationSettingsResponse locationSettingsResponse, Profile profile, CheckInFlowEntryPoint checkInFlowEntryPoint, String str, String str2, QuestionnaireType questionnaireType, CheckInStatusResponse checkInStatusResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                diningItem = navigateToQuestionnaireData.upcomingReservation;
            }
            if ((i & 2) != 0) {
                xVar = navigateToQuestionnaireData.finderItem;
            }
            if ((i & 4) != 0) {
                locationSettingsResponse = navigateToQuestionnaireData.locationSettingsResponse;
            }
            if ((i & 8) != 0) {
                profile = navigateToQuestionnaireData.profile;
            }
            if ((i & 16) != 0) {
                checkInFlowEntryPoint = navigateToQuestionnaireData.checkInFlowEntryPoint;
            }
            if ((i & 32) != 0) {
                str = navigateToQuestionnaireData.facilityId;
            }
            if ((i & 64) != 0) {
                str2 = navigateToQuestionnaireData.reservationId;
            }
            if ((i & 128) != 0) {
                questionnaireType = navigateToQuestionnaireData.questionnaireType;
            }
            if ((i & 256) != 0) {
                checkInStatusResponse = navigateToQuestionnaireData.checkInStatus;
            }
            QuestionnaireType questionnaireType2 = questionnaireType;
            CheckInStatusResponse checkInStatusResponse2 = checkInStatusResponse;
            String str3 = str;
            String str4 = str2;
            CheckInFlowEntryPoint checkInFlowEntryPoint2 = checkInFlowEntryPoint;
            LocationSettingsResponse locationSettingsResponse2 = locationSettingsResponse;
            return navigateToQuestionnaireData.copy(diningItem, xVar, locationSettingsResponse2, profile, checkInFlowEntryPoint2, str3, str4, questionnaireType2, checkInStatusResponse2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DiningItem getUpcomingReservation() {
            return this.upcomingReservation;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ro.x getFinderItem() {
            return this.finderItem;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocationSettingsResponse getLocationSettingsResponse() {
            return this.locationSettingsResponse;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Profile getProfile() {
            return this.profile;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final CheckInFlowEntryPoint getCheckInFlowEntryPoint() {
            return this.checkInFlowEntryPoint;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getReservationId() {
            return this.reservationId;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final QuestionnaireType getQuestionnaireType() {
            return this.questionnaireType;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final CheckInStatusResponse getCheckInStatus() {
            return this.checkInStatus;
        }

        @NotNull
        public final NavigateToQuestionnaireData copy(@Nullable DiningItem upcomingReservation, @NotNull ro.x finderItem, @NotNull LocationSettingsResponse locationSettingsResponse, @Nullable Profile profile, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @Nullable String facilityId, @Nullable String reservationId, @NotNull QuestionnaireType questionnaireType, @Nullable CheckInStatusResponse checkInStatus) {
            Intrinsics.checkNotNullParameter(finderItem, "finderItem");
            Intrinsics.checkNotNullParameter(locationSettingsResponse, "locationSettingsResponse");
            Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "checkInFlowEntryPoint");
            Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
            return new NavigateToQuestionnaireData(upcomingReservation, finderItem, locationSettingsResponse, profile, checkInFlowEntryPoint, facilityId, reservationId, questionnaireType, checkInStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToQuestionnaireData)) {
                return false;
            }
            NavigateToQuestionnaireData navigateToQuestionnaireData = (NavigateToQuestionnaireData) other;
            return Intrinsics.areEqual(this.upcomingReservation, navigateToQuestionnaireData.upcomingReservation) && Intrinsics.areEqual(this.finderItem, navigateToQuestionnaireData.finderItem) && Intrinsics.areEqual(this.locationSettingsResponse, navigateToQuestionnaireData.locationSettingsResponse) && Intrinsics.areEqual(this.profile, navigateToQuestionnaireData.profile) && this.checkInFlowEntryPoint == navigateToQuestionnaireData.checkInFlowEntryPoint && Intrinsics.areEqual(this.facilityId, navigateToQuestionnaireData.facilityId) && Intrinsics.areEqual(this.reservationId, navigateToQuestionnaireData.reservationId) && this.questionnaireType == navigateToQuestionnaireData.questionnaireType && Intrinsics.areEqual(this.checkInStatus, navigateToQuestionnaireData.checkInStatus);
        }

        @NotNull
        public final CheckInFlowEntryPoint getCheckInFlowEntryPoint() {
            return this.checkInFlowEntryPoint;
        }

        @Nullable
        public final CheckInStatusResponse getCheckInStatus() {
            return this.checkInStatus;
        }

        @Nullable
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        public final ro.x getFinderItem() {
            return this.finderItem;
        }

        @NotNull
        public final LocationSettingsResponse getLocationSettingsResponse() {
            return this.locationSettingsResponse;
        }

        @Nullable
        public final Profile getProfile() {
            return this.profile;
        }

        @NotNull
        public final QuestionnaireType getQuestionnaireType() {
            return this.questionnaireType;
        }

        @Nullable
        public final String getReservationId() {
            return this.reservationId;
        }

        @Nullable
        public final DiningItem getUpcomingReservation() {
            return this.upcomingReservation;
        }

        public int hashCode() {
            DiningItem diningItem = this.upcomingReservation;
            int iHashCode = (((((diningItem == null ? 0 : diningItem.hashCode()) * 31) + this.finderItem.hashCode()) * 31) + this.locationSettingsResponse.hashCode()) * 31;
            Profile profile = this.profile;
            int iHashCode2 = (((iHashCode + (profile == null ? 0 : profile.hashCode())) * 31) + this.checkInFlowEntryPoint.hashCode()) * 31;
            String str = this.facilityId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.reservationId;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.questionnaireType.hashCode()) * 31;
            CheckInStatusResponse checkInStatusResponse = this.checkInStatus;
            return iHashCode4 + (checkInStatusResponse != null ? checkInStatusResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NavigateToQuestionnaireData(upcomingReservation=" + this.upcomingReservation + ", finderItem=" + this.finderItem + ", locationSettingsResponse=" + this.locationSettingsResponse + ", profile=" + this.profile + ", checkInFlowEntryPoint=" + this.checkInFlowEntryPoint + ", facilityId=" + this.facilityId + ", reservationId=" + this.reservationId + ", questionnaireType=" + this.questionnaireType + ", checkInStatus=" + this.checkInStatus + ")";
        }

        public /* synthetic */ NavigateToQuestionnaireData(DiningItem diningItem, ro.x xVar, LocationSettingsResponse locationSettingsResponse, Profile profile, CheckInFlowEntryPoint checkInFlowEntryPoint, String str, String str2, QuestionnaireType questionnaireType, CheckInStatusResponse checkInStatusResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(diningItem, xVar, locationSettingsResponse, profile, checkInFlowEntryPoint, str, str2, questionnaireType, (i & 256) != 0 ? null : checkInStatusResponse);
        }
    }

    public /* synthetic */ PreCheckInLoadingViewModel(DinePreCheckInActivityNavigator dinePreCheckInActivityNavigator, DineReservationDataProvider dineReservationDataProvider, l lVar, CheckInApiManager checkInApiManager, DispatcherProvider dispatcherProvider, n nVar, CheckInAnalyticsHelper checkInAnalyticsHelper, x xVar, DineCheckInConfiguration dineCheckInConfiguration, DineCheckInCopyProvider dineCheckInCopyProvider, CheckInSession checkInSession, PreCheckInEventRecorder preCheckInEventRecorder, DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dinePreCheckInActivityNavigator, dineReservationDataProvider, lVar, checkInApiManager, (i & 16) != 0 ? new DefaultDispatcherProvider() : dispatcherProvider, nVar, checkInAnalyticsHelper, xVar, dineCheckInConfiguration, dineCheckInCopyProvider, checkInSession, preCheckInEventRecorder, dineCheckInEventRecorderResourceWrapper);
    }
}
