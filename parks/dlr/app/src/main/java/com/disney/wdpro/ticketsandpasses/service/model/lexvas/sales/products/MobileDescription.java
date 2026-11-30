package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class MobileDescription implements Serializable {
    private p<String> title = p.a();
    private p<String> description = p.a();
    private p<String> type = p.a();
    private p<LinkContent> linkContent = p.a();

    public String getDescription() {
        p<String> pVar = this.description;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public p<LinkContent> getLinkContent() {
        p<LinkContent> pVar = this.linkContent;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getTitle() {
        p<String> pVar = this.title;
        return pVar == null ? p.a() : pVar;
    }

    public String getType() {
        p<String> pVar = this.type;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }
}
