package com.disney.wdpro.apcommerce.ui.fragments;

import android.net.Uri;
import android.view.View;
import com.disney.wdpro.apcommerce.GlobalResourceConstants;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class APUpgradesDownFragment extends APCommerceBaseDownFragment {

    @Inject
    GlobalResourceManager globalResourceManager;

    public static APUpgradesDownFragment newInstance() {
        return new APUpgradesDownFragment();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment
    protected void displayDownUI() {
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.APUpgradesDownFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                APUpgradesDownFragment.this.actionListener.goToBrowserAP(Uri.parse(StringUtils.addBaseUrlToLink(APUpgradesDownFragment.this.actionListener.getMobileWebTicketsUrlAP(), APUpgradesDownFragment.this.commonsEnvironment.getWebBaseUrl())));
            }
        });
        setDownDetails(this.globalResourceManager.getDfmSection(GlobalResourceConstants.DfmConstants.AP_UPGRADES));
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected CharSequence getTitle() {
        return this.globalResourceManager.getDfmSection(GlobalResourceConstants.DfmConstants.AP_UPGRADES).getTitle();
    }
}
