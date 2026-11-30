package com.disney.wdpro.park.activities;

import android.os.Bundle;
import com.disney.wdpro.park.fragments.r4;
import javax.inject.Inject;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class SettingsActivity extends com.disney.wdpro.commons.d {

    @Inject
    r4 settingsFragment;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(m6.activity_base);
        if (bundle == null) {
            getSupportFragmentManager().r().c(k6.fragment_container, this.settingsFragment, "TAG_SETTINGS_FRAGMENT").k();
        }
    }
}
