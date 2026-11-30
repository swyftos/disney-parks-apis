package com.disney.wdpro.apcommerce.ui.managers.accessors;

import java.util.Set;

/* JADX INFO: loaded from: classes33.dex */
public interface BaseAddonAccessor {
    void clearSelectedAddons();

    String getAddOnAnalyticsProductString();

    String getAvailableAddonIds(BaseAddonAccessor baseAddonAccessor);

    String getSelectedAddonIds(BaseAddonAccessor baseAddonAccessor);

    int getSelectedProductItems();

    boolean hasAddonOption();

    void updateProductInstanceIdWithAddons(String str, Set<String> set);
}
