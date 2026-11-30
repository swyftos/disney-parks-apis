package com.disney.wdpro.apcommerce.ui.fragments;

import android.net.Uri;
import android.view.View;
import com.disney.wdpro.apcommerce.GlobalResourceConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.DfmAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APSalesDownFragment extends APCommerceBaseDownFragment {
    private static final String TAG = "APSalesDownFragment";

    @Inject
    GlobalResourceManager globalResourceManager;

    public static APSalesDownFragment newInstance() {
        return new APSalesDownFragment();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment
    protected void displayDownUI() {
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.APSalesDownFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((APCommerceBaseDownFragment) APSalesDownFragment.this).actionListener.goToBrowserAP(Uri.parse(StringUtils.addBaseUrlToLink(((APCommerceBaseDownFragment) APSalesDownFragment.this).actionListener.getMobileWebTicketsUrlAP(), APSalesDownFragment.this.commonsEnvironment.getWebBaseUrl())));
            }
        });
        setDownDetails(this.globalResourceManager.getDfmSection(GlobalResourceConstants.DfmConstants.AP_SALES));
        if (this.apCommerceConfiguration.getThemePark() == DisneyThemePark.DLR) {
            new DfmAnalyticsManager(getActivity().getApplication().u().getAnalyticsHelper(), TrackStates.MAGIC_KEY_DFM, TAG).trackState();
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public String getAnalyticsPageName() {
        return this.apCommerceConfiguration.getThemePark() == DisneyThemePark.DLR ? TrackStates.MAGIC_KEY_DFM : "ignore";
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected CharSequence getTitle() {
        return this.globalResourceManager.getDfmSection(GlobalResourceConstants.DfmConstants.AP_SALES).getTitle();
    }
}
