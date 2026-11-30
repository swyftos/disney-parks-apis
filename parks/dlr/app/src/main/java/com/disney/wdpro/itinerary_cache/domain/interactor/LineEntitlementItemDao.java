package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.LineEntitlementItemEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.LineEntitlementItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface LineEntitlementItemDao {
    List<LineEntitlementItemWrapper> getAllLineEntitlementItems(SecurityStringWrapper securityStringWrapper, EntityStatus entityStatus);

    LineEntitlementItemWrapper getLineEntitlementItem(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, EntityStatus entityStatus);

    void insertLineEntitlementItem(LineEntitlementItemEntity lineEntitlementItemEntity);
}
