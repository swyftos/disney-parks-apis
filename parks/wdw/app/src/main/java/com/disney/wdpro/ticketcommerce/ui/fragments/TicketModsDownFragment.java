package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;

/* JADX INFO: loaded from: classes28.dex */
public class TicketModsDownFragment extends TicketCommerceDownFragment {
    public static final String UPGRADEABLE = "UPGRADEABLE";
    private boolean isUpgradeable;

    private void displayDownUI() {
        setDownDetails(this.globalResourceManager.getDfmSection(this.isUpgradeable ? "ticketUpgrades" : "ticketMods"));
        setScreenTitle();
    }

    public static TicketCommerceDownFragment newInstance(boolean z) {
        TicketModsDownFragment ticketModsDownFragment = new TicketModsDownFragment();
        ticketModsDownFragment.linkCategory = z ? AnalyticsContextData.CATEGORY_TKT_UPGRADE : AnalyticsContextData.CATEGORY_TKT_MOD;
        Bundle bundle = new Bundle();
        bundle.putBoolean("UPGRADEABLE", z);
        ticketModsDownFragment.setArguments(bundle);
        return ticketModsDownFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment, com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.globalResourceManager.getDfmSection(this.isUpgradeable ? "ticketUpgrades" : "ticketMods").getTitle();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.isUpgradeable = getArguments().getBoolean("UPGRADEABLE");
        showHeader();
        displayDownUI();
    }
}
