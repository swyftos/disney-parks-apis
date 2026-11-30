package com.disney.wdpro.service.model.dining.explorer;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ExplorerDiningAvailableTime implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> id = p.a();
    private p<String> unavailableReason = p.a();
    private p<ExplorerDiningAvailabilityFacets> facets = p.a();
    private p<List<ExplorerDiningOffer>> offers = p.a();
    private p<List<ExplorerDiningProduct>> products = p.a();

    public p<ExplorerDiningAvailabilityFacets> getFacets() {
        return this.facets;
    }

    public p<String> getId() {
        return this.id;
    }

    public p<List<ExplorerDiningOffer>> getOffers() {
        return this.offers;
    }

    public List<ExplorerDiningProduct> getProducts() {
        return (List) this.products.h();
    }

    public p<String> getUnavailableReason() {
        return this.unavailableReason;
    }
}
