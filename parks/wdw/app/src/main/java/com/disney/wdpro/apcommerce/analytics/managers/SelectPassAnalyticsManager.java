package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackActions;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.google.common.base.l;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class SelectPassAnalyticsManager extends AnalyticsManager {
    private static final String BACK = "back";
    private static final String FRONT = "front";
    private static final l PASS_NAME_JOINER = l.k(APCommerceConstants.COMMA);
    private APCommerceConfiguration apCommerceConfiguration;
    private AbstractMap.SimpleImmutableEntry<String, String> category;

    public SelectPassAnalyticsManager(k kVar, String str, String str2, AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry, APCommerceConfiguration aPCommerceConfiguration) {
        super(kVar, str, str2);
        this.category = simpleImmutableEntry;
        this.apCommerceConfiguration = aPCommerceConfiguration;
    }

    public void trackActionBlockoutCalendar() {
        this.analyticsHelper.e(TrackActions.SELECT_PASS_BLOCKOUT_CALENDAR, new Map.Entry[]{this.category});
    }

    public void trackActionCardFlipped(boolean z) {
        this.analyticsHelper.e(z ? TrackActions.SELECT_PASS_PASS_EXPAND : TrackActions.SELECT_PASS_PASS_CLOSE, new Map.Entry[]{this.category});
    }

    public void trackActionChangeAffiliationButton() {
        this.analyticsHelper.e("ChangeAffiliation", new Map.Entry[]{this.category});
    }

    public void trackActionCheckboxSelect(boolean z) {
        this.analyticsHelper.e(z ? TrackActions.SELECT_PASS_SELECT_ALL : TrackActions.SELECT_PASS_UNSELECT_ALL, new Map.Entry[]{AnalyticsContextDataConstants.LINK_CATEGORY_AP_RENEWAL});
    }

    public void trackActionComparePasses() {
        this.analyticsHelper.e(TrackActions.COMPARE_PASSES_ACTION, new Map.Entry[]{this.category});
    }

    public void trackActionPassSelected(AnnualPassItem annualPassItem) {
        i iVar = new i(false);
        iVar.c(this.category.getKey(), this.category.getValue());
        iVar.c(AnalyticsContextDataConstants.CARD_TYPE, annualPassItem.isFlipped() ? BACK : FRONT);
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.b(TrackActions.SELECT_PASS_SELECT_PASS, iVar.f());
    }

    public void trackState(SelectPassDataAccessor selectPassDataAccessor, String str) {
        List<AnnualPassItem> annualPassItems = selectPassDataAccessor.getAnnualPassItems();
        i iVar = new i(false);
        iVar.c(AnalyticsContextDataConstants.ALERT_MESSAGE_KEY, str).b(AnalyticsContextDataConstants.SEARCH_RESULTS_KEY, annualPassItems != null ? annualPassItems.size() : 0).d(AnalyticsContextDataConstants.STORE_CONSUMER);
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }

    public void trackViewCalendarAction(String str, String str2) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextDataConstants.LINK_CATEGORY, APCommerceConstants.AP_LISTING);
        iVar.c(AnalyticsContextDataConstants.LINK_TYPE, "Content:" + str2);
        iVar.c(AnalyticsContextDataConstants.TEMPLATE_TYPE, AnalyticsContextDataConstants.VIEW_CALENDAR_TEMPLATE_TYPE_VALUE);
        iVar.c(AnalyticsContextDataConstants.ASSET_ID, AnalyticsContextDataConstants.NONE_ASSET_ID);
        iVar.c(AnalyticsContextDataConstants.PAGE_DETAIL_NAME, AnalyticsContextDataConstants.PARK_AVAILABILITY_PAGE_DETAIL_NAME);
        this.analyticsHelper.b(TrackActions.MODULE_CLICK_ACTION, iVar.f());
    }
}
