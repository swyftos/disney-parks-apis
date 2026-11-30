package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MenuItem implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean defaultSelection;
    private String id;
    private boolean mickeyCheck;
    private Names names;
    private Optional<Descriptions> descriptions = Optional.absent();
    private Optional<Prices> prices = Optional.absent();

    public String getId() {
        return this.id;
    }

    public Names getNames() {
        return this.names;
    }

    public boolean getMickeyCheck() {
        return this.mickeyCheck;
    }

    public Optional<Descriptions> getDescriptions() {
        return this.descriptions;
    }

    public Optional<Prices> getPrices() {
        return this.prices;
    }

    public boolean getDefaultSelection() {
        return this.defaultSelection;
    }
}
