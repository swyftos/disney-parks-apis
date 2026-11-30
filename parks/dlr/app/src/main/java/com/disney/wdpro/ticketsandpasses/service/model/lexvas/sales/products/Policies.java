package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Policies implements Serializable {

    @SerializedName(CouchbaseResourceConstants.DESCRIPTION)
    private List<Description> descriptionsList;
    private String title;

    public class Description implements Serializable {
        private p<String> description = p.a();
        private p<String> type = p.a();
        private p<String> subType = p.a();
        private p<LinkContent> linkContent = p.a();

        public Description() {
        }

        public p<String> getDescription() {
            p<String> pVar = this.description;
            return pVar == null ? p.a() : pVar;
        }

        public p<LinkContent> getLinkContent() {
            p<LinkContent> pVar = this.linkContent;
            return pVar == null ? p.a() : pVar;
        }

        public p<String> getSubtype() {
            p<String> pVar = this.subType;
            return pVar == null ? p.a() : pVar;
        }

        public p<String> getType() {
            p<String> pVar = this.type;
            return pVar == null ? p.a() : pVar;
        }
    }

    public List<Description> getDescriptionsList() {
        return this.descriptionsList;
    }

    public String getTitle() {
        return this.title;
    }
}
