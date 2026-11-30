package com.disney.wdpro.dinecheckin.precheckin.locationservices;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.databinding.PreCheckInLocationServicesFragmentBinding;
import com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment;
import com.disney.wdpro.dinecheckin.precheckin.common.model.LocationServicesFlowEntryPoint;
import com.disney.wdpro.dinecheckin.precheckin.common.model.PreCheckInFlowState;
import com.disney.wdpro.dinecheckin.precheckin.locationservices.PreCheckInLocationServicesFragment;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.service.model.dining.DiningItem;
import javax.inject.Inject;
import jm.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesFragment;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/BasePreCheckInFragment;", "<init>", "()V", "", "validateDestination", "", "layoutId", "()I", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "preCheckInState", "()Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "showLocationServicesRequiredScreen", "onPrecisedLocationEnabled", "onGeolocationValidatorDismissed", "Lcom/disney/wdpro/dinecheckin/databinding/PreCheckInLocationServicesFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/PreCheckInLocationServicesFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesViewModel;", "preCheckInLocationServicesViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getPreCheckInLocationServicesViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setPreCheckInLocationServicesViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesViewModel;", "viewModel", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreCheckInLocationServicesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreCheckInLocationServicesFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,99:1\n13#2,3:100\n16#2:104\n13#3:103\n*S KotlinDebug\n*F\n+ 1 PreCheckInLocationServicesFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesFragment\n*L\n34#1:100,3\n34#1:104\n34#1:103\n*E\n"})
public final class PreCheckInLocationServicesFragment extends BasePreCheckInFragment {
    public static final int $stable = 8;
    private PreCheckInLocationServicesFragmentBinding binding;

