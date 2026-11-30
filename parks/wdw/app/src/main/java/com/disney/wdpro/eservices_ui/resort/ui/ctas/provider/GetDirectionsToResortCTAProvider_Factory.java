package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facilityui.fragments.y0;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class GetDirectionsToResortCTAProvider_Factory implements e<GetDirectionsToResortCTAProvider> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final j<y0> facilityConfigProvider;

    private GetDirectionsToResortCTAProvider_Factory(j<Context> jVar, j<y0> jVar2, j<k> jVar3, j<com.disney.wdpro.facilityui.manager.k> jVar4) {
        this.contextProvider = jVar;
        this.facilityConfigProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.facetCategoryConfigProvider = jVar4;
    }

    public static GetDirectionsToResortCTAProvider_Factory create(j<Context> jVar, j<y0> jVar2, j<k> jVar3, j<com.disney.wdpro.facilityui.manager.k> jVar4) {
        return new GetDirectionsToResortCTAProvider_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static GetDirectionsToResortCTAProvider newInstance(Context context, y0 y0Var, k kVar, com.disney.wdpro.facilityui.manager.k kVar2) {
        return new GetDirectionsToResortCTAProvider(context, y0Var, kVar, kVar2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetDirectionsToResortCTAProvider m393get() {
        return newInstance((Context) this.contextProvider.get(), (y0) this.facilityConfigProvider.get(), (k) this.analyticsHelperProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facetCategoryConfigProvider.get());
    }
}
