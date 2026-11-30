package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Beverage implements Serializable {
    private boolean defaultSelection;
    private Descriptions descriptions;
    private String id;
    private Optional<Media> media;
    private boolean mickeyCheck;
    private Names names;

    public String getId() {
        return this.id;
    }

    public Names getNames() {
        return this.names;
    }

    public boolean getMickeyCheck() {
        return this.mickeyCheck;
    }

    public Descriptions getDescriptions() {
        return this.descriptions;
    }

    public boolean getDefaultSelection() {
        return this.defaultSelection;
    }

    public Optional<Media> getMedia() {
        return this.media;
    }
}
