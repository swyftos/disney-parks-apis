package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Feature implements Serializable {
    private static final long serialVersionUID = 1;
    private String description;
    private String id;
    private String type;
    private p<String> subType = p.a();
    private p<String> venue = p.a();
    private p<String> value = p.a();
    private p<Map<String, Description>> descriptions = p.a();

    public String getDescription() {
        return this.description;
    }

    public p<Map<String, Description>> getDescriptions() {
        p<Map<String, Description>> pVar = this.descriptions;
        return pVar == null ? p.a() : pVar;
    }

    public String getId() {
        return this.id;
    }

    public String getSubType() {
        return (String) this.subType.g("");
    }

    public String getType() {
        return this.type;
    }

    public p<String> getValue() {
        p<String> pVar = this.value;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getVenue() {
        p<String> pVar = this.venue;
        return pVar == null ? p.a() : pVar;
    }
}
