package com.go.disney.disneycruise.athome.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ConfirmationFragment extends AtHomeBaseFragment {
    public static final String CONFIRMATION_MSG = "confirmation_message";
    public static final String CONFIRMATION_TYPE = "confirmation_type";
    private String message;
    private String type;

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static ConfirmationFragment newInstance(String confirmationMessage, String type) {
        ConfirmationFragment confirmationFragment = new ConfirmationFragment();
        Bundle bundle = new Bundle();
        bundle.putString(CONFIRMATION_MSG, confirmationMessage);
        bundle.putString(CONFIRMATION_TYPE, type);
        confirmationFragment.setArguments(bundle);
        return confirmationFragment;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (getArguments() != null) {
            this.message = getArguments().getString(CONFIRMATION_MSG);
            this.type = getArguments().getString(CONFIRMATION_TYPE);
        }
        return inflater.inflate(R.layout.confirmation, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ((TextView) view.findViewById(R.id.confirmation_message)).setText(this.message);
        view.findViewById(R.id.done_button).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.ConfirmationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.CONFIRMATION_CONTEXT).trackAction(AnalyticsConstants.DONE_ACTION);
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(null, null, AnalyticsModel.filterAlphaNumericLowercase(this.type), AnalyticsConstants.SELF_SERVICE_COMPLETED, Integer.toString(1))).trackState(AnalyticsConstants.ATHOME_STATE + AnalyticsModel.filterAlphaNumericLowercase(this.type) + AnalyticsConstants.CONFIRMATION_STATE);
    }
}
