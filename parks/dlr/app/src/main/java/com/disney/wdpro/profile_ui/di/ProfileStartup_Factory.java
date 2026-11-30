package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileStartup_Factory implements e<ProfileStartup> {
    private final j<IdentityManager> identityManagerProvider;

    private ProfileStartup_Factory(j<IdentityManager> jVar) {
        this.identityManagerProvider = jVar;
    }

    public static ProfileStartup_Factory create(j<IdentityManager> jVar) {
        return new ProfileStartup_Factory(jVar);
    }

    public static ProfileStartup newInstance(IdentityManager identityManager) {
        return new ProfileStartup(identityManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileStartup m501get() {
        return newInstance((IdentityManager) this.identityManagerProvider.get());
    }
}
