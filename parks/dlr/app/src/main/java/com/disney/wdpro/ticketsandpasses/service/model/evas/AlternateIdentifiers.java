package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AlternateIdentifiers implements Serializable {
    private static final long serialVersionUID = 1;
    private p<List<Analytics>> analytics = p.a();

    public List<Analytics> getAnalytics() {
        return (List) this.analytics.h();
    }
}
