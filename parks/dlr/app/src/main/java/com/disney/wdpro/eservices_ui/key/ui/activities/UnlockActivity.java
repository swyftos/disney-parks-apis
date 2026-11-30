package com.disney.wdpro.eservices_ui.key.ui.activities;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.support.anim.e;
import com.squareup.otto.Subscribe;
import ho.d;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class UnlockActivity extends BaseUnlockActivity {
    private Fragment getFragment(String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager != null) {
            return supportFragmentManager.o0(str);
        }
        return null;
    }

    private ResortKeyFragment getResortKeyFragment() {
        ResortKeyFragment fragment = getFragment(ResortKeyFragment.class.getSimpleName());
        if (fragment instanceof ResortKeyFragment) {
            return fragment;
        }
        return null;
    }

    private boolean isFragmentVisible(Fragment fragment) {
        return fragment != null && fragment.isVisible();
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        if (i == 1) {
            ResortKeyFragment resortKeyFragment = getResortKeyFragment();
            if (isFragmentVisible(resortKeyFragment)) {
                resortKeyFragment.onEnabledBluetoothCompleted(i2);
            }
        }
    }

    @Subscribe
    public void onFindOnMapFacilityEvent(d.a aVar) {
        ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(aVar.a(), true)).o(R.id.fragment_container).withAnimations(new e()).navigate();
    }
}
