package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class ProfileViewFragment_MembersInjector implements MembersInjector<ProfileViewFragment> {
    public static void injectProfileConfiguration(ProfileViewFragment profileViewFragment, ProfileConfiguration profileConfiguration) {
        profileViewFragment.profileConfiguration = profileConfiguration;
    }
}
