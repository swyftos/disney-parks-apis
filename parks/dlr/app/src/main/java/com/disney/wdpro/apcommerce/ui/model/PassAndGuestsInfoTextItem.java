package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.AgeGroup;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class PassAndGuestsInfoTextItem implements g {
    private Map<AgeGroup, String> guestsAssignedInfo;
    private String passName;

    public Map<AgeGroup, String> getGuestsAssignedInfo() {
        return this.guestsAssignedInfo;
    }

    public String getPassName() {
        return this.passName;
    }

    public int getViewType() {
        return RecyclerViewConstants.PASS_AND_GUESTS_INFO_ITEM;
    }

    public void setGuestsAssignedInfo(Map<AgeGroup, String> map) {
        this.guestsAssignedInfo = map;
    }

    public void setPassName(String str) {
        this.passName = str;
    }
}
