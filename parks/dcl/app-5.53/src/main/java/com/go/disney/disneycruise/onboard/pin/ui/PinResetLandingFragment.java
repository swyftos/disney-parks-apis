package com.go.disney.disneycruise.onboard.pin.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.onboard.pin.R;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.model.PinUiModel;
import com.go.disney.disneycruise.onboard.pin.di.InjectorKt;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModelFactory;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinResetLandingFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010&\u001a\u00020\u001bH\u0002J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/ui/PinResetLandingFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "resetButton", "Landroid/widget/Button;", "onInteractionListener", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinResetLandingFragment$OnInteractionListener;", "pinViewModelFactory", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModelFactory;", "getPinViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModelFactory;", "setPinViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModelFactory;)V", "pinAnalytics", "Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;", "getPinAnalytics", "()Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;", "setPinAnalytics", "(Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;)V", "pinViewModel", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "getPinViewModel", "()Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "setPinViewModel", "(Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "resetPinFlow", "onAttach", "context", "Landroid/content/Context;", "OnInteractionListener", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PinResetLandingFragment extends DclFragment {
    private OnInteractionListener onInteractionListener;

    @Inject
    public PinAnalytics pinAnalytics;
    public PinViewModel pinViewModel;

    @Inject
    public PinViewModelFactory pinViewModelFactory;
    private Button resetButton;

    /* JADX INFO: compiled from: PinResetLandingFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/ui/PinResetLandingFragment$OnInteractionListener;", "", "onResetButtonClicked", "", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnInteractionListener {
        void onResetButtonClicked();
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final PinViewModelFactory getPinViewModelFactory() {
        PinViewModelFactory pinViewModelFactory = this.pinViewModelFactory;
        if (pinViewModelFactory != null) {
            return pinViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pinViewModelFactory");
        return null;
    }

    public final void setPinViewModelFactory(PinViewModelFactory pinViewModelFactory) {
        Intrinsics.checkNotNullParameter(pinViewModelFactory, "<set-?>");
        this.pinViewModelFactory = pinViewModelFactory;
    }

    public final PinAnalytics getPinAnalytics() {
        PinAnalytics pinAnalytics = this.pinAnalytics;
        if (pinAnalytics != null) {
            return pinAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pinAnalytics");
        return null;
    }

    public final void setPinAnalytics(PinAnalytics pinAnalytics) {
        Intrinsics.checkNotNullParameter(pinAnalytics, "<set-?>");
        this.pinAnalytics = pinAnalytics;
    }

    public final PinViewModel getPinViewModel() {
        PinViewModel pinViewModel = this.pinViewModel;
        if (pinViewModel != null) {
            return pinViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
        return null;
    }

    public final void setPinViewModel(PinViewModel pinViewModel) {
        Intrinsics.checkNotNullParameter(pinViewModel, "<set-?>");
        this.pinViewModel = pinViewModel;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InjectorKt.getPinComponent(this).inject(this);
        setPinViewModel((PinViewModel) ViewModelProviders.of(this, getPinViewModelFactory()).get(PinViewModel.class));
        getPinViewModel().getShipConnectivityLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                PinResetLandingFragment.onCreate$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        getPinViewModel().getActionsLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                PinResetLandingFragment.onCreate$lambda$1(this.f$0, (PinUiModel) obj);
            }
        });
        getPinAnalytics().trackResetPinLandingState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(PinResetLandingFragment pinResetLandingFragment, Boolean bool) {
        Button button = pinResetLandingFragment.resetButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetButton");
            button = null;
        }
        button.setEnabled(bool != null && bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreate$lambda$1(PinResetLandingFragment pinResetLandingFragment, PinUiModel pinUiModel) throws NoWhenBranchMatchedException {
        if (pinUiModel instanceof PinUiModel.ShowPinCreation) {
            pinResetLandingFragment.resetPinFlow();
        } else {
            if (!(pinUiModel instanceof PinUiModel.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            PinUiModel.Error error = (PinUiModel.Error) pinUiModel;
            pinResetLandingFragment.showServiceErrorBanner((CharSequence) pinResetLandingFragment.getString(error.getMessage()), (CharSequence) pinResetLandingFragment.getString(error.getTitle()), false, new ReportPrefs(true, null));
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_pin_reset_landing, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
        DclStackActivityType dclStackActivityType = this.stackListener;
        String string = getString(R.string.header_pin_reset_landing_screen);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dclStackActivityType.updateTitle(string);
        Button button = (Button) view.findViewById(R.id.reset_pin_button);
        this.resetButton = button;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PinResetLandingFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(PinResetLandingFragment pinResetLandingFragment, View view) {
        pinResetLandingFragment.getPinViewModel().checkPinStatusFromLanding();
    }

    private final void resetPinFlow() {
        hideServiceErrorBanner();
        OnInteractionListener onInteractionListener = this.onInteractionListener;
        if (onInteractionListener != null) {
            onInteractionListener.onResetButtonClicked();
        }
        getPinAnalytics().trackEnterNewPinAction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof PinCreationFragment.OnPinCreatedListener) {
            this.onInteractionListener = context instanceof OnInteractionListener ? (OnInteractionListener) context : null;
            return;
        }
        throw new RuntimeException(context + " must implement OnInteractionListener");
    }
}
