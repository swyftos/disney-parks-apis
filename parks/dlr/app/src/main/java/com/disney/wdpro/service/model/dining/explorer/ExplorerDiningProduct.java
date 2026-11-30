package com.disney.wdpro.service.model.dining.explorer;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ExplorerDiningProduct implements Serializable {
    private static final long serialVersionUID = 1;
    private String id;
    private String name;
    private p<List<ExplorerDiningOffer>> offers;

    public ExplorerDiningProduct(String str, String str2, p<List<ExplorerDiningOffer>> pVar) {
        p.a();
        this.id = str;
        this.name = str2;
        this.offers = pVar;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public p<List<ExplorerDiningOffer>> getOffers() {
        return this.offers;
    }
}
