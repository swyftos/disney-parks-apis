package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class Beverage implements Serializable {
    private boolean defaultSelection;
    private Descriptions descriptions;
    private String id;
    private com.google.common.base.m<Media> media;
    private boolean mickeyCheck;
    private Names names;

    public boolean getDefaultSelection() {
        return this.defaultSelection;
    }

    public Descriptions getDescriptions() {
        return this.descriptions;
    }

    public String getId() {
        return this.id;
    }

    public com.google.common.base.m<Media> getMedia() {
        return this.media;
    }

    public boolean getMickeyCheck() {
        return this.mickeyCheck;
    }

    public Names getNames() {
        return this.names;
    }
}
