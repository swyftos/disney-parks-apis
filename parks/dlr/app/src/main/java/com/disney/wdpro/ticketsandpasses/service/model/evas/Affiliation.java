package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Affiliation implements Serializable {
    private static final long serialVersionUID = 1;
    private String description;
    private p<String> id;
    private String name;
    private int priorityOrder;

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        p<String> pVar = this.id;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getName() {
        return this.name;
    }

    public int getPriorityOrder() {
        return this.priorityOrder;
    }
}
