package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Beverage implements Serializable {
    private boolean defaultSelection;
    private Descriptions descriptions;
    private String id;
    private Optional<Media> media;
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

    public Optional<Media> getMedia() {
        return this.media;
    }

    public boolean getMickeyCheck() {
        return this.mickeyCheck;
    }

    public Names getNames() {
        return this.names;
    }
}
