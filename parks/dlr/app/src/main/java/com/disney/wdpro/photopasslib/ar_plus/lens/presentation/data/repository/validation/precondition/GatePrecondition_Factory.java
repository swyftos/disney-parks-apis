package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class GatePrecondition_Factory implements e<GatePrecondition> {
    private final j<UserInteractor> userInteractorProvider;

    private GatePrecondition_Factory(j<UserInteractor> jVar) {
        this.userInteractorProvider = jVar;
    }

    public static GatePrecondition_Factory create(j<UserInteractor> jVar) {
        return new GatePrecondition_Factory(jVar);
    }

    public static GatePrecondition newInstance(UserInteractor userInteractor) {
        return new GatePrecondition(userInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GatePrecondition m19get() {
        return newInstance((UserInteractor) this.userInteractorProvider.get());
    }
}
