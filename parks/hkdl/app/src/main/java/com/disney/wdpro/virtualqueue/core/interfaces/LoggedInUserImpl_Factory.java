package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class LoggedInUserImpl_Factory implements e<LoggedInUserImpl> {
    private final j<ProfileManager> profileManagerProvider;

    private LoggedInUserImpl_Factory(j<ProfileManager> jVar) {
        this.profileManagerProvider = jVar;
    }

    public static LoggedInUserImpl_Factory create(j<ProfileManager> jVar) {
        return new LoggedInUserImpl_Factory(jVar);
    }

    public static LoggedInUserImpl newInstance() {
        return new LoggedInUserImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoggedInUserImpl m180get() {
        LoggedInUserImpl loggedInUserImplNewInstance = newInstance();
        LoggedInUserImpl_MembersInjector.injectProfileManager(loggedInUserImplNewInstance, (ProfileManager) this.profileManagerProvider.get());
        return loggedInUserImplNewInstance;
    }
}
