package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class UnderAgePrecondition_Factory implements e<UnderAgePrecondition> {
    private final j<UserInteractor> userInteractorProvider;

    private UnderAgePrecondition_Factory(j<UserInteractor> jVar) {
        this.userInteractorProvider = jVar;
    }

    public static UnderAgePrecondition_Factory create(j<UserInteractor> jVar) {
        return new UnderAgePrecondition_Factory(jVar);
    }

    public static UnderAgePrecondition newInstance(UserInteractor userInteractor) {
        return new UnderAgePrecondition(userInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UnderAgePrecondition m21get() {
        return newInstance((UserInteractor) this.userInteractorProvider.get());
    }
}
