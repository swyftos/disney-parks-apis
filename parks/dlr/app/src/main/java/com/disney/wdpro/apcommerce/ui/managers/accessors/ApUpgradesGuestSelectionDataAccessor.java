package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.SelectableGuestGroups;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface ApUpgradesGuestSelectionDataAccessor extends SelectAllDataAccessor, AssociationDataAccessor {
    String changeItemSelectionState(String str);

    String getDefaultUpgradeProductNameToUpgrade();

    String getPassNames();

    SelectableGuestGroups getSelectableGuestGroups();
}
