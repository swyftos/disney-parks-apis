package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.ticketsandpasses.linking.ui.activities.EntitlementLinkingActivity;
import com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.EntitlementLinkingDownFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFriendsAndFamilyFragment;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class EntitlementLinkingBindingModule {
    abstract EntitlementLinkingActivity contributeEntitlementLinkingActivity();

    abstract EntitlementLinkingDownFragment contributeEntitlementLinkingDownFragment();

    abstract KEntitlementLinkingActivity contributeKEntitlementLinkingActivity();

    abstract KEntitlementLinkingBaseFragment contributeKEntitlementLinkingBaseFragment();

    abstract KEntitlementLinkingConfirmFragment contributeKEntitlementLinkingConfirmFragment();

    abstract KEntitlementLinkingConfirmFriendsAndFamilyFragment contributeKEntitlementLinkingConfirmFriendsAndFamilyFragment();
}
