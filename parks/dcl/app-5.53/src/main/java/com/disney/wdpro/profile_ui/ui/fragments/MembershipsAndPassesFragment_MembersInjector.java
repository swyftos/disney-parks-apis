package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MembershipsAndPassesFragment_MembersInjector implements MembersInjector<MembershipsAndPassesFragment> {
    public static void injectTime(MembershipsAndPassesFragment membershipsAndPassesFragment, Time time) {
        membershipsAndPassesFragment.time = time;
    }

    public static void injectProfilePluginProvider(MembershipsAndPassesFragment membershipsAndPassesFragment, ProfilePluginProvider profilePluginProvider) {
        membershipsAndPassesFragment.profilePluginProvider = profilePluginProvider;
    }

    public static void injectProfileConfiguration(MembershipsAndPassesFragment membershipsAndPassesFragment, ProfileConfiguration profileConfiguration) {
        membershipsAndPassesFragment.profileConfiguration = profileConfiguration;
    }
}
