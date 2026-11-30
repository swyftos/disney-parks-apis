package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum DiningExperienceCategory implements j {
    RESERVATIONS_ACCEPTED(j.a.RESERVATIONS_ACCEPTED, t.reservations_accepted),
    MOBILE_ORDER(j.a.MOBILE_ORDER, t.mobile_order),
    WALK_UP(j.a.WALK_UP, t.walk_up),
    DINE_REMOVE_MODIFY(j.a.DINE_REMOVE_MODIFY, t.dine_remove_modify),
    DINE_REMOVE_CANCEL(j.a.DINE_REMOVE_CANCEL, t.dine_remove_cancel),
    DINE_REMOVE_UPDATE_PARTY(j.a.DINE_REMOVE_UPDATE_PARTY, t.dine_remove_update_party);

    private j.a categoryType;
    private int valueResourceId;

    DiningExperienceCategory(j.a aVar, int i) {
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
