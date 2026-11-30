package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AffiliationPrecondition_Factory implements e<AffiliationPrecondition> {
    private final j<UserInteractor> userInteractorProvider;

    private AffiliationPrecondition_Factory(j<UserInteractor> jVar) {
        this.userInteractorProvider = jVar;
    }

    public static AffiliationPrecondition_Factory create(j<UserInteractor> jVar) {
        return new AffiliationPrecondition_Factory(jVar);
    }

    public static AffiliationPrecondition newInstance(UserInteractor userInteractor) {
        return new AffiliationPrecondition(userInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationPrecondition m16get() {
        return newInstance((UserInteractor) this.userInteractorProvider.get());
    }
}
