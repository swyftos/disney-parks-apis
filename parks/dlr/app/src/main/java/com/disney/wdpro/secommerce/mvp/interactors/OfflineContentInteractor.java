package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface OfflineContentInteractor {
    void fetchAllowedAffiliationsList();

    @UIEvent
    void fetchSpecialEvents(String str, AffiliationIdsResponse affiliationIdsResponse);

    boolean isServiceReachable();
}
