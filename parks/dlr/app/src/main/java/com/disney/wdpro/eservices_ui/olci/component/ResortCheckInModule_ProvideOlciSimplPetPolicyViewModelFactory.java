package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideOlciSimplPetPolicyViewModelFactory implements e<r1> {
    private final ResortCheckInModule module;
    private final j<OlciSimplPetPolicyRepository> petPolicyRepositoryProvider;

    private ResortCheckInModule_ProvideOlciSimplPetPolicyViewModelFactory(ResortCheckInModule resortCheckInModule, j<OlciSimplPetPolicyRepository> jVar) {
        this.module = resortCheckInModule;
        this.petPolicyRepositoryProvider = jVar;
    }

    public static ResortCheckInModule_ProvideOlciSimplPetPolicyViewModelFactory create(ResortCheckInModule resortCheckInModule, j<OlciSimplPetPolicyRepository> jVar) {
        return new ResortCheckInModule_ProvideOlciSimplPetPolicyViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 provideOlciSimplPetPolicyViewModel(ResortCheckInModule resortCheckInModule, OlciSimplPetPolicyRepository olciSimplPetPolicyRepository) {
        return (r1) i.e(resortCheckInModule.provideOlciSimplPetPolicyViewModel(olciSimplPetPolicyRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m113get() {
        return provideOlciSimplPetPolicyViewModel(this.module, (OlciSimplPetPolicyRepository) this.petPolicyRepositoryProvider.get());
    }
}
