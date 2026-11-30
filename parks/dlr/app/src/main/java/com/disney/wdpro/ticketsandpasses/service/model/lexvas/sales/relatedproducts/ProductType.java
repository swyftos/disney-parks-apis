package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.google.common.base.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ProductType {
    private String id;
    private p<Map<String, Description>> descriptions = p.a();
    private p<Category> category = p.a();
    private p<List<String>> featureIds = p.a();

    public Category getCategory() {
        p<Category> pVar = this.category;
        if (pVar == null) {
            return null;
        }
        return (Category) pVar.h();
    }

    public Map<String, Description> getDescriptions() {
        p<Map<String, Description>> pVar = this.descriptions;
        if (pVar == null) {
            return null;
        }
        return (Map) pVar.h();
    }

    public p<List<String>> getFeatureIds() {
        p<List<String>> pVar = this.featureIds;
        return pVar == null ? p.a() : pVar;
    }

    public String getId() {
        return this.id;
    }
}
