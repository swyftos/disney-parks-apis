package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ProfileViewActivity_MembersInjector implements MembersInjector<ProfileViewActivity> {
    public static void injectProfileConfiguration(ProfileViewActivity profileViewActivity, ProfileConfiguration profileConfiguration) {
        profileViewActivity.profileConfiguration = profileConfiguration;
    }
}
