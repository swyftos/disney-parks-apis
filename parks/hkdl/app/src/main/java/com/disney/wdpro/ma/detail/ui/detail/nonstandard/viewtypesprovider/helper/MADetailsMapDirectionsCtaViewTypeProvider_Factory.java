package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper;

import com.disney.wdpro.commons.n;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailsMapDirectionsCtaViewTypeProvider_Factory implements e<MADetailsMapDirectionsCtaViewTypeProvider> {
    private final j<n> parkAppConfigurationProvider;

    private MADetailsMapDirectionsCtaViewTypeProvider_Factory(j<n> jVar) {
        this.parkAppConfigurationProvider = jVar;
    }

    public static MADetailsMapDirectionsCtaViewTypeProvider_Factory create(j<n> jVar) {
        return new MADetailsMapDirectionsCtaViewTypeProvider_Factory(jVar);
    }

    public static MADetailsMapDirectionsCtaViewTypeProvider newInstance(n nVar) {
        return new MADetailsMapDirectionsCtaViewTypeProvider(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsMapDirectionsCtaViewTypeProvider m138get() {
        return newInstance((n) this.parkAppConfigurationProvider.get());
    }
}
