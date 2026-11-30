package com.disney.wdpro.dine.mvvm.assistance;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.FragmentDineUiUnableToPerformActionBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.service.business.DestinationCode;
import com.google.common.base.y;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001b\u0010:\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010=\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/KCallForAssistanceFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceModel;", "model", "", "updateAssistanceType", "(Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceModel;)V", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState;", "state", "onCallForAssistanceStateChanged", "(Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceState;)V", "", "assistanceNumber", "onPhoneClicked", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineUiUnableToPerformActionBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineUiUnableToPerformActionBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceViewModel;", "callForAssistanceViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getCallForAssistanceViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setCallForAssistanceViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "getDineConfiguration", "()Lcom/disney/wdpro/dine/host/DineConfiguration;", "setDineConfiguration", "(Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "callForAssistanceViewModel$delegate", "Lkotlin/Lazy;", "getCallForAssistanceViewModel", "()Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceViewModel;", "callForAssistanceViewModel", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/FragmentDineUiUnableToPerformActionBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKCallForAssistanceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallForAssistanceFragment.kt\ncom/disney/wdpro/dine/mvvm/assistance/KCallForAssistanceFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,140:1\n41#2,2:141\n29#2:143\n43#2:144\n19#2,3:145\n22#2:149\n19#3:148\n*S KotlinDebug\n*F\n+ 1 KCallForAssistanceFragment.kt\ncom/disney/wdpro/dine/mvvm/assistance/KCallForAssistanceFragment\n*L\n82#1:141,2\n82#1:143\n82#1:144\n72#1:145,3\n72#1:149\n72#1:148\n*E\n"})
public final class KCallForAssistanceFragment extends KDineBaseFragment {

    @NotNull
    private static final String ASSISTANCE_TYPE = "assistance_type";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DINE_RESERVATION_INFO = "dine_reservation_info";

    @Nullable
    private FragmentDineUiUnableToPerformActionBinding _binding;

