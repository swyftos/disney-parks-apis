package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapper;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseRecyclerModelBuilder_Factory implements tk0.e<ReviewAndPurchaseRecyclerModelBuilder> {
    private final tk0.j<OppSession> oppSessionProvider;
    private final tk0.j<ResourceWrapper> resourceWrapperProvider;

    private ReviewAndPurchaseRecyclerModelBuilder_Factory(tk0.j<OppSession> jVar, tk0.j<ResourceWrapper> jVar2) {
        this.oppSessionProvider = jVar;
        this.resourceWrapperProvider = jVar2;
    }

    public static ReviewAndPurchaseRecyclerModelBuilder_Factory create(tk0.j<OppSession> jVar, tk0.j<ResourceWrapper> jVar2) {
        return new ReviewAndPurchaseRecyclerModelBuilder_Factory(jVar, jVar2);
    }

    public static ReviewAndPurchaseRecyclerModelBuilder newInstance(OppSession oppSession, ResourceWrapper resourceWrapper) {
        return new ReviewAndPurchaseRecyclerModelBuilder(oppSession, resourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAndPurchaseRecyclerModelBuilder m376get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (ResourceWrapper) this.resourceWrapperProvider.get());
    }
}
