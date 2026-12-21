package com.go.disney.disneycruise.onboard.pin.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.onboard.pin.R;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.model.PinFlowType;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider;
import com.go.disney.disneycruise.onboard.pin.ui.adapter.PinCreationAdapter;
import com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate.PinCreationFormDelegate;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModelFactory;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import javax.inject.Inject;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PinCreationFragment extends DclFragment implements PinCreationFormDelegate.OnPinFieldInteractionListener {
    private static final String KEY_ARGS_FLOW = "argFlow";

    @Inject
    public AppMetricsHelper appMetricsHelper;
    private ContentLoadingDialog loaderDialog;
    private OnPinCreatedListener mListener;

    @Inject
    public PinAnalytics pinAnalytics;
    private Button pinButton;
    private PinCreationAdapter pinCreationAdapter;
    private PinFlowType pinFlowType;
    private PinViewModel pinViewModel;

    @Inject
    public PinViewModelFactory pinViewModelFactory;
    private RecyclerView recyclerView;

    public interface OnPinCreatedListener {
        void onPinCreated();
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static PinCreationFragment newInstance(PinFlowType pinFlowType) {
        Bundle bundle = new Bundle();
        bundle.putInt(KEY_ARGS_FLOW, pinFlowType.ordinal());
        PinCreationFragment pinCreationFragment = new PinCreationFragment();
        pinCreationFragment.setArguments(bundle);
        return pinCreationFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnPinCreatedListener) {
            this.mListener = (OnPinCreatedListener) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnPinCreatedListener");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle bundle) throws NoWhenBranchMatchedException {
        super.onCreate(bundle);
        ((DclOnBoardPinComponentProvider) getActivity().getApplication()).getDclOnboardPinComponent().inject(this);
        this.pinCreationAdapter = new PinCreationAdapter(this);
        PinViewModel pinViewModel = (PinViewModel) ViewModelProviders.of(this, this.pinViewModelFactory).get(PinViewModel.class);
        this.pinViewModel = pinViewModel;
        pinViewModel.getEnableCreationLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.processEnableCreationResult((Boolean) obj);
            }
        });
        this.pinViewModel.getErrorBannerLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((Integer) obj);
            }
        });
        this.pinViewModel.getPinCreationResourceLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                this.f$0.processPinCreationResult((Resource) obj);
            }
        });
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        this.loaderDialog = contentLoadingDialog;
        contentLoadingDialog.setMessage(R.string.pin_creation_screen_loader_message);
        this.loaderDialog.setCancelable(false);
        this.loaderDialog.setPosition(ContentLoadingDialog.Position.BOTTOM);
        PinFlowType pinFlowType = PinFlowType.values()[getArguments().getInt(KEY_ARGS_FLOW)];
        this.pinFlowType = pinFlowType;
        this.pinAnalytics.trackState(pinFlowType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Integer num) {
        KeyboardUtil.hideKeyboard(getActivity());
        showServiceErrorBanner(getString(num.intValue()), getString(R.string.something_went_wrong_text));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_pin_creation, viewGroup, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.stackListener.showHeader(0);
        this.stackListener.updateTitle(getString(R.string.header_pin_reset_landing_screen));
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
        this.pinButton = (Button) view.findViewById(R.id.pin_sequential_button);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.recyclerView);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.pinCreationAdapter);
        this.pinCreationAdapter.showElements();
        this.pinButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$1(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(View view) {
        this.pinAnalytics.trackProceedAction();
        if (isConnectedToShipNetwork()) {
            this.pinViewModel.createPin();
        } else {
            showNetworkErrorBannerIfNecessary();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processEnableCreationResult(Boolean bool) {
        if (bool != null) {
            this.pinButton.setEnabled(bool.booleanValue());
            if (bool.booleanValue()) {
                this.pinButton.setContentDescription(getString(R.string.create_pin_screen_accessibility_link_reservation));
            } else {
                this.pinButton.setContentDescription(getString(R.string.create_pin_screen_accessibility_link_reservation_disabled));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void processPinCreationResult(Resource<Object> resource) throws NoWhenBranchMatchedException {
        if (Status.LOADING.equals(resource.status)) {
            showLoader();
            return;
        }
        if (Status.SUCCESS.equals(resource.status)) {
            hideLoader();
            this.pinAnalytics.trackPinConfirmationState(this.pinFlowType);
            this.mListener.onPinCreated();
        } else if (Status.ERROR.equals(resource.status)) {
            hideLoader();
            if (resource.message != null) {
                Object obj = resource.data;
                if (obj instanceof Exception) {
                    this.appMetricsHelper.recordHandledException((Exception) obj);
                } else {
                    this.appMetricsHelper.recordHandledException(new Exception(resource.message));
                }
            }
            showServiceErrorBanner(getString(R.string.pin_creation_screen_error_message), getString(R.string.something_went_wrong_text));
        }
    }

    private void showLoader() {
        this.pinButton.setVisibility(4);
        this.loaderDialog.show();
    }

    private void hideLoader() {
        this.loaderDialog.instantDismiss();
        this.pinButton.setVisibility(0);
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate.PinCreationFormDelegate.OnPinFieldInteractionListener
    public void onPinFieldChanged(String str, String str2) {
        this.pinViewModel.onPinsChanged(str, str2);
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate.PinCreationFormDelegate.OnPinFieldInteractionListener
    public void onPinFormSelected() {
        hideCurrentErrorBanner();
    }
}
