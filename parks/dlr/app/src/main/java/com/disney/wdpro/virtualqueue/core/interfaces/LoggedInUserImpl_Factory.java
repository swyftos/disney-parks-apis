package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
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
    public LoggedInUserImpl m163get() {
        LoggedInUserImpl loggedInUserImplNewInstance = newInstance();
        LoggedInUserImpl_MembersInjector.injectProfileManager(loggedInUserImplNewInstance, (ProfileManager) this.profileManagerProvider.get());
        return loggedInUserImplNewInstance;
    }
}
