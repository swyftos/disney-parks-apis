package com.disney.wdpro.secommerce.api.lexvas;

import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class MockSpecialEventsApiClientImpl_Factory implements e<MockSpecialEventsApiClientImpl> {
    private final j<SpecialEventCommerceLocalContext> specialEventCommerceLocalContextProvider;

    private MockSpecialEventsApiClientImpl_Factory(j<SpecialEventCommerceLocalContext> jVar) {
        this.specialEventCommerceLocalContextProvider = jVar;
    }

    public static MockSpecialEventsApiClientImpl_Factory create(j<SpecialEventCommerceLocalContext> jVar) {
        return new MockSpecialEventsApiClientImpl_Factory(jVar);
    }

    public static MockSpecialEventsApiClientImpl newInstance(SpecialEventCommerceLocalContext specialEventCommerceLocalContext) {
        return new MockSpecialEventsApiClientImpl(specialEventCommerceLocalContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MockSpecialEventsApiClientImpl m2get() {
        return newInstance((SpecialEventCommerceLocalContext) this.specialEventCommerceLocalContextProvider.get());
    }
}
