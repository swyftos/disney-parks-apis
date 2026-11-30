package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.QuantitySelectorItem;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface PartyMixDataAccessor {
    AnnualPassItem getAnnualPass();

    List<QuantitySelectorItem> getPartyMixItems();

    void updatePartyMix(QuantitySelectorItem quantitySelectorItem);
}
