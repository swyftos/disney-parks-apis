package com.disney.wdpro.dinecheckin.confirmation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment;
import com.disney.wdpro.dinecheckin.checkin.CancelWalkUpEventNotifier;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInFlowState;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInConfirmationFragmentBinding;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.fnb.commons.k;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.z;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u0007*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u0007*\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010!\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u0019\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R(\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010=\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragment;", "Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment;", "Lcom/disney/wdpro/dinecheckin/checkin/CancelWalkUpEventNotifier;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState;", "state", "", "onCheckInConfirmationStateChanged", "(Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState;)V", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;", "modelWrapper", "onInitialized", "(Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;)V", "Landroidx/constraintlayout/widget/c;", "Landroid/view/View;", "summary", "viewAbove", "connectSummary", "(Landroidx/constraintlayout/widget/c;Landroid/view/View;Landroid/view/View;)V", "initializeSummary", "(Landroid/view/View;)V", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "checkInFlowState", "()Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "cancelWalkUpSuccess", "", ResortConfigurationModel.ERROR_KEY, "cancelWalkUpError", "(Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragmentArgs;", "args$delegate", "Lu8/z;", "getArgs", "()Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragmentArgs;", "args", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInConfirmationFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInConfirmationFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel;", "checkInConfirmationViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getCheckInConfirmationViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setCheckInConfirmationViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "checkInConfirmationViewModel$delegate", "Lkotlin/Lazy;", "getCheckInConfirmationViewModel", "()Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel;", "checkInConfirmationViewModel", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInConfirmationFragment.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,163:1\n42#2,3:164\n41#3,2:167\n29#3:169\n43#3:170\n13#3,3:175\n16#3:179\n1869#4,2:171\n1869#4,2:173\n13#5:178\n*S KotlinDebug\n*F\n+ 1 CheckInConfirmationFragment.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationFragment\n*L\n31#1:164,3\n44#1:167,2\n44#1:169\n44#1:170\n39#1:175,3\n39#1:179\n102#1:171,2\n114#1:173,2\n39#1:178\n*E\n"})
public final class CheckInConfirmationFragment extends BaseCheckInFragment implements CancelWalkUpEventNotifier {
    public static final int $stable = 8;
    private DineCheckInConfirmationFragmentBinding binding;

