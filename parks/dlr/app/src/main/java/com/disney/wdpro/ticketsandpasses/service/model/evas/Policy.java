package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Policy implements Serializable {
    private static final long serialVersionUID = 1;
    private Map<String, Description> descriptions;
    private String group;
    private String id;
    private String name;
    private String subgroup;
    private p<String> type = p.a();

    public Map<String, Description> getDescriptions() {
        return this.descriptions;
    }

    public String getGroup() {
        return this.group;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getSubgroup() {
        return this.subgroup;
    }

    public p<String> getType() {
        p<String> pVar = this.type;
        return pVar == null ? p.a() : pVar;
    }
}
