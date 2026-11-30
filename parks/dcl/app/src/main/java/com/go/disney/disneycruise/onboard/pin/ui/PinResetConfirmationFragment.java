package com.go.disney.disneycruise.onboard.pin.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.onboard.pin.R;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import com.go.disney.disneycruise.widget.ConfirmationView;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class PinResetConfirmationFragment extends DclFragment {

    @Inject
    public PinAnalytics pinAnalytics;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((DclOnBoardPinComponentProvider) getActivity().getApplication()).getDclOnboardPinComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_pin_reset_confirmation, viewGroup, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
        this.stackListener.updateTitle(getString(R.string.confirmation_success_header_title));
        ((ConfirmationView) view.findViewById(R.id.confirmation_view)).setConfirmationButtonClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinResetConfirmationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        this.pinAnalytics.trackResetPinDoneAction();
        getActivity().finish();
    }
}
