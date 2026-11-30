package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.google.common.base.o;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIDiningItem extends UIItineraryItem implements g, Serializable {
    private String mealPeriod;

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        if (obj instanceof UIDiningItem) {
            return super.equals(obj) && o.a(this.mealPeriod, ((UIDiningItem) obj).getMealPeriod());
        }
        return false;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getCommitmentLevel() {
        return 2;
    }

    public String getMealPeriod() {
        return this.mealPeriod;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 5;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.DINING_VIEW_TYPE;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{this.mealPeriod});
    }

    public void setMealPeriod(String str) {
        this.mealPeriod = str;
    }
}
