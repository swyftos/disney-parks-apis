package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialog;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialogKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceConflictDialog;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailUiState;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspBannerUtilKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRDspSharedViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailAnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.DSPBookingTimeSlotInfo;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010 \u001a\u00020\u0015H\u0016J\b\u0010!\u001a\u00020\"H\u0014J\u0012\u0010#\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010%H\u0017J\b\u0010&\u001a\u00020'H\u0014J\b\u0010(\u001a\u00020\u0015H\u0014J\b\u0010)\u001a\u00020\u0015H\u0002J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u000201H\u0002J\u0012\u00102\u001a\u00020\u0015*\u000203H\u0082@¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u00020\u00152\u0006\u00109\u001a\u00020:H\u0002J\u0010\u0010;\u001a\u00020\u00152\u0006\u0010<\u001a\u00020=H\u0002J\u0010\u0010>\u001a\u00020\u00152\u0006\u0010?\u001a\u00020@H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRExperienceDetailFragment;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "sharedViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;", "experienceDetailViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRExperienceDetailViewModel;", "experienceDetailArguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "mulanDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "confirmButton", "Lcom/google/android/material/button/MaterialButton;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "layoutId", "", "onFacilityInformation", "event", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$FacilityInformationEvent;", "initFinderDetailAnalyticsHelper", "Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper;", "analyticsGalleryEvent", "initObserver", "observeExperienceDetailUiState", "uiState", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState;", "job", "Lkotlinx/coroutines/Job;", "waitToLoadDSPBookingTimeSLotInfo", "dspBookingTimeSLotInfo", "Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo;", "delayForNextFrame", "Landroid/view/Choreographer;", "(Landroid/view/Choreographer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeShowErrorBanner", "banner", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "observeShowConflictDialog", "dialogInfo", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceConflictDialog;", "observeShowMulanDialog", "show", "", "observeNavigateToPreviewAndConfirm", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "Companion", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRExperienceDetailFragment extends FinderDetailFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private MaterialButton confirmButton;
    private SHDRExperienceDetailArguments experienceDetailArguments;
    private SHDRExperienceDetailViewModel experienceDetailViewModel;
    private Job job;
    private MulanLoadingDialog mulanDialog;
    private SHDRDspSharedViewModel sharedViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRExperienceDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Landroidx/fragment/app/Fragment;", "experienceDetailArguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment newInstance(SHDRExperienceDetailArguments experienceDetailArguments) {
            Intrinsics.checkNotNullParameter(experienceDetailArguments, "experienceDetailArguments");
            SHDRExperienceDetailFragment sHDRExperienceDetailFragment = new SHDRExperienceDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("args", experienceDetailArguments);
            bundle.putSerializable("facility", experienceDetailArguments.getFinderItem());
            bundle.putString(FinderDetailsActivity.TRACK_PREVIOUS_SCREEN_TYPE, "");
            bundle.putString("entryPoint", "");
            sHDRExperienceDetailFragment.setArguments(bundle);
            return sHDRExperienceDetailFragment;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$waitToLoadDSPBookingTimeSLotInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$waitToLoadDSPBookingTimeSLotInfo$1", f = "SHDRExperienceDetailFragment.kt", l = {148}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DSPBookingTimeSlotInfo $dspBookingTimeSLotInfo;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DSPBookingTimeSlotInfo dSPBookingTimeSlotInfo, Continuation continuation) {
            super(2, continuation);
            this.$dspBookingTimeSLotInfo = dSPBookingTimeSlotInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRExperienceDetailFragment.this.new AnonymousClass1(this.$dspBookingTimeSLotInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Choreographer choreographer;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                choreographer = Choreographer.getInstance();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                choreographer = (Choreographer) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (!SHDRExperienceDetailFragment.this.loadDSPBookingTimeSLotInfo(this.$dspBookingTimeSLotInfo)) {
                SHDRExperienceDetailFragment sHDRExperienceDetailFragment = SHDRExperienceDetailFragment.this;
                Intrinsics.checkNotNull(choreographer);
                this.L$0 = choreographer;
                this.label = 1;
                if (sHDRExperienceDetailFragment.delayForNextFrame(choreographer, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object delayForNextFrame(final Choreographer choreographer, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final Choreographer.FrameCallback frameCallback = new Choreographer.FrameCallback() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$delayForNextFrame$2$callback$1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.Companion;
                cancellableContinuation.resumeWith(Result.m3346constructorimpl(Unit.INSTANCE));
            }
        };
        choreographer.postFrameCallback(frameCallback);
        cancellableContinuationImpl.invokeOnCancellation(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$delayForNextFrame$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                choreographer.removeFrameCallback(frameCallback);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    private final void initObserver() {
        SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = this.experienceDetailViewModel;
        if (sHDRExperienceDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceDetailViewModel");
            sHDRExperienceDetailViewModel = null;
        }
        sHDRExperienceDetailViewModel.getExperienceDetailUiState().observe(getViewLifecycleOwner(), new SHDRExperienceDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRExperienceDetailFragment.initObserver$lambda$7$lambda$2(this.f$0, (SHDRExperienceDetailUiState) obj);
            }
        }));
        sHDRExperienceDetailViewModel.getShowErrorBanner().observe(getViewLifecycleOwner(), new SHDRExperienceDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRExperienceDetailFragment.initObserver$lambda$7$lambda$3(this.f$0, (SHDRErrorBanner) obj);
            }
        }));
        sHDRExperienceDetailViewModel.getShowConflictDialog().observe(getViewLifecycleOwner(), new SHDRExperienceDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRExperienceDetailFragment.initObserver$lambda$7$lambda$4(this.f$0, (SHDRChooseAnExperienceConflictDialog) obj);
            }
        }));
        sHDRExperienceDetailViewModel.getShowMulanDialog().observe(getViewLifecycleOwner(), new SHDRExperienceDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRExperienceDetailFragment.initObserver$lambda$7$lambda$5(this.f$0, (Boolean) obj);
            }
        }));
        sHDRExperienceDetailViewModel.getNavigateToPreviewAndConfirm().observe(getViewLifecycleOwner(), new SHDRExperienceDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRExperienceDetailFragment.initObserver$lambda$7$lambda$6(this.f$0, (SHDRReviewAndConfirmArguments) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$7$lambda$2(SHDRExperienceDetailFragment sHDRExperienceDetailFragment, SHDRExperienceDetailUiState sHDRExperienceDetailUiState) {
        Intrinsics.checkNotNull(sHDRExperienceDetailUiState);
        sHDRExperienceDetailFragment.observeExperienceDetailUiState(sHDRExperienceDetailUiState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$7$lambda$3(SHDRExperienceDetailFragment sHDRExperienceDetailFragment, SHDRErrorBanner sHDRErrorBanner) {
        Intrinsics.checkNotNull(sHDRErrorBanner);
        sHDRExperienceDetailFragment.observeShowErrorBanner(sHDRErrorBanner);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$7$lambda$4(SHDRExperienceDetailFragment sHDRExperienceDetailFragment, SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog) {
        Intrinsics.checkNotNull(sHDRChooseAnExperienceConflictDialog);
        sHDRExperienceDetailFragment.observeShowConflictDialog(sHDRChooseAnExperienceConflictDialog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$7$lambda$5(SHDRExperienceDetailFragment sHDRExperienceDetailFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        sHDRExperienceDetailFragment.observeShowMulanDialog(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$7$lambda$6(SHDRExperienceDetailFragment sHDRExperienceDetailFragment, SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments) {
        Intrinsics.checkNotNull(sHDRReviewAndConfirmArguments);
        sHDRExperienceDetailFragment.observeNavigateToPreviewAndConfirm(sHDRReviewAndConfirmArguments);
        return Unit.INSTANCE;
    }

    private final void observeExperienceDetailUiState(SHDRExperienceDetailUiState uiState) {
        MaterialButton materialButton;
        if ((uiState instanceof SHDRExperienceDetailUiState.Available) && (materialButton = this.confirmButton) != null) {
            SHDRExperienceDetailUiState.Available available = (SHDRExperienceDetailUiState.Available) uiState;
            waitToLoadDSPBookingTimeSLotInfo(new DSPBookingTimeSlotInfo.Available(available.getPlayTime(), available.getTimeWindowStr()));
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRExperienceDetailFragment.observeExperienceDetailUiState$lambda$9$lambda$8(this.f$0, view);
                }
            });
            materialButton.setEnabled(true);
            materialButton.setText(available.getButtonText());
        }
        if (uiState instanceof SHDRExperienceDetailUiState.NotAvailable) {
            SHDRExperienceDetailUiState.NotAvailable notAvailable = (SHDRExperienceDetailUiState.NotAvailable) uiState;
            waitToLoadDSPBookingTimeSLotInfo(new DSPBookingTimeSlotInfo.NotAvailable(notAvailable.getNotice()));
            MaterialButton materialButton2 = this.confirmButton;
            if (materialButton2 != null) {
                materialButton2.setEnabled(false);
                materialButton2.setText(notAvailable.getButtonText());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void observeExperienceDetailUiState$lambda$9$lambda$8(SHDRExperienceDetailFragment sHDRExperienceDetailFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = sHDRExperienceDetailFragment.experienceDetailViewModel;
        SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel2 = null;
        if (sHDRExperienceDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceDetailViewModel");
            sHDRExperienceDetailViewModel = null;
        }
        sHDRExperienceDetailViewModel.onClickConfirmButton();
        SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel3 = sHDRExperienceDetailFragment.experienceDetailViewModel;
        if (sHDRExperienceDetailViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceDetailViewModel");
        } else {
            sHDRExperienceDetailViewModel2 = sHDRExperienceDetailViewModel3;
        }
        sHDRExperienceDetailViewModel2.trackExperienceDetailGetClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void observeNavigateToPreviewAndConfirm(SHDRReviewAndConfirmArguments arguments) {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.navigateToReviewAndConfirm(arguments);
    }

    private final void observeShowConflictDialog(final SHDRChooseAnExperienceConflictDialog dialogInfo) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ConflictDialogKt.buildConflictDialog(contextRequireContext, new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRExperienceDetailFragment.observeShowConflictDialog$lambda$15(dialogInfo, (ConflictDialog.Builder) obj);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeShowConflictDialog$lambda$15(final SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog, ConflictDialog.Builder buildConflictDialog) {
        Intrinsics.checkNotNullParameter(buildConflictDialog, "$this$buildConflictDialog");
        buildConflictDialog.setNames(sHDRChooseAnExperienceConflictDialog.getNames());
        buildConflictDialog.setConflictDialogTitle(sHDRChooseAnExperienceConflictDialog.getConflictDialogTitle());
        buildConflictDialog.setConflictDialogMessage(sHDRChooseAnExperienceConflictDialog.getConflictDialogMessage());
        buildConflictDialog.setConflictDialogActiveButton(sHDRChooseAnExperienceConflictDialog.getConflictDialogActiveButton());
        buildConflictDialog.setConflictDialogInactiveButton(sHDRChooseAnExperienceConflictDialog.getConflictDialogInactiveButton());
        buildConflictDialog.setShouldShowRemoveAndProceed(sHDRChooseAnExperienceConflictDialog.getShouldShowRemoveAndProceed());
        buildConflictDialog.setOnRemoveAndProceed(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRExperienceDetailFragment.observeShowConflictDialog$lambda$15$lambda$13(sHDRChooseAnExperienceConflictDialog);
            }
        });
        buildConflictDialog.setOnChooseAnotherExperience(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRExperienceDetailFragment.observeShowConflictDialog$lambda$15$lambda$14(sHDRChooseAnExperienceConflictDialog);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeShowConflictDialog$lambda$15$lambda$13(SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog) {
        sHDRChooseAnExperienceConflictDialog.getOnRemoveAndProceed().mo3339invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeShowConflictDialog$lambda$15$lambda$14(SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog) {
        sHDRChooseAnExperienceConflictDialog.getOnChooseAnotherExperience().mo3339invoke();
        return Unit.INSTANCE;
    }

    private final void observeShowErrorBanner(final SHDRErrorBanner banner) {
        SHDRDspBannerUtilKt.showBanner(this, banner.getMessage(), (60 & 2) != 0 ? "" : banner.getTitle(), (60 & 4) != 0 ? false : false, (60 & 8) != 0, (60 & 16) != 0 ? -1 : 0, (60 & 32) != 0 ? MulanBanner.BannerType.ERROR : null, (60 & 64) != 0 ? null : new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str) {
                SHDRExperienceDetailFragment.observeShowErrorBanner$lambda$12(banner, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeShowErrorBanner$lambda$12(SHDRErrorBanner sHDRErrorBanner, String str) {
        sHDRErrorBanner.getOnClose().mo3339invoke();
    }

    private final void observeShowMulanDialog(boolean show) {
        MulanLoadingDialog mulanLoadingDialog = null;
        if (show) {
            MulanLoadingDialog mulanLoadingDialog2 = this.mulanDialog;
            if (mulanLoadingDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mulanDialog");
            } else {
                mulanLoadingDialog = mulanLoadingDialog2;
            }
            mulanLoadingDialog.show();
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.mulanDialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanDialog");
        } else {
            mulanLoadingDialog = mulanLoadingDialog3;
        }
        mulanLoadingDialog.dismiss();
    }

    private final void waitToLoadDSPBookingTimeSLotInfo(DSPBookingTimeSlotInfo dspBookingTimeSLotInfo) {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.job = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(dspBookingTimeSLotInfo, null), 3, null);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment
    protected void analyticsGalleryEvent() {
        SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = this.experienceDetailViewModel;
        if (sHDRExperienceDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceDetailViewModel");
            sHDRExperienceDetailViewModel = null;
        }
        sHDRExperienceDetailViewModel.trackExperienceDetailGalleryClick();
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment
    protected FinderDetailAnalyticsHelper initFinderDetailAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        return new FinderDetailAnalyticsHelper(analyticsHelper, FinderDetailAnalyticsHelper.FinderPageCode.FINDER_DETAIL_PAGE, false);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment
    protected int layoutId() {
        return R.layout.shdr_experience_detail_fragment;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        this.isShowTitleLayout = false;
        this.displayInType = FacilityDisplayInType.DSP_BOOKING;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider");
        ((DLRFastPassUIComponentProvider) application).getDLRFastPassUIComponent().inject(this);
        this.sharedViewModel = (SHDRDspSharedViewModel) ViewModelProviders.of(requireActivity()).get(SHDRDspSharedViewModel.class);
        this.experienceDetailViewModel = (SHDRExperienceDetailViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(SHDRExperienceDetailViewModel.class);
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(requireContext(), com.disney.wdpro.support.R.style.MulanLoadingDialog);
        mulanLoadingDialog.setCancelable(false);
        this.mulanDialog = mulanLoadingDialog;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("args");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailArguments");
            this.experienceDetailArguments = (SHDRExperienceDetailArguments) serializable;
        }
        SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = this.experienceDetailViewModel;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments = null;
        if (sHDRExperienceDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceDetailViewModel");
            sHDRExperienceDetailViewModel = null;
        }
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments2 = this.experienceDetailArguments;
        if (sHDRExperienceDetailArguments2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceDetailArguments");
        } else {
            sHDRExperienceDetailArguments = sHDRExperienceDetailArguments2;
        }
        sHDRExperienceDetailViewModel.init(sHDRExperienceDetailArguments);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        this.confirmButton = viewOnCreateView != null ? (MaterialButton) viewOnCreateView.findViewById(R.id.confirmButton) : null;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment
    @Subscribe
    public void onFacilityInformation(FacilityUIManager.FacilityInformationEvent event) {
        super.onFacilityInformation(event);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = this.experienceDetailViewModel;
        if (sHDRExperienceDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("experienceDetailViewModel");
            sHDRExperienceDetailViewModel = null;
        }
        sHDRExperienceDetailViewModel.trackExperienceDetailPageView();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initObserver();
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
