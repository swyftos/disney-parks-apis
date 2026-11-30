package com.disney.wdpro.profile_ui.ui.fragments;

import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseAvatarSelectorFragment_MembersInjector implements MembersInjector<BaseAvatarSelectorFragment> {
    public static void injectAvatarSorter(BaseAvatarSelectorFragment baseAvatarSelectorFragment, AvatarSorter avatarSorter) {
        baseAvatarSelectorFragment.avatarSorter = avatarSorter;
    }

    public static void injectReachabilityMonitor(BaseAvatarSelectorFragment baseAvatarSelectorFragment, ReachabilityMonitor reachabilityMonitor) {
        baseAvatarSelectorFragment.reachabilityMonitor = reachabilityMonitor;
    }
}
