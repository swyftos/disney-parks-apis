package com.disney.wdpro.secommerce.api.cms;

import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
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
    public MockDscribeApiClientImpl m234get() {
        return newInstance((SpecialEventCommerceLocalContext) this.specialEventCommerceLocalContextProvider.get());
    }
}
