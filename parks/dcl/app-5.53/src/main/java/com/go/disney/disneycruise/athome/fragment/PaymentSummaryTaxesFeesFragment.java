package com.go.disney.disneycruise.athome.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.views.CloseHeaderView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PaymentSummaryTaxesFeesFragment extends AtHomeBaseFragment {
    private CloseHeaderView headerView;

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static PaymentSummaryTaxesFeesFragment newInstance() {
        return new PaymentSummaryTaxesFeesFragment();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_important_details, container, false);
        ((TextView) viewInflate.findViewById(R.id.important_details_content)).setText(getString(R.string.taxes_fees_port_expenses));
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CloseHeaderView closeHeaderView = (CloseHeaderView) view.findViewById(R.id.toolbar);
        this.headerView = closeHeaderView;
        closeHeaderView.findViewById(R.id.header_left_icon).setVisibility(8);
        this.headerView.setVisibility(0);
        setPaymentSummaryHeader(R.string.payment_summary_taxes_fees);
    }

    private void setPaymentSummaryHeader(int stringId) {
        this.headerView.setHeaderTitle(getString(stringId));
        this.headerView.sendAccessibilityEvent(8);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().trackState(AnalyticsConstants.TAXES_STATE);
    }
}
