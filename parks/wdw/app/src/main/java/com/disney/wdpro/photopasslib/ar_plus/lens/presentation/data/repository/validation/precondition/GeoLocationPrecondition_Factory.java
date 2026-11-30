package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractor;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class GeoLocationPrecondition_Factory implements e<GeoLocationPrecondition> {
    private final j<LocationInteractor> locationInteractorProvider;

    private GeoLocationPrecondition_Factory(j<LocationInteractor> jVar) {
        this.locationInteractorProvider = jVar;
    }

    public static GeoLocationPrecondition_Factory create(j<LocationInteractor> jVar) {
        return new GeoLocationPrecondition_Factory(jVar);
    }

    public static GeoLocationPrecondition newInstance(LocationInteractor locationInteractor) {
        return new GeoLocationPrecondition(locationInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeoLocationPrecondition m20get() {
        return newInstance((LocationInteractor) this.locationInteractorProvider.get());
    }
}
