package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class TicketsAndPassesProfileManagerImpl_Factory implements jm0.e<TicketsAndPassesProfileManagerImpl> {
    private final j<ProfileManager> profileManagerProvider;

    private TicketsAndPassesProfileManagerImpl_Factory(j<ProfileManager> jVar) {
        this.profileManagerProvider = jVar;
    }

    public static TicketsAndPassesProfileManagerImpl_Factory create(j<ProfileManager> jVar) {
        return new TicketsAndPassesProfileManagerImpl_Factory(jVar);
    }

    public static TicketsAndPassesProfileManagerImpl newInstance(ProfileManager profileManager) {
        return new TicketsAndPassesProfileManagerImpl(profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesProfileManagerImpl m66get() {
        return newInstance((ProfileManager) this.profileManagerProvider.get());
    }
}
