package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackActions;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.PassholderAndProductItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.google.common.base.l;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class LandingAnalyticsManager extends AnalyticsManager {
    private static final l PASS_NAME_JOINER = l.k(",");

    public LandingAnalyticsManager(k kVar, String str, String str2) {
        super(kVar, str, str2);
    }

    private Map<String, List<PassholderAndProductItem>> groupPassesById(List<? extends PassholderAndProductItem> list) {
        HashMap mapT = q1.t();
        for (PassholderAndProductItem passholderAndProductItem : list) {
            if (mapT.containsKey(passholderAndProductItem.getSku())) {
                ((List) mapT.get(passholderAndProductItem.getSku())).add(passholderAndProductItem);
            } else {
                ArrayList arrayListI = n1.i();
                arrayListI.add(passholderAndProductItem);
                mapT.put(passholderAndProductItem.getSku(), arrayListI);
            }
        }
        return mapT;
    }

    public void trackAddGuestAction() {
        this.analyticsHelper.e("AddAGuest", new Map.Entry[]{AnalyticsContextDataConstants.LINK_CATEGORY_AP_RENEWAL});
    }

    public void trackChangePassAction(AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry) {
        this.analyticsHelper.e(TrackActions.LANDING_CHANGE_PASS_ACTION, new Map.Entry[]{simpleImmutableEntry});
    }

    public void trackContinueButton(int i, AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry) {
        i iVar = new i(false);
        iVar.c(simpleImmutableEntry.getKey(), simpleImmutableEntry.getValue()).b("party.size", i);
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.b("Continue", iVar.f());
    }

    public void trackLinkTicketAction(AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry) {
        this.analyticsHelper.e(TrackActions.LANDING_LINK_TICKET, new Map.Entry[]{simpleImmutableEntry});
    }

    public void trackOnDismissAction(AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry) {
        this.analyticsHelper.e("Dismiss", new Map.Entry[]{simpleImmutableEntry});
    }

    public void trackSelectAllAction(boolean z) {
        this.analyticsHelper.e(z ? "SelectAll" : TrackActions.LANDING_UNSELECT_ALL_ACTION, new Map.Entry[]{AnalyticsContextDataConstants.LINK_CATEGORY_AP_RENEWAL});
    }

    public void trackState(List<SelectableGuestItem> list, List<SelectableGuestItem> list2, String str) {
        i iVar = new i(false);
        iVar.b(AnalyticsContextDataConstants.LANDING_PASSES_NOW_KEY, list.size()).b(AnalyticsContextDataConstants.LANDING_PASSES_LATER_KEY, list2.size()).c(AnalyticsContextDataConstants.PASS_NAME_KEY, str);
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.d(getPageStem(), getCallingPageName(), iVar.f());
    }

    public void trackStateSelectPass(List<AnnualPassItem> list, String str, boolean z) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextDataConstants.PASS_NAME_KEY, e0.p(list).y(new com.google.common.base.k<AnnualPassItem, String>() { // from class: com.disney.wdpro.apcommerce.analytics.managers.LandingAnalyticsManager.1
            public String apply(AnnualPassItem annualPassItem) {
                if (y.b(annualPassItem.getName())) {
                    return null;
                }
                return annualPassItem.getName();
            }
        }).k(u.j()).s(PASS_NAME_JOINER)).c(AnalyticsContextDataConstants.AFFILIATION_TYPE, str).b(AnalyticsContextDataConstants.SEARCH_RESULTS_KEY, list.size());
        if (z) {
            iVar.d(AnalyticsContextDataConstants.AP_CHAT_OPTION);
        }
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
