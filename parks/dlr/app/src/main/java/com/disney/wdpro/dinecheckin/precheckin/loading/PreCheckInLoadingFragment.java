package com.disney.wdpro.dinecheckin.precheckin.loading;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInLoadingViewBinding;
import com.disney.wdpro.dinecheckin.databinding.PreCheckInLoadingFragmentBinding;
import com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.dinecheckin.precheckin.common.model.PreCheckInFlowState;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.fnb.commons.k;
import java.io.Serializable;
import javax.inject.Inject;
import jm.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingFragment;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/BasePreCheckInFragment;", "<init>", "()V", "", "setUI", "", "layoutId", "()I", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "preCheckInState", "()Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/dinecheckin/databinding/PreCheckInLoadingFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/PreCheckInLoadingFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingViewModel;", "preCheckInLoadingViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getPreCheckInLoadingViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setPreCheckInLoadingViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "preCheckInLoadingViewModel$delegate", "Lkotlin/Lazy;", "getPreCheckInLoadingViewModel", "()Lcom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingViewModel;", "preCheckInLoadingViewModel", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreCheckInLoadingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreCheckInLoadingFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,82:1\n13#2,3:83\n16#2:87\n13#3:86\n*S KotlinDebug\n*F\n+ 1 PreCheckInLoadingFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/loading/PreCheckInLoadingFragment\n*L\n37#1:83,3\n37#1:87\n37#1:86\n*E\n"})
public final class PreCheckInLoadingFragment extends BasePreCheckInFragment {
    public static final int $stable = 8;
    private PreCheckInLoadingFragmentBinding binding;

    /* JADX INFO: renamed from: preCheckInLoadingViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy preCheckInLoadingViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.precheckin.loading.a
        public final Object invoke() {
            return PreCheckInLoadingFragment.preCheckInLoadingViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<PreCheckInLoadingViewModel> preCheckInLoadingViewModelFactory;

    private final PreCheckInLoadingViewModel getPreCheckInLoadingViewModel() {
        return (PreCheckInLoadingViewModel) this.preCheckInLoadingViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PreCheckInLoadingViewModel preCheckInLoadingViewModel_delegate$lambda$0(PreCheckInLoadingFragment preCheckInLoadingFragment) {
        return (PreCheckInLoadingViewModel) v1.d(preCheckInLoadingFragment, preCheckInLoadingFragment.getPreCheckInLoadingViewModelFactory()).a(PreCheckInLoadingViewModel.class);
    }

    private final void setUI() {
        PreCheckInLoadingFragmentBinding preCheckInLoadingFragmentBinding = this.binding;
        if (preCheckInLoadingFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInLoadingFragmentBinding = null;
        }
        DineCheckInLoadingViewBinding dineCheckInLoadingViewBinding = preCheckInLoadingFragmentBinding.loadingView;
        dineCheckInLoadingViewBinding.loadingDescriptionTextView.setText(getPreCheckInLoadingViewModel().loadingDescription());
        LinearLayout linearLayout = dineCheckInLoadingViewBinding.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        ViewExtKt.setAsVisible(linearLayout);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final k<PreCheckInLoadingViewModel> getPreCheckInLoadingViewModelFactory() {
        k<PreCheckInLoadingViewModel> kVar = this.preCheckInLoadingViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preCheckInLoadingViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    public int layoutId() {
        return R.layout.pre_check_in_loading_fragment;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        setUI();
        PreCheckInLoadingViewModel preCheckInLoadingViewModel = getPreCheckInLoadingViewModel();
        DinePreCheckInActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        String facilityId = activity.getFacilityId();
        DinePreCheckInActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        String reservationId = activity2.getReservationId();
        DinePreCheckInActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        Serializable entryPoint = activity3.getEntryPoint();
        Intrinsics.checkNotNull(entryPoint, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint");
        DinePreCheckInActivity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
        preCheckInLoadingViewModel.startFlow(facilityId, reservationId, (CheckInFlowEntryPoint) entryPoint, activity4.getVersionForQR());
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Integer num = d.REQUEST_SIGNIN;
        if (num != null && requestCode == num.intValue() && resultCode == -1) {
            PreCheckInLoadingViewModel preCheckInLoadingViewModel = getPreCheckInLoadingViewModel();
            DinePreCheckInActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            String facilityId = activity.getFacilityId();
            DinePreCheckInActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            String reservationId = activity2.getReservationId();
            DinePreCheckInActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            Serializable entryPoint = activity3.getEntryPoint();
            Intrinsics.checkNotNull(entryPoint, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint");
            DinePreCheckInActivity activity4 = getActivity();
            Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity");
            preCheckInLoadingViewModel.startFlow(facilityId, reservationId, (CheckInFlowEntryPoint) entryPoint, activity4.getVersionForQR());
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PreCheckInLoadingFragmentBinding preCheckInLoadingFragmentBindingInflate = PreCheckInLoadingFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(preCheckInLoadingFragmentBindingInflate, "inflate(...)");
        this.binding = preCheckInLoadingFragmentBindingInflate;
        if (preCheckInLoadingFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInLoadingFragmentBindingInflate = null;
        }
        FrameLayout root = preCheckInLoadingFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    @NotNull
    public PreCheckInFlowState preCheckInState() {
        return PreCheckInFlowState.Loading.INSTANCE;
    }

    public final void setPreCheckInLoadingViewModelFactory(@NotNull k<PreCheckInLoadingViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.preCheckInLoadingViewModelFactory = kVar;
    }
}
