package com.disney.wdpro.opp.dine.menu_list.model;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuItem implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean defaultSelection;
    private String id;
    private boolean mickeyCheck;
    private Names names;
    private p<Descriptions> descriptions = p.a();
    private p<Prices> prices = p.a();

    public boolean getDefaultSelection() {
        return this.defaultSelection;
    }

    public p<Descriptions> getDescriptions() {
        return this.descriptions;
    }

    public String getId() {
        return this.id;
    }

    public boolean getMickeyCheck() {
        return this.mickeyCheck;
    }

    public Names getNames() {
        return this.names;
    }

    public p<Prices> getPrices() {
        return this.prices;
    }
}
