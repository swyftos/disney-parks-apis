package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class AlcoholCheckRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private boolean checked;
    private String text;

    public AlcoholCheckRecyclerModel() {
        this.checked = false;
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return OPPAdapterConstants.REVIEW_ALCOHOL_CHECK_VIEW_TYPE;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }

    public AlcoholCheckRecyclerModel(boolean z, String str) {
        this.checked = z;
        this.text = str;
    }
}
