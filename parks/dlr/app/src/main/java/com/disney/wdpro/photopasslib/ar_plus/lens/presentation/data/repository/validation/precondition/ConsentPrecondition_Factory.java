package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ConsentPrecondition_Factory implements e<ConsentPrecondition> {
    private final j<UserInteractor> userInteractorProvider;

    private ConsentPrecondition_Factory(j<UserInteractor> jVar) {
        this.userInteractorProvider = jVar;
    }

    public static ConsentPrecondition_Factory create(j<UserInteractor> jVar) {
        return new ConsentPrecondition_Factory(jVar);
    }

    public static ConsentPrecondition newInstance(UserInteractor userInteractor) {
        return new ConsentPrecondition(userInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConsentPrecondition m18get() {
        return newInstance((UserInteractor) this.userInteractorProvider.get());
    }
}
