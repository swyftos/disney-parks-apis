package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
