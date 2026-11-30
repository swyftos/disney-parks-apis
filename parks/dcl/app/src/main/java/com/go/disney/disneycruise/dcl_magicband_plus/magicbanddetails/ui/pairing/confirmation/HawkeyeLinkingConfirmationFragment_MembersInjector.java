package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeLinkingConfirmationFragment_MembersInjector implements MembersInjector<HawkeyeLinkingConfirmationFragment> {
    public static void injectAnalytics(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, ManagementOptionsAnalytics managementOptionsAnalytics) {
        hawkeyeLinkingConfirmationFragment.analytics = managementOptionsAnalytics;
    }
}
