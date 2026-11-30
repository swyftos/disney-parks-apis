package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface DemographicDataAccessor {
    AffiliationType getAffiliationType();

    DemographicData getMasterData();

    x getTime();

    WebStoreId getWebStoreId();
}
