package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class LoggedInUserImpl_MembersInjector implements b<LoggedInUserImpl> {
    private final j<ProfileManager> profileManagerProvider;

    private LoggedInUserImpl_MembersInjector(j<ProfileManager> jVar) {
        this.profileManagerProvider = jVar;
    }

    public static b<LoggedInUserImpl> create(j<ProfileManager> jVar) {
        return new LoggedInUserImpl_MembersInjector(jVar);
    }

    public static void injectProfileManager(LoggedInUserImpl loggedInUserImpl, ProfileManager profileManager) {
        loggedInUserImpl.profileManager = profileManager;
    }

    public void injectMembers(LoggedInUserImpl loggedInUserImpl) {
        injectProfileManager(loggedInUserImpl, (ProfileManager) this.profileManagerProvider.get());
    }
}
