package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum ResortCategory implements j {
    HIDE_TAB_DINING(j.a.HIDE_TAB_DINING, k.hide_tab_dining_facet_id),
    HIDE_TAB_GUEST_SERVICES(j.a.HIDE_TAB_GUEST_SERVICES, k.hide_tab_guest_services_facet_id),
    HIDE_TAB_RECREATION(j.a.HIDE_TAB_RECREATION, k.hide_tab_recreation_facet_id),
    HIDE_TAB_SHOPPING(j.a.HIDE_TAB_SHOPPING, k.hide_tab_shopping_facet_id),
    HIDE_TAB_SPAS(j.a.HIDE_TAB_SPAS, k.hide_tab_spas_facet_id),
    HIDE_TAB_TOURS(j.a.HIDE_TAB_TOURS, k.hide_tab_tours_facet_id),
    HIDE_TAB_ENTERTAINMENT(j.a.HIDE_TAB_ENTERTAINMENT, k.hide_tab_entertainment_facet_id),
    HIDE_TAB_EVENTS(j.a.HIDE_TAB_EVENTS, k.hide_tab_events_facet_id);

    private j.a categoryType;
    private int valueResourceId;

    ResortCategory(j.a aVar, int i) {
        this.categoryType = aVar;
        this.valueResourceId = i;
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
