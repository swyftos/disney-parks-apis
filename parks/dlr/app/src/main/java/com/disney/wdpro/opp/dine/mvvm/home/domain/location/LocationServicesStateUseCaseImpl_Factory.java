package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class LocationServicesStateUseCaseImpl_Factory implements e<LocationServicesStateUseCaseImpl> {
    private final j<Context> contextProvider;

    private LocationServicesStateUseCaseImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static LocationServicesStateUseCaseImpl_Factory create(j<Context> jVar) {
        return new LocationServicesStateUseCaseImpl_Factory(jVar);
    }

    public static LocationServicesStateUseCaseImpl newInstance(Context context) {
        return new LocationServicesStateUseCaseImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesStateUseCaseImpl m156get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
