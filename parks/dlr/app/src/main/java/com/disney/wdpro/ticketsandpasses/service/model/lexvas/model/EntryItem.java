package com.disney.wdpro.ticketsandpasses.service.model.lexvas.model;

import com.google.common.base.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntryItem {
    private final Category category;
    private final p<List<DiscountGroup>> discountGroups;
    private final p<Map<String, Policy>> policies;

    public EntryItem(p<Map<String, Policy>> pVar, Category category, p<List<DiscountGroup>> pVar2) {
        this.policies = pVar;
        this.category = category;
        this.discountGroups = pVar2;
    }

    public Category getCategory() {
        return this.category;
    }

    public p<List<DiscountGroup>> getDiscountGroups() {
        return this.discountGroups;
    }

    public p<Map<String, Policy>> getPolicies() {
        return this.policies;
    }
}
