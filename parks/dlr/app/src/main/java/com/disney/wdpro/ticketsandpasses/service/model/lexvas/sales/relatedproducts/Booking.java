package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Booking implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> pashku = p.a();
    private p<String> sourceSystem = p.a();
    private p<String> contextId = p.a();
    private p<String> sku = p.a();

    public String getContextId() {
        p<String> pVar = this.contextId;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getPashku() {
        p<String> pVar = this.pashku;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getSku() {
        p<String> pVar = this.sku;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getSourceSystem() {
        p<String> pVar = this.sourceSystem;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }
}
