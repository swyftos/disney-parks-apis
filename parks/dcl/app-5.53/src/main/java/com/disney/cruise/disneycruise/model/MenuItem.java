package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.feature.menu.model.Pricing;
import com.newrelic.com.google.gson.internal.LinkedHashTreeMap;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MenuItem implements Serializable {
    private String description;
    private String id;
    private LinkedHashTreeMap<String, MenuItemImage> images;
    private String name;
    private Pricing pricing = null;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LinkedHashTreeMap<String, MenuItemImage> getImages() {
        return this.images;
    }

    public Pricing getPricing() {
        return this.pricing;
    }

    public void setPricing(Pricing pricing) {
        this.pricing = pricing;
    }
}
