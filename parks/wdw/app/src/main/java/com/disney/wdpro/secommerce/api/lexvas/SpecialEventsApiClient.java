package com.disney.wdpro.secommerce.api.lexvas;

import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;
import java.io.IOException;

/* JADX INFO: loaded from: classes27.dex */
public interface SpecialEventsApiClient {
    AffiliationIdsResponse getAllowedAffiliationIds(AffiliationIdsRequestData affiliationIdsRequestData) throws IOException;

    Object getSpecialEventsResponse(SpecialEventsRequestData specialEventsRequestData) throws IOException;
}
