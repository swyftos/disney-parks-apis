package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
