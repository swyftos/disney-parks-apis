package com.disney.wdpro.opp.dine.data.services.order.model;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class VnOrderNonDinePlanProductModifier extends VnOrderBaseProduct {
    private static final long serialVersionUID = 1;
    private VnOrderProductCategoryInfo category_info;
    private List<VnOrderNonDinePlanProductModifier> modifiers;

    public VnOrderProductCategoryInfo getCategoryInfo() {
        return this.category_info;
    }

    public List<VnOrderNonDinePlanProductModifier> getModifiers() {
        return this.modifiers;
    }
}
