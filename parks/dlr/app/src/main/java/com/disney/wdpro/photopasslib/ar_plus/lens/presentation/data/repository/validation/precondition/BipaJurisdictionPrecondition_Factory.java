package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class BipaJurisdictionPrecondition_Factory implements e<BipaJurisdictionPrecondition> {
    private final j<LocationInteractor> locationInteractorProvider;
    private final j<UserInteractor> userInteractorProvider;

    private BipaJurisdictionPrecondition_Factory(j<LocationInteractor> jVar, j<UserInteractor> jVar2) {
        this.locationInteractorProvider = jVar;
        this.userInteractorProvider = jVar2;
    }

    public static BipaJurisdictionPrecondition_Factory create(j<LocationInteractor> jVar, j<UserInteractor> jVar2) {
        return new BipaJurisdictionPrecondition_Factory(jVar, jVar2);
    }

    public static BipaJurisdictionPrecondition newInstance(LocationInteractor locationInteractor, UserInteractor userInteractor) {
        return new BipaJurisdictionPrecondition(locationInteractor, userInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BipaJurisdictionPrecondition m17get() {
        return newInstance((LocationInteractor) this.locationInteractorProvider.get(), (UserInteractor) this.userInteractorProvider.get());
    }
}
