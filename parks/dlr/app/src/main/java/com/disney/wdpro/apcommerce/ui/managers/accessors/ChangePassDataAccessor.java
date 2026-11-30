package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface ChangePassDataAccessor extends SelectPassDataAccessor {
    Map<String, SelectedPassItem> getAnnualPassItemsToChange();

    String getChangePassTextAlert();

    boolean isCheckboxEnabled();

    void selectProductForAllSelectedPasses(String str);
}
