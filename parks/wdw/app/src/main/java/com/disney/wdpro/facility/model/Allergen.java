package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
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
