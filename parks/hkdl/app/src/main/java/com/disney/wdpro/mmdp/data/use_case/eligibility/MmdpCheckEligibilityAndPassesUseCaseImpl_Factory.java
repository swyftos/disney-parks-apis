package com.disney.wdpro.mmdp.data.use_case.eligibility;

import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpCheckEligibilityAndPassesUseCaseImpl_Factory implements e<MmdpCheckEligibilityAndPassesUseCaseImpl> {
    private final j<MmdpGuestPassesDetailRepository> digitalPassInformationRepositoryProvider;
    private final j<MmdpEligibilityInformationRepository> eligibilityInformationRepositoryProvider;

    private MmdpCheckEligibilityAndPassesUseCaseImpl_Factory(j<MmdpEligibilityInformationRepository> jVar, j<MmdpGuestPassesDetailRepository> jVar2) {
        this.eligibilityInformationRepositoryProvider = jVar;
        this.digitalPassInformationRepositoryProvider = jVar2;
    }

    public static MmdpCheckEligibilityAndPassesUseCaseImpl_Factory create(j<MmdpEligibilityInformationRepository> jVar, j<MmdpGuestPassesDetailRepository> jVar2) {
        return new MmdpCheckEligibilityAndPassesUseCaseImpl_Factory(jVar, jVar2);
    }

    public static MmdpCheckEligibilityAndPassesUseCaseImpl newInstance(MmdpEligibilityInformationRepository mmdpEligibilityInformationRepository, MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository) {
        return new MmdpCheckEligibilityAndPassesUseCaseImpl(mmdpEligibilityInformationRepository, mmdpGuestPassesDetailRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpCheckEligibilityAndPassesUseCaseImpl m126get() {
        return newInstance((MmdpEligibilityInformationRepository) this.eligibilityInformationRepositoryProvider.get(), (MmdpGuestPassesDetailRepository) this.digitalPassInformationRepositoryProvider.get());
    }
}
