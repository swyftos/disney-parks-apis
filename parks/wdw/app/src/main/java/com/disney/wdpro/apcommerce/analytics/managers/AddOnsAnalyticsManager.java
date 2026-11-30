package com.disney.wdpro.apcommerce.analytics.managers;

import android.text.TextUtils;
import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackActions;
import com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor;
import com.google.common.base.s;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class AddOnsAnalyticsManager extends AnalyticsManager {
    private BaseAddonAccessor addonDataAccessor;
    private AbstractMap.SimpleImmutableEntry<String, String> category;

    public AddOnsAnalyticsManager(k kVar, AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry, String str, String str2, BaseAddonAccessor baseAddonAccessor) {
        super(kVar, str, str2);
        s.t(simpleImmutableEntry, "Category cannot be null.");
        s.t(kVar, "AnalyticsHelper cannot be null.");
        s.t(str, "PageStem cannot be null.");
        s.t(str2, "CallingPageName cannot be null.");
        s.t(baseAddonAccessor, "AddOnDataAccessor cannot be null.");
        this.category = simpleImmutableEntry;
        this.addonDataAccessor = baseAddonAccessor;
    }

    @Override // com.disney.wdpro.apcommerce.analytics.managers.AnalyticsManager
    public String getCallingPageName() {
        return super.getCallingPageName();
    }

    @Override // com.disney.wdpro.apcommerce.analytics.managers.AnalyticsManager
    public String getPageStem() {
        return super.getPageStem();
    }

    public void trackAction(String str) {
        this.analyticsHelper.e(str, new Map.Entry[]{this.category});
    }

    public void trackActionContinueButton(int i) {
        i iVar = new i(false);
        iVar.d(this.category);
        BaseAddonAccessor baseAddonAccessor = this.addonDataAccessor;
        String selectedAddonIds = baseAddonAccessor.getSelectedAddonIds(baseAddonAccessor);
        if (!TextUtils.isEmpty(selectedAddonIds)) {
            iVar.c(AnalyticsContextDataConstants.ADD_ONS, selectedAddonIds);
        }
        iVar.b(AnalyticsContextDataConstants.PARTY_SIZE, i);
        iVar.c(AnalyticsContextDataConstants.PRODUCT_STRING_KEY, this.addonDataAccessor.getAddOnAnalyticsProductString());
        this.analyticsHelper.b("Continue", iVar.f());
    }

    public void trackActionOpenTileInfo() {
        i iVar = new i(false);
        iVar.d(this.category);
        iVar.c(AnalyticsContextDataConstants.PRODUCT_STRING_KEY, this.addonDataAccessor.getAddOnAnalyticsProductString());
        this.analyticsHelper.b(TrackActions.ADDONS_AP_TILE_INFO, iVar.f());
    }

    public void trackStateLanding(int i, boolean z) {
        i iVar = new i(false);
        BaseAddonAccessor baseAddonAccessor = this.addonDataAccessor;
        String availableAddonIds = baseAddonAccessor.getAvailableAddonIds(baseAddonAccessor);
        if (!TextUtils.isEmpty(availableAddonIds)) {
            iVar.c(AnalyticsContextDataConstants.ADD_ONS, availableAddonIds);
        }
        iVar.b(AnalyticsContextDataConstants.PARTY_SIZE, i);
        iVar.c(AnalyticsContextDataConstants.PRODUCT_STRING_KEY, this.addonDataAccessor.getAddOnAnalyticsProductString());
        if (z) {
            iVar.d(AnalyticsContextDataConstants.AP_CHAT_OPTION);
        }
        this.analyticsHelper.d(getPageStem(), getCallingPageName(), iVar.f());
    }
}
