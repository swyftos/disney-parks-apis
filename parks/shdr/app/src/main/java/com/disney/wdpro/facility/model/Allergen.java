package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Allergen implements Serializable {
    private boolean alternate;
    private String id;
    private String name;

    public boolean getAlternate() {
        return this.alternate;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }
}
