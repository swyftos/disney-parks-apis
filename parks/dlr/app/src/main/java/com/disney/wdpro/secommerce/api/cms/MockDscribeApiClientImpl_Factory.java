package com.disney.wdpro.secommerce.api.cms;

import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class MockDscribeApiClientImpl_Factory implements e<MockDscribeApiClientImpl> {
    private final j<SpecialEventCommerceLocalContext> specialEventCommerceLocalContextProvider;

    private MockDscribeApiClientImpl_Factory(j<SpecialEventCommerceLocalContext> jVar) {
        this.specialEventCommerceLocalContextProvider = jVar;
    }

    public static MockDscribeApiClientImpl_Factory create(j<SpecialEventCommerceLocalContext> jVar) {
        return new MockDscribeApiClientImpl_Factory(jVar);
    }

    public static MockDscribeApiClientImpl newInstance(SpecialEventCommerceLocalContext specialEventCommerceLocalContext) {
        return new MockDscribeApiClientImpl(specialEventCommerceLocalContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MockDscribeApiClientImpl m1get() {
        return newInstance((SpecialEventCommerceLocalContext) this.specialEventCommerceLocalContextProvider.get());
    }
}
