package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciTermsAndConditionsRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideOlciTermsAndConditionsViewModelFactory implements e<r1> {
    private final ResortCheckInModule module;
    private final j<OlciTermsAndConditionsRepository> olciTermsAndConditionsRepositoryProvider;

    private ResortCheckInModule_ProvideOlciTermsAndConditionsViewModelFactory(ResortCheckInModule resortCheckInModule, j<OlciTermsAndConditionsRepository> jVar) {
        this.module = resortCheckInModule;
        this.olciTermsAndConditionsRepositoryProvider = jVar;
    }

    public static ResortCheckInModule_ProvideOlciTermsAndConditionsViewModelFactory create(ResortCheckInModule resortCheckInModule, j<OlciTermsAndConditionsRepository> jVar) {
        return new ResortCheckInModule_ProvideOlciTermsAndConditionsViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 provideOlciTermsAndConditionsViewModel(ResortCheckInModule resortCheckInModule, OlciTermsAndConditionsRepository olciTermsAndConditionsRepository) {
        return (r1) i.e(resortCheckInModule.provideOlciTermsAndConditionsViewModel(olciTermsAndConditionsRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m115get() {
        return provideOlciTermsAndConditionsViewModel(this.module, (OlciTermsAndConditionsRepository) this.olciTermsAndConditionsRepositoryProvider.get());
    }
}
