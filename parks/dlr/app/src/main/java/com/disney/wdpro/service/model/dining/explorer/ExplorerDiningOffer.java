package com.disney.wdpro.service.model.dining.explorer;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ExplorerDiningOffer implements Serializable {
    private static final long serialVersionUID = 1;
    private p<ExplorerDiningAvailabilityFacets> facets = p.a();
    private final String time;
    private final String url;

    public ExplorerDiningOffer(String str, String str2) {
        this.time = str;
        this.url = str2;
    }

    public ExplorerDiningAvailabilityFacets getFacets() {
        return (ExplorerDiningAvailabilityFacets) this.facets.h();
    }

    public String getTime() {
        return this.time;
    }

    public String getUrl() {
        return this.url;
    }
}
