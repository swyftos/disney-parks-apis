package com.disney.wdpro.park.activities;

import android.os.Bundle;
import com.disney.wdpro.park.fragments.r4;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class SettingsActivity extends com.disney.wdpro.commons.d {
    public static final String FRAGMENT_TAG = "TAG_SETTINGS_FRAGMENT";

    @Inject
    r4 settingsFragment;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(y6.activity_base);
        if (bundle == null) {
            getSupportFragmentManager().r().c(w6.fragment_container, this.settingsFragment, FRAGMENT_TAG).k();
        }
    }
}
