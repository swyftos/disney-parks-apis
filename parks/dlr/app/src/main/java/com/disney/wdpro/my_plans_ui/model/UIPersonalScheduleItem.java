package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.google.common.base.o;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIPersonalScheduleItem extends UIItineraryItem implements g {
    private String description;

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        return super.equals(obj) && o.a(this.description, ((UIPersonalScheduleItem) obj).description);
    }

    public String getDescription() {
        return this.description;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 9;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.PERSONAL_SCHEDULE_VIEW_TYPE;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{this.description});
    }

    public void setDescription(String str) {
        this.description = str;
    }
}
