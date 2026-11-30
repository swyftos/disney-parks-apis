package com.disney.wdpro.dinecheckin.walkup.cancel;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.monitor.FragmentExtKt;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInLoadingViewBinding;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInWalkUpListCancelFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dinecheckin.walkup.cancel.model.WalkUpListCancelFragmentState;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.ProgressWheel;
import javax.inject.Inject;
import jm.f;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001?\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003R\"\u0010)\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u0010;\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment;", "Lcom/disney/wdpro/dinecheckin/common/BaseDineCheckInFragment;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;", "state", "", "onStateUpdate", "(Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;)V", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "message", "positiveOption", "positiveOptionAccessibility", "negativeOption", "negativeOptionAccessibility", "showCancelAlertDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "showLoading", "errorTitle", "errorMessage", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "finishActivity", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dinecheckin_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "walkUpListCancelViewModel$delegate", "Lkotlin/Lazy;", "getWalkUpListCancelViewModel", "()Lcom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelViewModel;", "walkUpListCancelViewModel", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpListCancelFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpListCancelFragmentBinding;", "com/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment$errorBannerListener$1", "errorBannerListener", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment$errorBannerListener$1;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListCancelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListCancelFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,150:1\n41#2,2:151\n29#2:153\n43#2:154\n13#2,3:155\n16#2:159\n13#3:158\n*S KotlinDebug\n*F\n+ 1 WalkUpListCancelFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/cancel/WalkUpListCancelFragment\n*L\n45#1:151,2\n45#1:153\n45#1:154\n38#1:155,3\n38#1:159\n38#1:158\n*E\n"})
public final class WalkUpListCancelFragment extends BaseDineCheckInFragment {
    public static final int $stable = 8;
    private DineCheckInWalkUpListCancelFragmentBinding binding;

    @Inject
    public HeaderActions headerActions;

    @Inject
    public k<WalkUpListCancelViewModel> viewModelFactory;

