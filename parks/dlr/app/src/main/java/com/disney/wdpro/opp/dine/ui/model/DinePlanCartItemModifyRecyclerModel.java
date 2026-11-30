package com.disney.wdpro.opp.dine.ui.model;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanCartItemModifyRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final DinePlanCartItemModifyCopyModel copyModel;
    private final String uniqueId;

    DinePlanCartItemModifyRecyclerModel(String str, DinePlanCartItemModifyCopyModel dinePlanCartItemModifyCopyModel) {
        this.uniqueId = str;
        this.copyModel = dinePlanCartItemModifyCopyModel;
    }

    public DinePlanCartItemModifyCopyModel getCopyModel() {
        return this.copyModel;
    }

    public String getId() {
        return this.uniqueId;
    }

    public int getViewType() {
        return isEnabled() ? 2030 : 2031;
    }
}
