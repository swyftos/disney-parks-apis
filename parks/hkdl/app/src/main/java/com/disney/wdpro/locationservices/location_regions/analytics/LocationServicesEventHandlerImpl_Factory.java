package com.disney.wdpro.locationservices.location_regions.analytics;

import android.content.Context;
import com.disney.wdpro.httpclient.l;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationServicesEventHandlerImpl_Factory implements e<LocationServicesEventHandlerImpl> {
    private final j<Context> contextProvider;
    private final j<n> crashHelperProvider;
    private final j<l> httpApiClientProvider;

    private LocationServicesEventHandlerImpl_Factory(j<Context> jVar, j<l> jVar2, j<n> jVar3) {
        this.contextProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static LocationServicesEventHandlerImpl_Factory create(j<Context> jVar, j<l> jVar2, j<n> jVar3) {
        return new LocationServicesEventHandlerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static LocationServicesEventHandlerImpl newInstance(Context context, l lVar, n nVar) {
        return new LocationServicesEventHandlerImpl(context, lVar, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesEventHandlerImpl m351get() {
        return newInstance((Context) this.contextProvider.get(), (l) this.httpApiClientProvider.get(), (n) this.crashHelperProvider.get());
    }
}
