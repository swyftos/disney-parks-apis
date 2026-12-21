package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileViewFragment_MembersInjector implements MembersInjector<ProfileViewFragment> {
    public static void injectProfileConfiguration(ProfileViewFragment profileViewFragment, ProfileConfiguration profileConfiguration) {
        profileViewFragment.profileConfiguration = profileConfiguration;
    }
}
