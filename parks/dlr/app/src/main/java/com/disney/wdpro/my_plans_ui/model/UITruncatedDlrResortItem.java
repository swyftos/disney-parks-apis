package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.google.common.base.o;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UITruncatedDlrResortItem extends UIDlrResortItem {
    private Date date;

    @Override // com.disney.wdpro.my_plans_ui.model.UIDlrResortItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        return super.equals(obj) && o.a(this.date, ((UITruncatedDlrResortItem) obj).date);
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public Date getStartDate() {
        return this.date;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIDlrResortItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.TRUNCATED_RESORT_DLR_VIEW_TYPE;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIDlrResortItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{this.date});
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