    @Inject
    public k<PreCheckInLocationServicesViewModel> preCheckInLocationServicesViewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: fn.a
        public final Object invoke() {
            return PreCheckInLocationServicesFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocationServicesFlowEntryPoint.values().length];
            try {
                iArr[LocationServicesFlowEntryPoint.DEEP_LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationServicesFlowEntryPoint.MOBILE_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final PreCheckInLocationServicesViewModel getViewModel() {
        return (PreCheckInLocationServicesViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0(PreCheckInLocationServicesFragment preCheckInLocationServicesFragment, View view) {
        preCheckInLocationServicesFragment.getViewModel().trackEnableLocationServiceAction();
        preCheckInLocationServicesFragment.checkOrRequestLocationPermission();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void validateDestination() throws NoWhenBranchMatchedException {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[PreCheckInLocationServicesFragmentArgs.fromBundle(arguments).getLocationServicesFlowEntryPoint().ordinal()];
            if (i == 1) {
                getViewModel().navigateToLoading();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                DiningItem diningItem = PreCheckInLocationServicesFragmentArgs.fromBundle(arguments).getDiningItem();
                if (diningItem != null) {
                    getViewModel().toReservationDetail(diningItem);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PreCheckInLocationServicesViewModel viewModel_delegate$lambda$0(PreCheckInLocationServicesFragment preCheckInLocationServicesFragment) {
        return (PreCheckInLocationServicesViewModel) v1.d(preCheckInLocationServicesFragment, preCheckInLocationServicesFragment.getPreCheckInLocationServicesViewModelFactory()).a(PreCheckInLocationServicesViewModel.class);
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
    public final k<PreCheckInLocationServicesViewModel> getPreCheckInLocationServicesViewModelFactory() {
        k<PreCheckInLocationServicesViewModel> kVar = this.preCheckInLocationServicesViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preCheckInLocationServicesViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    public int layoutId() {
        return R.layout.pre_check_in_location_services_fragment;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        PreCheckInLocationServicesFragmentBinding preCheckInLocationServicesFragmentBinding = this.binding;
        if (preCheckInLocationServicesFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInLocationServicesFragmentBinding = null;
        }
        preCheckInLocationServicesFragmentBinding.containerView.locationServicesButton.setOnClickListener(new View.OnClickListener() { // from class: fn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreCheckInLocationServicesFragment.onActivityCreated$lambda$0(this.a, view);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PreCheckInLocationServicesFragmentBinding preCheckInLocationServicesFragmentBindingInflate = PreCheckInLocationServicesFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(preCheckInLocationServicesFragmentBindingInflate, "inflate(...)");
        this.binding = preCheckInLocationServicesFragmentBindingInflate;
        if (preCheckInLocationServicesFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInLocationServicesFragmentBindingInflate = null;
        }
        FrameLayout root = preCheckInLocationServicesFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onGeolocationValidatorDismissed() {
        getViewModel().recordPermissionDeniedEvent();
        r activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onPrecisedLocationEnabled() throws NoWhenBranchMatchedException {
        getViewModel().recordPermissionEnabledEvent();
        validateDestination();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PreCheckInLocationServicesFragmentBinding preCheckInLocationServicesFragmentBinding = this.binding;
        PreCheckInLocationServicesFragmentBinding preCheckInLocationServicesFragmentBinding2 = null;
        if (preCheckInLocationServicesFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInLocationServicesFragmentBinding = null;
        }
        FrameLayout frameLayout = preCheckInLocationServicesFragmentBinding.containerLocationServicesDisabled;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "containerLocationServicesDisabled");
        ViewExtKt.setAsGone(frameLayout);
        Bundle arguments = getArguments();
        if (arguments != null) {
            PreCheckInLocationServicesFragmentArgs preCheckInLocationServicesFragmentArgsFromBundle = PreCheckInLocationServicesFragmentArgs.fromBundle(arguments);
            PreCheckInLocationServicesFragmentBinding preCheckInLocationServicesFragmentBinding3 = this.binding;
            if (preCheckInLocationServicesFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                preCheckInLocationServicesFragmentBinding3 = null;
            }
            preCheckInLocationServicesFragmentBinding3.containerView.headerTextView.setText(preCheckInLocationServicesFragmentArgsFromBundle.getTitle());
            PreCheckInLocationServicesFragmentBinding preCheckInLocationServicesFragmentBinding4 = this.binding;
            if (preCheckInLocationServicesFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                preCheckInLocationServicesFragmentBinding2 = preCheckInLocationServicesFragmentBinding4;
            }
            preCheckInLocationServicesFragmentBinding2.containerView.subHeaderTextView.setText(preCheckInLocationServicesFragmentArgsFromBundle.getSubtitle());
            getHeaderActions$dinecheckin_release().updateTitle(preCheckInLocationServicesFragmentArgsFromBundle.getHeaderTitle());
            PreCheckInLocationServicesViewModel viewModel = getViewModel();
            DiningItem diningItem = preCheckInLocationServicesFragmentArgsFromBundle.getDiningItem();
            String subtitle = preCheckInLocationServicesFragmentArgsFromBundle.getSubtitle();
            Intrinsics.checkNotNullExpressionValue(subtitle, "getSubtitle(...)");
            viewModel.trackNotSoFastState(diningItem, subtitle);
        }
        handleLocationServicesRequired();
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    @NotNull
    public PreCheckInFlowState preCheckInState() {
        return PreCheckInFlowState.LocationServices.INSTANCE;
    }

    public final void setPreCheckInLocationServicesViewModelFactory(@NotNull k<PreCheckInLocationServicesViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.preCheckInLocationServicesViewModelFactory = kVar;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void showLocationServicesRequiredScreen() {
        getViewModel().recordPermissionDisabledEvent();
        PreCheckInLocationServicesFragmentBinding preCheckInLocationServicesFragmentBinding = this.binding;
        if (preCheckInLocationServicesFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInLocationServicesFragmentBinding = null;
        }
        FrameLayout frameLayout = preCheckInLocationServicesFragmentBinding.containerLocationServicesDisabled;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "containerLocationServicesDisabled");
        ViewExtKt.setAsVisible(frameLayout);
    }
}
