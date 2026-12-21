package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyePairingFragment_MembersInjector implements MembersInjector<HawkeyePairingFragment> {
    public static void injectHawkeyePairingViewModelFactory(HawkeyePairingFragment hawkeyePairingFragment, DclViewModelFactory<HawkeyePairingViewModel> dclViewModelFactory) {
        hawkeyePairingFragment.hawkeyePairingViewModelFactory = dclViewModelFactory;
    }

    public static void injectAnalytics(HawkeyePairingFragment hawkeyePairingFragment, ManagementOptionsAnalytics managementOptionsAnalytics) {
        hawkeyePairingFragment.analytics = managementOptionsAnalytics;
    }
}
