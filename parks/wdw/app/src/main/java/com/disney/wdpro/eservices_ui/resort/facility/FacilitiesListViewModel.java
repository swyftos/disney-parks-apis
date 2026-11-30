package com.disney.wdpro.eservices_ui.resort.facility;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.event.g;
import com.disney.wdpro.httpclient.i0;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0002A@B\u0019\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\r2\u000e\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b+\u0010,J!\u00100\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010\u00112\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00102R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00108R \u00109\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010;R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u0002050<8F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;", "resortFacilitiesUIManager", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "analyticsUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;)V", "", "showFacilities", "()V", "showLoader", "", "isFatalError", "showErrorBanner", "(Z)V", "", "finderItemId", "getFacilityList", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "isFatalServiceError", "(Ljava/lang/Exception;)Z", "", "Lgp/x;", "list", "setFacilityList", "(Ljava/util/List;)V", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "setScheduleEvent", "(Lcom/disney/wdpro/facilityui/event/g;)V", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "type", "setFacilityDataType", "(Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)V", "fetchRelatedFacilities", "(Ljava/lang/String;)V", "title", "finderItemName", "onFacilityListClickedAction", "(Ljava/lang/String;Ljava/lang/String;)V", "entityType", "", "facilitiesSize", "onTabSelected", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortFacilitiesUIManager;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States;", "facilitiesListStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityList", "Ljava/util/List;", "Lcom/disney/wdpro/facilityui/event/g;", "Landroidx/lifecycle/m0;", "getFacilitiesListStatesLiveData", "()Landroidx/lifecycle/m0;", "facilitiesListStatesLiveData", "Companion", "States", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacilitiesListViewModel extends r1 implements d0 {
    public static final int UN_SUCCESS_STATUS_ERROR_CODE = 500;

    @NotNull
    private final ResortAnalyticsUtils analyticsUtils;

    @NotNull
    private final r0<States> facilitiesListStatesMutableLiveData;

    @Nullable
    private List<? extends x> facilityList;

    @NotNull
    private final ResortFacilitiesUIManager resortFacilitiesUIManager;

    @Nullable
    private g schedulesEvent;

    @Nullable
    private Facility.FacilityDataType type;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States;", "", "<init>", "()V", "OnShowFacilities", "OnShowErrorBanner", "OnShowLoading", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States$OnShowErrorBanner;", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States$OnShowFacilities;", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States$OnShowLoading;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class States {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States$OnShowErrorBanner;", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States;", "isFatalError", "", "<init>", "(Z)V", "()Z", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowErrorBanner extends States {
            private final boolean isFatalError;

            public OnShowErrorBanner(boolean z) {
                super(null);
                this.isFatalError = z;
            }

            /* JADX INFO: renamed from: isFatalError, reason: from getter */
            public final boolean getIsFatalError() {
                return this.isFatalError;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States$OnShowFacilities;", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States;", "", "Lgp/x;", "facilityList", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/facilityui/event/g;)V", "Ljava/util/List;", "getFacilityList", "()Ljava/util/List;", "Lcom/disney/wdpro/facilityui/event/g;", "getSchedulesEvent", "()Lcom/disney/wdpro/facilityui/event/g;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowFacilities extends States {

            @Nullable
            private final List<x> facilityList;

            @Nullable
            private final g schedulesEvent;

            /* JADX WARN: Multi-variable type inference failed */
            public OnShowFacilities(@Nullable List<? extends x> list, @Nullable g gVar) {
                super(null);
                this.facilityList = list;
                this.schedulesEvent = gVar;
            }

            @Nullable
            public final List<x> getFacilityList() {
                return this.facilityList;
            }

            @Nullable
            public final g getSchedulesEvent() {
                return this.schedulesEvent;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States$OnShowLoading;", "Lcom/disney/wdpro/eservices_ui/resort/facility/FacilitiesListViewModel$States;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowLoading extends States {

            @NotNull
            public static final OnShowLoading INSTANCE = new OnShowLoading();

            private OnShowLoading() {
                super(null);
            }
        }

        public /* synthetic */ States(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private States() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListViewModel$fetchRelatedFacilities$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListViewModel$fetchRelatedFacilities$1", f = "FacilitiesListViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $finderItemId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$finderItemId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FacilitiesListViewModel.this.new AnonymousClass1(this.$finderItemId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (FacilitiesListViewModel.this.type == null) {
                    FacilitiesListViewModel.this.showErrorBanner(false);
                }
                String str = this.$finderItemId;
                if (str == null || str.length() == 0) {
                    FacilitiesListViewModel.this.showErrorBanner(false);
                }
                FacilitiesListViewModel.this.showLoader();
                if (FacilitiesListViewModel.this.facilityList != null) {
                    FacilitiesListViewModel.this.showFacilities();
                } else {
                    FacilitiesListViewModel facilitiesListViewModel = FacilitiesListViewModel.this;
                    String str2 = this.$finderItemId;
                    this.label = 1;
                    if (facilitiesListViewModel.getFacilityList(str2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListViewModel$getFacilityList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListViewModel", f = "FacilitiesListViewModel.kt", i = {0, 1}, l = {97, 101}, m = "getFacilityList", n = {"finderItemId", "finderItemId"}, s = {"L$0", "L$0"}, v = 1)
    static final class C02401 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02401(Continuation<? super C02401> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FacilitiesListViewModel.this.getFacilityList(null, this);
        }
    }

    @Inject
    public FacilitiesListViewModel(@NotNull ResortFacilitiesUIManager resortFacilitiesUIManager, @NotNull ResortAnalyticsUtils resortAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(resortFacilitiesUIManager, "resortFacilitiesUIManager");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "analyticsUtils");
        this.resortFacilitiesUIManager = resortFacilitiesUIManager;
        this.analyticsUtils = resortAnalyticsUtils;
        this.facilitiesListStatesMutableLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        if (r7 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFacilityList(String str, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C02401 c02401;
        if (continuation instanceof C02401) {
            c02401 = (C02401) continuation;
            int i = c02401.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02401.label = i - Integer.MIN_VALUE;
            } else {
                c02401 = new C02401(continuation);
            }
        } else {
            c02401 = new C02401(continuation);
        }
        Object objLookupSchedules = c02401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02401.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLookupSchedules);
            ResortFacilitiesUIManager resortFacilitiesUIManager = this.resortFacilitiesUIManager;
            c02401.L$0 = str;
            c02401.label = 1;
            objLookupSchedules = resortFacilitiesUIManager.lookupSchedules(c02401);
            if (objLookupSchedules != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) c02401.L$0;
            ResultKt.throwOnFailure(objLookupSchedules);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLookupSchedules);
        }
        Result.Success success = (Result) objLookupSchedules;
        if (success instanceof Result.Success) {
            Result.Success success2 = success;
            if (((Pair) success2.getData()).getFirst() == this.type) {
                this.facilityList = (List) ((Pair) success2.getData()).getSecond();
                showFacilities();
            }
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            showErrorBanner(isFatalServiceError(((Result.Failure) success).getException()));
        }
        return Unit.INSTANCE;
        Result.Success success3 = (Result) objLookupSchedules;
        if (success3 instanceof Result.Success) {
            this.schedulesEvent = (g) success3.getData();
        } else {
            if (!(success3 instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            showErrorBanner(isFatalServiceError(((Result.Failure) success3).getException()));
        }
        ResortFacilitiesUIManager resortFacilitiesUIManager2 = this.resortFacilitiesUIManager;
        Facility.FacilityDataType facilityDataType = this.type;
        c02401.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c02401.label = 2;
        objLookupSchedules = resortFacilitiesUIManager2.fetchRelatedFacilities(str, facilityDataType, c02401);
    }

    private final boolean isFatalServiceError(Exception exception) {
        return exception != null && (exception instanceof i0) && ((i0) exception).getStatusCode() == 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorBanner(boolean isFatalError) {
        this.facilitiesListStatesMutableLiveData.setValue(new States.OnShowErrorBanner(isFatalError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFacilities() {
        g gVar;
        List<? extends x> list = this.facilityList;
        if (list == null || (gVar = this.schedulesEvent) == null) {
            return;
        }
        this.facilitiesListStatesMutableLiveData.setValue(new States.OnShowFacilities(list, gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoader() {
        this.facilitiesListStatesMutableLiveData.setValue(States.OnShowLoading.INSTANCE);
    }

    public final void fetchRelatedFacilities(@Nullable String finderItemId) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(finderItemId, null), 3, (Object) null);
    }

    @NotNull
    public final m0<States> getFacilitiesListStatesLiveData() {
        return this.facilitiesListStatesMutableLiveData;
    }

    public final void onFacilityListClickedAction(@Nullable String title, @Nullable String finderItemName) {
        this.analyticsUtils.trackFacilitiesListClickedAction(title, finderItemName);
    }

    public final void onTabSelected(@Nullable String entityType, @Nullable Integer facilitiesSize) {
        ResortAnalyticsUtils resortAnalyticsUtils = this.analyticsUtils;
        String simpleName = FacilitiesListViewModel.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        resortAnalyticsUtils.trackFacilitiesListState(simpleName, entityType, facilitiesSize);
    }

    public final void setFacilityDataType(@Nullable Facility.FacilityDataType type) {
        this.type = type;
    }

    public final void setFacilityList(@NotNull List<? extends x> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.facilityList = list;
    }

    public final void setScheduleEvent(@Nullable g schedulesEvent) {
        this.schedulesEvent = schedulesEvent;
    }
}
