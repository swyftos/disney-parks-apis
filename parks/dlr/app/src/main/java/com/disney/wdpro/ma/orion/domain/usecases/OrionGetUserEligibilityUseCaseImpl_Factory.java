package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGetUserEligibilityUseCaseImpl_Factory implements e<OrionGetUserEligibilityUseCaseImpl> {
    private final j<o> crashHelperProvider;
    private final j<OrionEligibilityRepository> eligibilityRepositoryProvider;
    private final j<ProfileManager> profileManagerProvider;

    private OrionGetUserEligibilityUseCaseImpl_Factory(j<ProfileManager> jVar, j<OrionEligibilityRepository> jVar2, j<o> jVar3) {
        this.profileManagerProvider = jVar;
        this.eligibilityRepositoryProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static OrionGetUserEligibilityUseCaseImpl_Factory create(j<ProfileManager> jVar, j<OrionEligibilityRepository> jVar2, j<o> jVar3) {
        return new OrionGetUserEligibilityUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionGetUserEligibilityUseCaseImpl newInstance(ProfileManager profileManager, OrionEligibilityRepository orionEligibilityRepository, o oVar) {
        return new OrionGetUserEligibilityUseCaseImpl(profileManager, orionEligibilityRepository, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetUserEligibilityUseCaseImpl m121get() {
        return newInstance((ProfileManager) this.profileManagerProvider.get(), (OrionEligibilityRepository) this.eligibilityRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
