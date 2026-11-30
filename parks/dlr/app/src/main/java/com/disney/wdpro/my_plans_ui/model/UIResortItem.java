package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.google.common.base.o;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIResortItem extends UIItineraryItem implements g {
    private boolean hasUnlockAccessFlow;
    private boolean loggedUserPresent;
    private String olciStatusDescription;
    private String resortArea;
    private boolean waterparkAccessElegible;

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        UIResortItem uIResortItem = (UIResortItem) obj;
        return o.a(Boolean.valueOf(this.loggedUserPresent), Boolean.valueOf(uIResortItem.loggedUserPresent)) && o.a(this.resortArea, uIResortItem.resortArea) && o.a(this.olciStatusDescription, uIResortItem.olciStatusDescription) && o.a(Boolean.valueOf(this.hasUnlockAccessFlow), Boolean.valueOf(uIResortItem.hasUnlockAccessFlow)) && o.a(Boolean.valueOf(this.waterparkAccessElegible), Boolean.valueOf(uIResortItem.waterparkAccessElegible));
    }

    public String getOlciStatusDescription() {
        return this.olciStatusDescription;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 2;
    }

    public String getResortArea() {
        return this.resortArea;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.RESORT_VIEW_TYPE;
    }

    public boolean getWaterparkAccessElegible() {
        return this.waterparkAccessElegible;
    }

    public boolean hasUnlockAccessFlow() {
        return this.hasUnlockAccessFlow;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{Boolean.valueOf(this.loggedUserPresent), this.resortArea, this.olciStatusDescription});
    }

    public boolean isLoggedUserPresent() {
        return this.loggedUserPresent;
    }

    public void setHasUnlockAccessFlow(boolean z) {
        this.hasUnlockAccessFlow = z;
    }

    public void setLoggedUserPresent(boolean z) {
        this.loggedUserPresent = z;
    }

    public void setOlciStatusDescription(String str) {
        this.olciStatusDescription = str;
    }

    public void setResortArea(String str) {
        this.resortArea = str;
    }

    public void setWaterparkAccessElegible(boolean z) {
        this.waterparkAccessElegible = z;
    }
}
