package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class ItineraryItemTransformerUtils_Factory implements e<ItineraryItemTransformerUtils> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private ItineraryItemTransformerUtils_Factory(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static ItineraryItemTransformerUtils_Factory create(j<AuthenticationManager> jVar) {
        return new ItineraryItemTransformerUtils_Factory(jVar);
    }

    public static ItineraryItemTransformerUtils newInstance(AuthenticationManager authenticationManager) {
        return new ItineraryItemTransformerUtils(authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryItemTransformerUtils m268get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
