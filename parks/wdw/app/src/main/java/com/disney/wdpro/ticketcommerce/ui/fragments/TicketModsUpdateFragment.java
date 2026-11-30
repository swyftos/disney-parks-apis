package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;

/* JADX INFO: loaded from: classes28.dex */
public class TicketModsUpdateFragment extends TicketCommerceUpdateFragment {
    public static final String UPGRADEABLE = "UPGRADEABLE";
    private boolean isUpgradeable;

    private void displayUpdateUI() {
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayUpdateUI$0(view);
            }
        });
        this.screenTitle.setText(getString(this.isUpgradeable ? R.string.ticket_commerce_upgrades_update_app_title : R.string.ticket_commerce_mods_update_app_title));
        this.updateMessageText.setText(getString(this.isUpgradeable ? R.string.ticket_commerce_upgrades_update_text : R.string.ticket_commerce_mods_update_text));
        String buttonTextForMobileWebUrl = this.ticketCommerceConfiguration.getButtonTextForMobileWebUrl();
        this.changeTicketsButton.setText(this.isUpgradeable ? getString(R.string.ticket_upgrades_down_buy_tickets, new Object[]{buttonTextForMobileWebUrl}) : getString(R.string.ticket_mods_down_buy_tickets, new Object[]{buttonTextForMobileWebUrl}));
        this.changeTicketsButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayUpdateUI$1(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayUpdateUI$0(View view) {
        this.actionListener.goToBrowser(Uri.parse(TextUtils.addBaseUrlToLink(this.ticketCommerceResourceProvider.provideUpdateButtonUrl(), this.commonsEnvironment.getWebBaseUrl())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayUpdateUI$1(View view) {
        this.actionListener.goToBrowser(Uri.parse(TextUtils.addBaseUrlToLink(this.ticketCommerceResourceProvider.provideBuyTicketUrl(), this.commonsEnvironment.getWebBaseUrl())));
    }

    public static TicketModsUpdateFragment newInstance(boolean z) {
        TicketModsUpdateFragment ticketModsUpdateFragment = new TicketModsUpdateFragment();
        ticketModsUpdateFragment.linkCategory = z ? AnalyticsContextData.CATEGORY_TKT_UPGRADE : AnalyticsContextData.CATEGORY_TKT_MOD;
        Bundle bundle = new Bundle();
        bundle.putBoolean("UPGRADEABLE", z);
        ticketModsUpdateFragment.setArguments(bundle);
        return ticketModsUpdateFragment;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.isUpgradeable = getArguments().getBoolean("UPGRADEABLE");
        displayUpdateUI();
    }
}
