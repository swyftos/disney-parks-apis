package com.disney.cruise.disneycruise.model;

import com.go.disney.disneycruise.onboard.content.data.model.ContentTmp;
import com.newrelic.com.google.gson.internal.LinkedHashTreeMap;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Content extends ContentTmp implements Serializable {
    private LinkedHashTreeMap<String, Activity> activities;
    private List<Filter> filters;
    private LinkedHashTreeMap<String, MenuItem> menuItems;
    private LinkedHashTreeMap<String, Menu> menus;
    private LinkedHashTreeMap<String, Product> products;
    private LinkedHashTreeMap<String, Venue> venues;

    public LinkedHashTreeMap<String, Activity> getActivities() {
        return this.activities;
    }

    public LinkedHashTreeMap<String, Venue> getVenues() {
        return this.venues;
    }

    public LinkedHashTreeMap<String, Product> getProducts() {
        return this.products;
    }

    public LinkedHashTreeMap<String, MenuItem> getMenuItems() {
        return this.menuItems;
    }

    public LinkedHashTreeMap<String, Menu> getMenus() {
        return this.menus;
    }

    public List<Filter> getFilters() {
        return this.filters;
    }
}
