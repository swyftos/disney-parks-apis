package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class LinkToAccount implements Serializable {
    private DynamicAnalytics analytics;
    private LinkToAccountHeader header;
    private String id;
    private String name;
    private List<LinkToAccountRowItem> rows;

    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public LinkToAccountHeader getHeader() {
        return this.header;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public List<LinkToAccountRowItem> getRows() {
        return this.rows;
    }
}