    /* JADX INFO: renamed from: callForAssistanceViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy callForAssistanceViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.assistance.a
        public final Object invoke() {
            return KCallForAssistanceFragment.callForAssistanceViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<CallForAssistanceViewModel> callForAssistanceViewModelFactory;

    @Inject
    public DineConfiguration dineConfiguration;

    @Inject
    public HeaderActions headerActions;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/KCallForAssistanceFragment$Companion;", "", "<init>", "()V", "ASSISTANCE_TYPE", "", "DINE_RESERVATION_INFO", "newInstance", "Lcom/disney/wdpro/dine/mvvm/assistance/KCallForAssistanceFragment;", "assistanceType", "", "callForAssistanceDineReservation", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "dineReservationInfo", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(int assistanceType, @NotNull CallForAssistanceDineReservation dineReservationInfo) {
            Intrinsics.checkNotNullParameter(dineReservationInfo, "dineReservationInfo");
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(newInstance(assistanceType, dineReservationInfo)).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        @NotNull
        public final KCallForAssistanceFragment newInstance(int assistanceType) {
            KCallForAssistanceFragment kCallForAssistanceFragment = new KCallForAssistanceFragment();
            Bundle bundle = new Bundle(1);
            bundle.putInt(KCallForAssistanceFragment.ASSISTANCE_TYPE, assistanceType);
            kCallForAssistanceFragment.setArguments(bundle);
            return kCallForAssistanceFragment;
        }

        private Companion() {
        }

        @NotNull
        public final KCallForAssistanceFragment newInstance(int assistanceType, @NotNull CallForAssistanceDineReservation callForAssistanceDineReservation) {
            Intrinsics.checkNotNullParameter(callForAssistanceDineReservation, "callForAssistanceDineReservation");
            KCallForAssistanceFragment kCallForAssistanceFragment = new KCallForAssistanceFragment();
            Bundle bundle = new Bundle(2);
            bundle.putInt(KCallForAssistanceFragment.ASSISTANCE_TYPE, assistanceType);
            bundle.putParcelable(KCallForAssistanceFragment.DINE_RESERVATION_INFO, callForAssistanceDineReservation);
            kCallForAssistanceFragment.setArguments(bundle);
            return kCallForAssistanceFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallForAssistanceViewModel callForAssistanceViewModel_delegate$lambda$0(KCallForAssistanceFragment kCallForAssistanceFragment) {
        r rVarRequireActivity = kCallForAssistanceFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CallForAssistanceViewModel) v1.f(rVarRequireActivity, kCallForAssistanceFragment.getCallForAssistanceViewModelFactory()).a(CallForAssistanceViewModel.class);
    }

    private final FragmentDineUiUnableToPerformActionBinding getBinding() {
        FragmentDineUiUnableToPerformActionBinding fragmentDineUiUnableToPerformActionBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDineUiUnableToPerformActionBinding);
        return fragmentDineUiUnableToPerformActionBinding;
    }

    private final CallForAssistanceViewModel getCallForAssistanceViewModel() {
        return (CallForAssistanceViewModel) this.callForAssistanceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCallForAssistanceStateChanged(CallForAssistanceState state) {
        if (state instanceof CallForAssistanceState.Initialized) {
            updateAssistanceType(((CallForAssistanceState.Initialized) state).getModel());
        } else if (state instanceof CallForAssistanceState.PhoneClicked) {
            onPhoneClicked(((CallForAssistanceState.PhoneClicked) state).getAssistanceNumber());
        }
    }

    private final void onPhoneClicked(String assistanceNumber) {
        Context context = getContext();
        if (context != null) {
            ContextUtils.callPhoneNumber(context, assistanceNumber);
        }
    }

    private final void updateAssistanceType(CallForAssistanceModel model) {
        if (model != null) {
            getHeaderActions().updateTitle(model.getTitle());
            if (getDineConfiguration().getDestinationCode() == DestinationCode.WDW) {
                getBinding().ivDineNoReservations.setVisibility(0);
                getBinding().tvDineUnablePleaseCall.setVisibility(0);
                getBinding().tvDineUnableMessageCall.setVisibility(0);
                getBinding().tvDineUnablePleaseCall.setText(model.getCallText());
                getBinding().tvDineUnableMessageCall.setText(model.getCallPhoneNumberText());
            } else {
                getBinding().ivDineNoReservations.setVisibility(8);
                getBinding().tvDineUnablePleaseCall.setVisibility(8);
                getBinding().tvDineUnableMessageCall.setVisibility(8);
            }
            if (y.b(model.getDescription())) {
                getBinding().tvDineUnableMessageDesc.setVisibility(8);
            } else {
                getBinding().tvDineUnableMessageDesc.setText(model.getDescription());
            }
            if (y.b(model.getPolicyText())) {
                getBinding().tvDineUnablePolicy.setVisibility(4);
            } else {
                getBinding().tvDineUnablePolicy.setText(model.getPolicyText());
            }
        }
    }

    @NotNull
    public final k<CallForAssistanceViewModel> getCallForAssistanceViewModelFactory() {
        k<CallForAssistanceViewModel> kVar = this.callForAssistanceViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callForAssistanceViewModelFactory");
        return null;
    }

    @NotNull
    public final DineConfiguration getDineConfiguration() {
        DineConfiguration dineConfiguration = this.dineConfiguration;
        if (dineConfiguration != null) {
            return dineConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineConfiguration");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        b<CallForAssistanceState> callForAssistanceModelLiveData$dine_ui_release = getCallForAssistanceViewModel().getCallForAssistanceModelLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, callForAssistanceModelLiveData$dine_ui_release);
        callForAssistanceModelLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.assistance.KCallForAssistanceFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onCallForAssistanceStateChanged((CallForAssistanceState) t);
            }
        });
        getHeaderActions().showTitle(true);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Parcelable parcelable = arguments.getParcelable(DINE_RESERVATION_INFO);
            getCallForAssistanceViewModel().initializeData(arguments.getInt(ASSISTANCE_TYPE), parcelable instanceof CallForAssistanceDineReservation ? (CallForAssistanceDineReservation) parcelable : null);
        }
        getBinding().tvDineUnableMessageCall.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView = getBinding().tvDineUnablePleaseCall;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineUnablePleaseCall");
        ViewExtensionsKt.setAccessibilityDelegateActions(textView, true, new Pair[0]);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDineUiUnableToPerformActionBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setCallForAssistanceViewModelFactory(@NotNull k<CallForAssistanceViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.callForAssistanceViewModelFactory = kVar;
    }

    public final void setDineConfiguration(@NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(dineConfiguration, "<set-?>");
        this.dineConfiguration = dineConfiguration;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}
