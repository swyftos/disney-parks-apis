package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ItineraryItemTransformerUtils_Factory implements e<ItineraryItemTransformerUtils> {
    private final j<f> authenticationManagerProvider;

    private ItineraryItemTransformerUtils_Factory(j<f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static ItineraryItemTransformerUtils_Factory create(j<f> jVar) {
        return new ItineraryItemTransformerUtils_Factory(jVar);
    }

    public static ItineraryItemTransformerUtils newInstance(f fVar) {
        return new ItineraryItemTransformerUtils(fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryItemTransformerUtils m268get() {
        return newInstance((f) this.authenticationManagerProvider.get());
    }
}
