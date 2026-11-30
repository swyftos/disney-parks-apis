package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciTermsAndConditionsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciTermsAndConditionsViewModel_Factory implements e<OlciTermsAndConditionsViewModel> {
    private final j<OlciTermsAndConditionsRepository> olciTermsAndConditionsRepositoryProvider;

    private OlciTermsAndConditionsViewModel_Factory(j<OlciTermsAndConditionsRepository> jVar) {
        this.olciTermsAndConditionsRepositoryProvider = jVar;
    }

    public static OlciTermsAndConditionsViewModel_Factory create(j<OlciTermsAndConditionsRepository> jVar) {
        return new OlciTermsAndConditionsViewModel_Factory(jVar);
    }

    public static OlciTermsAndConditionsViewModel newInstance(OlciTermsAndConditionsRepository olciTermsAndConditionsRepository) {
        return new OlciTermsAndConditionsViewModel(olciTermsAndConditionsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciTermsAndConditionsViewModel m371get() {
        return newInstance((OlciTermsAndConditionsRepository) this.olciTermsAndConditionsRepositoryProvider.get());
    }
}
