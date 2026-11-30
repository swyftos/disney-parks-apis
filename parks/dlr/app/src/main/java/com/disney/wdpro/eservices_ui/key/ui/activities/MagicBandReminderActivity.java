package com.disney.wdpro.eservices_ui.key.ui.activities;

import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.eservices_ui.key.ui.fragments.MagicBandReminderFragment;
import com.disney.wdpro.support.activities.f;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class MagicBandReminderActivity extends f {
    private void manageToolBar() {
        getStackComponent().hideToolbarBackground();
        getStackComponent().getToolbar().getDividerView().setVisibility(8);
        getStackComponent().showDismissNavigation();
    }

    public void navigateToLearnMore(String str) {
        ((d) this).navigator.o(new IntentNavigationEntry.b(o0.d(str)).m());
        finish();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            ((d) this).navigator.v(MagicBandReminderFragment.newInstance()).m().navigate();
        }
        manageToolBar();
    }
}
