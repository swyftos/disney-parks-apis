package com.disney.wdpro.secommerce.api.lexvas;

import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;
import com.google.common.base.y;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class MockSpecialEventsApiClientImpl implements SpecialEventsApiClient {
    private SpecialEventCommerceLocalContext specialEventCommerceLocalContext;

    @Inject
    public MockSpecialEventsApiClientImpl(SpecialEventCommerceLocalContext specialEventCommerceLocalContext) {
        this.specialEventCommerceLocalContext = specialEventCommerceLocalContext;
    }

    @Override // com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient
    public AffiliationIdsResponse getAllowedAffiliationIds(AffiliationIdsRequestData affiliationIdsRequestData) throws IOException {
        return null;
    }

    @Override // com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient
    public Object getSpecialEventsResponse(SpecialEventsRequestData specialEventsRequestData) throws IOException {
        boolean zB = y.b(specialEventsRequestData.getProductType());
        SpecialEventCommerceLocalContext specialEventCommerceLocalContext = this.specialEventCommerceLocalContext;
        return zB ? specialEventCommerceLocalContext.getSpecialEventsResponse() : specialEventCommerceLocalContext.getSpecialEventTicket();
    }
}
