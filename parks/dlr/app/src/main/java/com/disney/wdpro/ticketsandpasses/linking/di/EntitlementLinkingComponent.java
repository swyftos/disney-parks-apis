package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.ticketsandpasses.linking.ui.activities.EntitlementLinkingActivity;
import com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.EntitlementLinkingDownFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface EntitlementLinkingComponent {
    void inject(EntitlementLinkingActivity entitlementLinkingActivity);

    void inject(KEntitlementLinkingActivity kEntitlementLinkingActivity);

    void inject(EntitlementLinkingDownFragment entitlementLinkingDownFragment);

    void inject(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment);
}
