package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciSimplPetPolicyViewModel_Factory implements e<OlciSimplPetPolicyViewModel> {
    private final j<OlciSimplPetPolicyRepository> petPolicyRepositoryProvider;

    private OlciSimplPetPolicyViewModel_Factory(j<OlciSimplPetPolicyRepository> jVar) {
        this.petPolicyRepositoryProvider = jVar;
    }

    public static OlciSimplPetPolicyViewModel_Factory create(j<OlciSimplPetPolicyRepository> jVar) {
        return new OlciSimplPetPolicyViewModel_Factory(jVar);
    }

    public static OlciSimplPetPolicyViewModel newInstance(OlciSimplPetPolicyRepository olciSimplPetPolicyRepository) {
        return new OlciSimplPetPolicyViewModel(olciSimplPetPolicyRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciSimplPetPolicyViewModel m370get() {
        return newInstance((OlciSimplPetPolicyRepository) this.petPolicyRepositoryProvider.get());
    }
}
