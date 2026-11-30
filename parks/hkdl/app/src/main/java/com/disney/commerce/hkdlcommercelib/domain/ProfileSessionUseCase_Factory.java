package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.ProfileSessionRepository;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.MembershipUseCase;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProfileSessionUseCase_Factory implements dl0.e<ProfileSessionUseCase> {
    private final j<MembershipUseCase> membershipUseCaseProvider;
    private final j<HKDLProfileEnvironment> profileEnvProvider;
    private final j<ProfileSessionRepository> profileSessionRepositoryProvider;

    private ProfileSessionUseCase_Factory(j<ProfileSessionRepository> jVar, j<MembershipUseCase> jVar2, j<HKDLProfileEnvironment> jVar3) {
        this.profileSessionRepositoryProvider = jVar;
        this.membershipUseCaseProvider = jVar2;
        this.profileEnvProvider = jVar3;
    }

    public static ProfileSessionUseCase_Factory create(j<ProfileSessionRepository> jVar, j<MembershipUseCase> jVar2, j<HKDLProfileEnvironment> jVar3) {
        return new ProfileSessionUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileSessionUseCase newInstance(ProfileSessionRepository profileSessionRepository, MembershipUseCase membershipUseCase, HKDLProfileEnvironment hKDLProfileEnvironment) {
        return new ProfileSessionUseCase(profileSessionRepository, membershipUseCase, hKDLProfileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileSessionUseCase m119get() {
        return newInstance((ProfileSessionRepository) this.profileSessionRepositoryProvider.get(), (MembershipUseCase) this.membershipUseCaseProvider.get(), (HKDLProfileEnvironment) this.profileEnvProvider.get());
    }
}
