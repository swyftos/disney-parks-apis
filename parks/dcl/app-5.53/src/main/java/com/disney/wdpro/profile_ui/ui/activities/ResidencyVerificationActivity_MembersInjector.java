package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ResidencyVerificationActivity_MembersInjector implements MembersInjector<ResidencyVerificationActivity> {
    public static void injectProfileManager(ResidencyVerificationActivity residencyVerificationActivity, ProfileManager profileManager) {
        residencyVerificationActivity.profileManager = profileManager;
    }

    public static void injectProfileConfiguration(ResidencyVerificationActivity residencyVerificationActivity, ProfileConfiguration profileConfiguration) {
        residencyVerificationActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectCommonsEnviromnent(ResidencyVerificationActivity residencyVerificationActivity, CommonsEnvironment commonsEnvironment) {
        residencyVerificationActivity.commonsEnviromnent = commonsEnvironment;
    }
}
