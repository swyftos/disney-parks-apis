package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MenuItem implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean defaultSelection;
    private String id;
    private boolean mickeyCheck;
    private Names names;
    private Optional<Descriptions> descriptions = Optional.absent();
    private Optional<Media> media = Optional.absent();
    private Optional<Prices> prices = Optional.absent();
    private List<String> allergens = new ArrayList();
    private List<Beverage> beverages = new ArrayList();
    private List<String> alternateAllergens = new ArrayList();

    public List<String> getAllergens() {
        return this.allergens;
    }

    public List<String> getAlternateAllergens() {
        return this.alternateAllergens;
    }

    public List<Beverage> getBeverages() {
        return this.beverages;
    }

    public boolean getDefaultSelection() {
        return this.defaultSelection;
    }

    public Optional<Descriptions> getDescriptions() {
        return this.descriptions;
    }

    public String getId() {
        return this.id;
    }

    public Optional<Media> getMedia() {
        return this.media;
    }

    public boolean getMickeyCheck() {
        return this.mickeyCheck;
    }

    public Names getNames() {
        return this.names;
    }

    public Optional<Prices> getPrices() {
        return this.prices;
    }
}
