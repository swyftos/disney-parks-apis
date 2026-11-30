package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.AddonData;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface RenewalsAndUpgradesAddonAccessor extends BaseAddonAccessor {
    Map<AddonData, List<SelectableGuestItem>> getAddonDataToGuestItemListMap();
}
