package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.google.common.base.o;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UINonStandardFastPassItem extends UIFastPassItem {
    protected boolean allDay;
    protected boolean multipleExperiences;
    protected boolean multipleLocations;
    protected boolean multipleParks;

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        UINonStandardFastPassItem uINonStandardFastPassItem = (UINonStandardFastPassItem) obj;
        return o.a(Boolean.valueOf(this.allDay), Boolean.valueOf(uINonStandardFastPassItem.allDay)) && o.a(Boolean.valueOf(this.multipleExperiences), Boolean.valueOf(uINonStandardFastPassItem.multipleExperiences)) && o.a(Boolean.valueOf(this.multipleParks), Boolean.valueOf(uINonStandardFastPassItem.multipleParks)) && o.a(Boolean.valueOf(this.multipleLocations), Boolean.valueOf(uINonStandardFastPassItem.multipleLocations));
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getCommitmentLevel() {
        return isParkReservation() ? 4 : 6;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 7;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.NON_STANDARD_FAST_PASS_VIEW_TYPE;
    }

    public boolean hasMultipleExperiences() {
        return this.multipleExperiences;
    }

    public boolean hasMultipleLocations() {
        return this.multipleLocations;
    }

    public boolean hasMultipleParks() {
        return this.multipleParks;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{Boolean.valueOf(this.allDay), Boolean.valueOf(this.multipleExperiences), Boolean.valueOf(this.multipleParks), Boolean.valueOf(this.multipleLocations)});
    }

    public boolean isAllDay() {
        return this.allDay;
    }

    public boolean isDAS() {
        return this.subType.equals(FastPassSubtype.DAS);
    }

    public void setAllDay(boolean z) {
        this.allDay = z;
    }

    public void setHasMultipleExperiences(boolean z) {
        this.multipleExperiences = z;
    }

    public void setHasMultipleLocations(boolean z) {
        this.multipleLocations = z;
    }

    public void setHasMultipleParks(boolean z) {
        this.multipleParks = z;
    }
}
