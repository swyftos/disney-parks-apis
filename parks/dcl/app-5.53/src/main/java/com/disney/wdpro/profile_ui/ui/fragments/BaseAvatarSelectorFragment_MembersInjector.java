package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class BaseAvatarSelectorFragment_MembersInjector implements MembersInjector<BaseAvatarSelectorFragment> {
    public static void injectAvatarSorter(BaseAvatarSelectorFragment baseAvatarSelectorFragment, AvatarSorter avatarSorter) {
        baseAvatarSelectorFragment.avatarSorter = avatarSorter;
    }

    public static void injectReachabilityMonitor(BaseAvatarSelectorFragment baseAvatarSelectorFragment, ReachabilityMonitor reachabilityMonitor) {
        baseAvatarSelectorFragment.reachabilityMonitor = reachabilityMonitor;
    }
}
