package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Descriptions implements Serializable {
    private p<Description> listShortDescription = p.a();
    private p<Description> backOfBrickBody = p.a();
    private p<Description> listBody = p.a();

    @SerializedName("pro_mobile.listShortDescription")
    private p<Description> proMobileListShortDescription = p.a();

    public static class Description {
        private String key;
        private String text;

        public String getKey() {
            return this.key;
        }

        public String getText() {
            return this.text;
        }
    }

    public p<Description> getBackOfBrickBody() {
        p<Description> pVar = this.backOfBrickBody;
        return pVar == null ? p.a() : pVar;
    }

    public p<Description> getListBody() {
        p<Description> pVar = this.listBody;
        return pVar == null ? p.a() : pVar;
    }

    public p<Description> getListShortDescription() {
        p<Description> pVar = this.listShortDescription;
        return pVar == null ? p.a() : pVar;
    }

    public p<Description> getProMobileListShortDescription() {
        p<Description> pVar = this.proMobileListShortDescription;
        return pVar == null ? p.a() : pVar;
    }
}
