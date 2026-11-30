package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyePairingFragment_MembersInjector implements MembersInjector<HawkeyePairingFragment> {
    public static void injectHawkeyePairingViewModelFactory(HawkeyePairingFragment hawkeyePairingFragment, DclViewModelFactory<HawkeyePairingViewModel> dclViewModelFactory) {
        hawkeyePairingFragment.hawkeyePairingViewModelFactory = dclViewModelFactory;
    }

    public static void injectAnalytics(HawkeyePairingFragment hawkeyePairingFragment, ManagementOptionsAnalytics managementOptionsAnalytics) {
        hawkeyePairingFragment.analytics = managementOptionsAnalytics;
    }
}
