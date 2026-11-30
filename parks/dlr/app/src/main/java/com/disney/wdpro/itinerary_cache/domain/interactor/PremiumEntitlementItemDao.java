package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.PremiumEntitlementItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.PremiumEntitlementItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface PremiumEntitlementItemDao {
    List<PremiumEntitlementItemWrapper> getAllPremiumEntitlementItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    PremiumEntitlementItemWrapper getPremiumEntitlementItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertPremiumEntitlementItem(PremiumEntitlementItemEntity premiumEntitlementItemEntity);
}
