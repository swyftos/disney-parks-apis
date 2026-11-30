package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class LinkContent implements Serializable {
    private p<String> title = p.a();
    private p<List<Description>> descriptions = p.a();
    private p<String> description = p.a();
    private p<String> type = p.a();

    public static class Description implements Serializable {
        private p<String> type = p.a();
        private p<List<MobileDescription>> description = p.a();

        public List<MobileDescription> getDescription() {
            p<List<MobileDescription>> pVar = this.description;
            if (pVar == null) {
                return null;
            }
            return (List) pVar.h();
        }

        public String getType() {
            p<String> pVar = this.type;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public p<String> getDescription() {
        p<String> pVar = this.description;
        return pVar == null ? p.a() : pVar;
    }

    public List<Description> getDescriptions() {
        p<List<Description>> pVar = this.descriptions;
        if (pVar == null) {
            return null;
        }
        return (List) pVar.h();
    }

    public String getTitle() {
        p<String> pVar = this.title;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public p<String> getType() {
        p<String> pVar = this.type;
        return pVar == null ? p.a() : pVar;
    }
}
