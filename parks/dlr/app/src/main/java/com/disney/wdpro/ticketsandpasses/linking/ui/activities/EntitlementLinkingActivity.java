package com.disney.wdpro.ticketsandpasses.linking.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponentProvider;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFriendsAndFamilyFragment;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementLinkingActivity extends f {
    public static final int CODE_RESERVATION_REQUEST = 10000;
    public static final String SUCCESS = "success";

    @Inject
    protected n parkAppConfiguration;

    @Inject
    protected RemoteConfiguration remoteConfiguration;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        setResult(i2, intent);
        finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((EntitlementLinkingComponentProvider) getApplication()).getTicketsAndPassesLinkingComponent().inject(this);
        if (bundle == null) {
            Intent intent = new Intent((Context) this, (Class<?>) KEntitlementLinkingActivity.class);
            intent.putExtras(getIntent());
            if (intent.getSerializableExtra(EntitlementLinkingConstants.KEY_LINKING_STARTING_CLASS) != null) {
                intent.putExtra(EntitlementLinkingConstants.KEY_LINKING_STARTING_CLASS, intent.getSerializableExtra(EntitlementLinkingConstants.KEY_LINKING_STARTING_CLASS));
            } else if (DisneyThemePark.WDW.getDisneyThemeParkKey().equals(this.parkAppConfiguration.h())) {
                intent.putExtra(EntitlementLinkingConstants.KEY_LINKING_STARTING_CLASS, KEntitlementLinkingConfirmFriendsAndFamilyFragment.class);
            } else {
                intent.putExtra(EntitlementLinkingConstants.KEY_LINKING_STARTING_CLASS, KEntitlementLinkingConfirmFragment.class);
            }
            ((d) this).navigator.o(new IntentNavigationEntry.b(intent).withLoginCheck().w(com.disney.wdpro.aligator.d.STACK).v(1).withAnimations(new SlidingUpAnimation()).o().m());
        }
    }
}
