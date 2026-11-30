package com.disney.wdpro.locationservices.location_regions.analytics;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.l;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationServicesEventHandlerImpl_Factory implements e<LocationServicesEventHandlerImpl> {
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<l> httpApiClientProvider;

    private LocationServicesEventHandlerImpl_Factory(j<Context> jVar, j<l> jVar2, j<o> jVar3) {
        this.contextProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static LocationServicesEventHandlerImpl_Factory create(j<Context> jVar, j<l> jVar2, j<o> jVar3) {
        return new LocationServicesEventHandlerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static LocationServicesEventHandlerImpl newInstance(Context context, l lVar, o oVar) {
        return new LocationServicesEventHandlerImpl(context, lVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesEventHandlerImpl m89get() {
        return newInstance((Context) this.contextProvider.get(), (l) this.httpApiClientProvider.get(), (o) this.crashHelperProvider.get());
    }
}
