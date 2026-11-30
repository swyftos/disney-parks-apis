package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableAddonItem;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public interface SalesAddonAccessor extends BaseAddonAccessor {
    AnnualPassItem getBaseAnnualPass();

    List<SelectableAddonItem> getSelectableAddonItemList();
}
