package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.disney.wdpro.ticketsandpasses.service.model.UsageType;
import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Description implements Serializable {
    private static final long serialVersionUID = 1;
    private int id;
    private String key;
    private p<String> type = p.a();
    private p<String> text = p.a();
    private p<UsageType> usageType = p.a();

    public int getId() {
        return this.id;
    }

    public String getKey() {
        return this.key;
    }

    public String getText() {
        p<String> pVar = this.text;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getType() {
        p<String> pVar = this.type;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public p<UsageType> getUsageType() {
        p<UsageType> pVar = this.usageType;
        return pVar == null ? p.a() : pVar;
    }
}
