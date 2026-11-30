package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UITodayPlansItem implements g {
    private boolean isPartyOnBoarded;

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int getViewType() {
        return RecyclerViewConstants.TODAY_PLANS;
    }

    public boolean isPartyOnBoarded() {
        return this.isPartyOnBoarded;
    }

    public void setPartyOnBoarded(boolean z) {
        this.isPartyOnBoarded = z;
    }
}