    @Inject
    public k<CheckInConfirmationViewModel> checkInConfirmationViewModelFactory;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final z args = new z(Reflection.getOrCreateKotlinClass(CheckInConfirmationFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationFragment$special$$inlined$navArgs$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m29invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: checkInConfirmationViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy checkInConfirmationViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.confirmation.d
        public final Object invoke() {
            return CheckInConfirmationFragment.checkInConfirmationViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckInConfirmationViewModel checkInConfirmationViewModel_delegate$lambda$0(CheckInConfirmationFragment checkInConfirmationFragment) {
        return (CheckInConfirmationViewModel) v1.d(checkInConfirmationFragment, checkInConfirmationFragment.getCheckInConfirmationViewModelFactory()).a(CheckInConfirmationViewModel.class);
    }

    private final void connectSummary(androidx.constraintlayout.widget.c cVar, View view, View view2) {
        cVar.s(view.getId(), 3, view2.getId(), 4);
        cVar.s(view.getId(), 6, 0, 6);
        cVar.s(view.getId(), 7, 0, 7);
    }

    private final CheckInConfirmationFragmentArgs getArgs() {
        return (CheckInConfirmationFragmentArgs) this.args.getValue();
    }

    private final CheckInConfirmationViewModel getCheckInConfirmationViewModel() {
        return (CheckInConfirmationViewModel) this.checkInConfirmationViewModel.getValue();
    }

    private final void initializeSummary(View view) {
        view.setId(View.generateViewId());
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding = this.binding;
        if (dineCheckInConfirmationFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding = null;
        }
        dineCheckInConfirmationFragmentBinding.confirmationContentLayout.addView(view, -1, -2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCheckInConfirmationStateChanged(CheckInConfirmationState state) {
        if (state instanceof CheckInConfirmationState.Initialized) {
            onInitialized(((CheckInConfirmationState.Initialized) state).getModelWrapper());
        } else if (state instanceof CheckInConfirmationState.CancelWalkUp) {
            CheckInActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
            CheckInConfirmationState.CancelWalkUp cancelWalkUp = (CheckInConfirmationState.CancelWalkUp) state;
            activity.cancelWalkUp(cancelWalkUp.getFacilityId(), cancelWalkUp.getConfirmationNumber());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationSummaryView, java.lang.Object] */
    private final void onInitialized(final CheckInConfirmationModelWrapper modelWrapper) {
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding = this.binding;
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding2 = null;
        if (dineCheckInConfirmationFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding = null;
        }
        dineCheckInConfirmationFragmentBinding.headerText.setText(modelWrapper.getHeader());
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding3 = this.binding;
        if (dineCheckInConfirmationFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding3 = null;
        }
        dineCheckInConfirmationFragmentBinding3.subHeaderText.setText(modelWrapper.getSubHeader());
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding4 = this.binding;
        if (dineCheckInConfirmationFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding4 = null;
        }
        dineCheckInConfirmationFragmentBinding4.facilityName.setText(modelWrapper.getWaitTimeModel().getFacilityName());
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding5 = this.binding;
        if (dineCheckInConfirmationFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding5 = null;
        }
        dineCheckInConfirmationFragmentBinding5.facilityLocation.setText(modelWrapper.getWaitTimeModel().getFacilityLocation());
        ConfirmationTimeModelWrapper waitTime = modelWrapper.getWaitTimeModel().getWaitTime();
        if (waitTime.getVisible()) {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding6 = this.binding;
            if (dineCheckInConfirmationFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding6 = null;
            }
            LinearLayout linearLayout = dineCheckInConfirmationFragmentBinding6.timeContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "timeContainer");
            ViewExtKt.setAsVisible(linearLayout);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding7 = this.binding;
            if (dineCheckInConfirmationFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding7 = null;
            }
            dineCheckInConfirmationFragmentBinding7.time.setText(waitTime.getTime());
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding8 = this.binding;
            if (dineCheckInConfirmationFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding8 = null;
            }
            dineCheckInConfirmationFragmentBinding8.timeSubtitle.setText(waitTime.getTimeSubtitle());
        } else {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding9 = this.binding;
            if (dineCheckInConfirmationFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding9 = null;
            }
            com.disney.wdpro.fnb.commons.views.ViewExtKt.i(dineCheckInConfirmationFragmentBinding9.timeContainer);
        }
        String walkUpTimeChange = modelWrapper.getWalkUpTimeChange();
        if (walkUpTimeChange != null) {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding10 = this.binding;
            if (dineCheckInConfirmationFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding10 = null;
            }
            dineCheckInConfirmationFragmentBinding10.walkUpTimeChangeText.setText(walkUpTimeChange);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding11 = this.binding;
            if (dineCheckInConfirmationFragmentBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding11 = null;
            }
            TextView textView = dineCheckInConfirmationFragmentBinding11.walkUpTimeChangeText;
            Intrinsics.checkNotNullExpressionValue(textView, "walkUpTimeChangeText");
            ViewExtKt.setAsVisible(textView);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding12 = this.binding;
            if (dineCheckInConfirmationFragmentBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding12 = null;
            }
            TextView textView2 = dineCheckInConfirmationFragmentBinding12.walkUpTimeChangeIcon;
            Intrinsics.checkNotNullExpressionValue(textView2, "walkUpTimeChangeIcon");
            ViewExtKt.setAsVisible(textView2);
        }
        String walkUpMealPeriodWarning = modelWrapper.getWaitTimeModel().getWalkUpMealPeriodWarning();
        if (walkUpMealPeriodWarning != null) {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding13 = this.binding;
            if (dineCheckInConfirmationFragmentBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding13 = null;
            }
            dineCheckInConfirmationFragmentBinding13.walkUpMealPeriodWarning.setText(walkUpMealPeriodWarning);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding14 = this.binding;
            if (dineCheckInConfirmationFragmentBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding14 = null;
            }
            TextView textView3 = dineCheckInConfirmationFragmentBinding14.walkUpMealPeriodWarning;
            Intrinsics.checkNotNullExpressionValue(textView3, "walkUpMealPeriodWarning");
            ViewExtKt.setAsVisible(textView3);
        }
        ArrayList<ConstraintLayout> arrayList = new ArrayList();
        for (CheckInConfirmationSummaryView.SummaryModel summaryModel : modelWrapper.getDynamicSectionsSummaries()) {
            Context context = getContext();
            if (context != null) {
                ?? checkInConfirmationSummaryView = new CheckInConfirmationSummaryView(context);
                checkInConfirmationSummaryView.initialize(summaryModel);
                initializeSummary(checkInConfirmationSummaryView);
                arrayList.add(checkInConfirmationSummaryView);
            }
        }
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding15 = this.binding;
        if (dineCheckInConfirmationFragmentBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding15 = null;
        }
        cVar.p(dineCheckInConfirmationFragmentBinding15.confirmationContentLayout);
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding16 = this.binding;
        if (dineCheckInConfirmationFragmentBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding16 = null;
        }
        ConstraintLayout constraintLayout = dineCheckInConfirmationFragmentBinding16.timeBottomDivider;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "timeBottomDivider");
        for (ConstraintLayout constraintLayout2 : arrayList) {
            connectSummary(cVar, constraintLayout2, constraintLayout);
            constraintLayout = constraintLayout2;
        }
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding17 = this.binding;
        if (dineCheckInConfirmationFragmentBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding17 = null;
        }
        ConstraintLayout constraintLayout3 = dineCheckInConfirmationFragmentBinding17.contactNameSummary;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "contactNameSummary");
        connectSummary(cVar, constraintLayout3, constraintLayout);
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding18 = this.binding;
        if (dineCheckInConfirmationFragmentBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding18 = null;
        }
        cVar.i(dineCheckInConfirmationFragmentBinding18.confirmationContentLayout);
        CheckInConfirmationSummaryView.SummaryModel contactNameSummary = modelWrapper.getContactNameSummary();
        if (contactNameSummary != null) {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding19 = this.binding;
            if (dineCheckInConfirmationFragmentBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding19 = null;
            }
            ConstraintLayout constraintLayout4 = dineCheckInConfirmationFragmentBinding19.contactNameSummary;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "contactNameSummary");
            ViewExtKt.setAsVisible(constraintLayout4);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding20 = this.binding;
            if (dineCheckInConfirmationFragmentBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding20 = null;
            }
            dineCheckInConfirmationFragmentBinding20.contactNameSummary.initialize(contactNameSummary);
        }
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding21 = this.binding;
        if (dineCheckInConfirmationFragmentBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding21 = null;
        }
        dineCheckInConfirmationFragmentBinding21.noTextMessageWarning.setText(modelWrapper.getNotificationWarning());
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding22 = this.binding;
        if (dineCheckInConfirmationFragmentBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding22 = null;
        }
        dineCheckInConfirmationFragmentBinding22.viewMenuContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.confirmation.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckInConfirmationFragment.onInitialized$lambda$6(this.a, modelWrapper, view);
            }
        });
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding23 = this.binding;
        if (dineCheckInConfirmationFragmentBinding23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding23 = null;
        }
        dineCheckInConfirmationFragmentBinding23.viewMenuContainer.setContentDescription(modelWrapper.getViewMenuCtaAccessibility());
        String viewMenuCta = modelWrapper.getWaitTimeModel().getViewMenuCta();
        if (viewMenuCta != null) {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding24 = this.binding;
            if (dineCheckInConfirmationFragmentBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding24 = null;
            }
            ConstraintLayout constraintLayout5 = dineCheckInConfirmationFragmentBinding24.viewMenuContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout5, "viewMenuContainer");
            ViewExtKt.setAsVisible(constraintLayout5);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding25 = this.binding;
            if (dineCheckInConfirmationFragmentBinding25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding25 = null;
            }
            dineCheckInConfirmationFragmentBinding25.viewMenuText.setText(viewMenuCta);
        } else {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding26 = this.binding;
            if (dineCheckInConfirmationFragmentBinding26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding26 = null;
            }
            com.disney.wdpro.fnb.commons.views.ViewExtKt.i(dineCheckInConfirmationFragmentBinding26.viewMenuContainer);
        }
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding27 = this.binding;
        if (dineCheckInConfirmationFragmentBinding27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding27 = null;
        }
        dineCheckInConfirmationFragmentBinding27.doneButton.setText(modelWrapper.getDoneButtonText());
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding28 = this.binding;
        if (dineCheckInConfirmationFragmentBinding28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBinding28 = null;
        }
        dineCheckInConfirmationFragmentBinding28.doneButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.confirmation.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckInConfirmationFragment.onInitialized$lambda$8(this.a, view);
            }
        });
        String walkUpCancelButtonText = modelWrapper.getWalkUpCancelButtonText();
        if (walkUpCancelButtonText != null) {
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding29 = this.binding;
            if (dineCheckInConfirmationFragmentBinding29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding29 = null;
            }
            Button button = dineCheckInConfirmationFragmentBinding29.walkUpCancelButton;
            Intrinsics.checkNotNullExpressionValue(button, "walkUpCancelButton");
            ViewExtKt.setAsVisible(button);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding30 = this.binding;
            if (dineCheckInConfirmationFragmentBinding30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInConfirmationFragmentBinding30 = null;
            }
            dineCheckInConfirmationFragmentBinding30.walkUpCancelButton.setText(walkUpCancelButtonText);
            DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBinding31 = this.binding;
            if (dineCheckInConfirmationFragmentBinding31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInConfirmationFragmentBinding2 = dineCheckInConfirmationFragmentBinding31;
            }
            dineCheckInConfirmationFragmentBinding2.walkUpCancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.confirmation.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CheckInConfirmationFragment.onInitialized$lambda$9$0(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInitialized$lambda$6(CheckInConfirmationFragment checkInConfirmationFragment, CheckInConfirmationModelWrapper checkInConfirmationModelWrapper, View view) {
        CheckInActivity activity = checkInConfirmationFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
        activity.viewMenu(checkInConfirmationModelWrapper.getFacilityId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInitialized$lambda$8(CheckInConfirmationFragment checkInConfirmationFragment, View view) {
        CheckInActivity activity = checkInConfirmationFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
        activity.dismissFlowFromConfirmation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInitialized$lambda$9$0(CheckInConfirmationFragment checkInConfirmationFragment, View view) {
        checkInConfirmationFragment.getCheckInConfirmationViewModel().onCancelWalkUpClicked();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.CancelWalkUpEventNotifier
    public void cancelWalkUpError(@Nullable Throwable error) {
        getCheckInConfirmationViewModel().recordCancelWalkUpFailure(error);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.CancelWalkUpEventNotifier
    public void cancelWalkUpSuccess() {
        getCheckInConfirmationViewModel().recordCancelWalkUpSuccess();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment
    @NotNull
    public CheckInFlowState checkInFlowState() {
        return CheckInFlowState.Confirmation.INSTANCE;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull cn.f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull cn.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final k<CheckInConfirmationViewModel> getCheckInConfirmationViewModelFactory() {
        k<CheckInConfirmationViewModel> kVar = this.checkInConfirmationViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("checkInConfirmationViewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        m0<CheckInConfirmationState> stateLiveData = getCheckInConfirmationViewModel().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData);
        stateLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onCheckInConfirmationStateChanged((CheckInConfirmationState) t);
            }
        });
        getCheckInConfirmationViewModel().startFlow(getArgs().getAddWalkUpResponse());
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInConfirmationFragmentBinding dineCheckInConfirmationFragmentBindingInflate = DineCheckInConfirmationFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInConfirmationFragmentBindingInflate, "inflate(...)");
        this.binding = dineCheckInConfirmationFragmentBindingInflate;
        if (dineCheckInConfirmationFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInConfirmationFragmentBindingInflate = null;
        }
        RelativeLayout root = dineCheckInConfirmationFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void setCheckInConfirmationViewModelFactory(@NotNull k<CheckInConfirmationViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.checkInConfirmationViewModelFactory = kVar;
    }
}
