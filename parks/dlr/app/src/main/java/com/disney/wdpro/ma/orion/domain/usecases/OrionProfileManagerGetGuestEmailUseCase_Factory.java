package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionProfileManagerGetGuestEmailUseCase_Factory implements e<OrionProfileManagerGetGuestEmailUseCase> {
    private final j<ProfileManager> profileManagerProvider;

    private OrionProfileManagerGetGuestEmailUseCase_Factory(j<ProfileManager> jVar) {
        this.profileManagerProvider = jVar;
    }

    public static OrionProfileManagerGetGuestEmailUseCase_Factory create(j<ProfileManager> jVar) {
        return new OrionProfileManagerGetGuestEmailUseCase_Factory(jVar);
    }

    public static OrionProfileManagerGetGuestEmailUseCase newInstance(ProfileManager profileManager) {
        return new OrionProfileManagerGetGuestEmailUseCase(profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionProfileManagerGetGuestEmailUseCase m122get() {
        return newInstance((ProfileManager) this.profileManagerProvider.get());
    }
}