    /* JADX INFO: renamed from: walkUpListCancelViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy walkUpListCancelViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.cancel.a
        public final Object invoke() {
            return WalkUpListCancelFragment.walkUpListCancelViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final WalkUpListCancelFragment$errorBannerListener$1 errorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelFragment$errorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            this.this$0.finishActivity();
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getWalkUpListCancelViewModel().cancelWalkUp();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishActivity() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WalkUpListCancelViewModel getWalkUpListCancelViewModel() {
        return (WalkUpListCancelViewModel) this.walkUpListCancelViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateUpdate(WalkUpListCancelFragmentState state) {
        if (state instanceof WalkUpListCancelFragmentState.ShowAlertCancelWalkUp) {
            WalkUpListCancelFragmentState.ShowAlertCancelWalkUp showAlertCancelWalkUp = (WalkUpListCancelFragmentState.ShowAlertCancelWalkUp) state;
            showCancelAlertDialog(showAlertCancelWalkUp.getTitle(), showAlertCancelWalkUp.getMessage(), showAlertCancelWalkUp.getPositiveOption(), showAlertCancelWalkUp.getPositiveOptionAccessibility(), showAlertCancelWalkUp.getNegativeOption(), showAlertCancelWalkUp.getNegativeOptionAccessibility());
            return;
        }
        if (state instanceof WalkUpListCancelFragmentState.ShowLoading) {
            showLoading();
            return;
        }
        if (!(state instanceof WalkUpListCancelFragmentState.Dismiss)) {
            if (state instanceof WalkUpListCancelFragmentState.ShowErrorBanner) {
                WalkUpListCancelFragmentState.ShowErrorBanner showErrorBanner = (WalkUpListCancelFragmentState.ShowErrorBanner) state;
                showErrorBanner(showErrorBanner.getErrorTitle(), showErrorBanner.getErrorMessage());
                return;
            }
            return;
        }
        WalkUpListActivity activity = getActivity();
        WalkUpListActivity walkUpListActivity = activity instanceof WalkUpListActivity ? activity : null;
        if (walkUpListActivity != null) {
            walkUpListActivity.navigateToHostCompletionDeepLinkIfPresentThenFinish();
        } else {
            finishActivity();
        }
    }

    private final void showCancelAlertDialog(String title, String message, String positiveOption, String positiveOptionAccessibility, String negativeOption, String negativeOptionAccessibility) {
        DineCheckInWalkUpListCancelFragmentBinding dineCheckInWalkUpListCancelFragmentBinding = this.binding;
        if (dineCheckInWalkUpListCancelFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpListCancelFragmentBinding = null;
        }
        LinearLayout linearLayout = dineCheckInWalkUpListCancelFragmentBinding.loadingView.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        ViewExtKt.setAsGone(linearLayout);
        AlertDialog alertDialogShow = new AlertDialog.Builder(getContext()).setTitle(title).setMessage(message).setPositiveButton(positiveOption, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.cancel.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WalkUpListCancelFragment.showCancelAlertDialog$lambda$0(this.a, dialogInterface, i);
            }
        }).setNegativeButton(negativeOption, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.cancel.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WalkUpListCancelFragment.showCancelAlertDialog$lambda$1(this.a, dialogInterface, i);
            }
        }).setCancelable(false).show();
        alertDialogShow.getButton(-1).setContentDescription(positiveOptionAccessibility);
        alertDialogShow.getButton(-2).setContentDescription(negativeOptionAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCancelAlertDialog$lambda$0(WalkUpListCancelFragment walkUpListCancelFragment, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        walkUpListCancelFragment.getWalkUpListCancelViewModel().cancelWalkUp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCancelAlertDialog$lambda$1(WalkUpListCancelFragment walkUpListCancelFragment, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        walkUpListCancelFragment.finishActivity();
    }

    private final void showErrorBanner(String errorTitle, String errorMessage) {
        DineCheckInWalkUpListCancelFragmentBinding dineCheckInWalkUpListCancelFragmentBinding = this.binding;
        if (dineCheckInWalkUpListCancelFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpListCancelFragmentBinding = null;
        }
        DineCheckInLoadingViewBinding dineCheckInLoadingViewBinding = dineCheckInWalkUpListCancelFragmentBinding.loadingView;
        LinearLayout linearLayout = dineCheckInLoadingViewBinding.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        ViewExtKt.setAsVisible(linearLayout);
        TextView textView = dineCheckInLoadingViewBinding.loadingDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "loadingDescriptionTextView");
        ViewExtKt.setAsGone(textView);
        ProgressWheel progressWheel = dineCheckInLoadingViewBinding.loadingProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "loadingProgressWheel");
        ViewExtKt.setAsGone(progressWheel);
        FragmentExtKt.showBanner(this, errorMessage, this.errorBannerListener, true, errorTitle);
    }

    private final void showLoading() {
        DineCheckInWalkUpListCancelFragmentBinding dineCheckInWalkUpListCancelFragmentBinding = this.binding;
        if (dineCheckInWalkUpListCancelFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpListCancelFragmentBinding = null;
        }
        DineCheckInLoadingViewBinding dineCheckInLoadingViewBinding = dineCheckInWalkUpListCancelFragmentBinding.loadingView;
        LinearLayout linearLayout = dineCheckInLoadingViewBinding.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        ViewExtKt.setAsVisible(linearLayout);
        TextView textView = dineCheckInLoadingViewBinding.loadingDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "loadingDescriptionTextView");
        ViewExtKt.setAsGone(textView);
        ProgressWheel progressWheel = dineCheckInLoadingViewBinding.loadingProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "loadingProgressWheel");
        ViewExtKt.setAsVisible(progressWheel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WalkUpListCancelViewModel walkUpListCancelViewModel_delegate$lambda$0(WalkUpListCancelFragment walkUpListCancelFragment) {
        return (WalkUpListCancelViewModel) v1.d(walkUpListCancelFragment, walkUpListCancelFragment.getViewModelFactory()).a(WalkUpListCancelViewModel.class);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final HeaderActions getHeaderActions$dinecheckin_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final k<WalkUpListCancelViewModel> getViewModelFactory() {
        k<WalkUpListCancelViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m0<WalkUpListCancelFragmentState> stateLiveData$dinecheckin_release = getWalkUpListCancelViewModel().getStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, stateLiveData$dinecheckin_release);
        stateLiveData$dinecheckin_release.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.walkup.cancel.WalkUpListCancelFragment$onCreate$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateUpdate((WalkUpListCancelFragmentState) t);
            }
        });
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInWalkUpListCancelFragmentBinding dineCheckInWalkUpListCancelFragmentBindingInflate = DineCheckInWalkUpListCancelFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInWalkUpListCancelFragmentBindingInflate, "inflate(...)");
        this.binding = dineCheckInWalkUpListCancelFragmentBindingInflate;
        if (dineCheckInWalkUpListCancelFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpListCancelFragmentBindingInflate = null;
        }
        FrameLayout root = dineCheckInWalkUpListCancelFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onStart() {
        super.onStart();
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(false);
    }

    public void onStop() {
        getHeaderActions$dinecheckin_release().toggleHeaderVisibility(true);
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            WalkUpListCancelFragmentArgs walkUpListCancelFragmentArgsFromBundle = WalkUpListCancelFragmentArgs.fromBundle(arguments);
            WalkUpListCancelViewModel walkUpListCancelViewModel = getWalkUpListCancelViewModel();
            String facilityId = walkUpListCancelFragmentArgsFromBundle.getFacilityId();
            Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
            String confirmationNumber = walkUpListCancelFragmentArgsFromBundle.getConfirmationNumber();
            Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
            walkUpListCancelViewModel.startFlow(facilityId, confirmationNumber);
        }
    }

    public final void setHeaderActions$dinecheckin_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setViewModelFactory(@NotNull k<WalkUpListCancelViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
