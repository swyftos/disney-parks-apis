package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.google.common.base.o;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIDlrResortItem extends UIItineraryItem {
    private String resortArea;

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        return super.equals(obj) && o.a(this.resortArea, ((UIDlrResortItem) obj).resortArea);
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
        return RecyclerViewConstants.RESORT_DLR_VIEW_TYPE;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{this.resortArea});
    }

    public void setResortArea(String str) {
        this.resortArea = str;
    }
}
