package com.disney.wdpro.ref_unify_messaging.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class a implements Serializable {
    protected int broadcastId;
    protected String imageURL;
    protected boolean lights;
    protected String message;
    protected boolean sound;
    protected String title;
    protected boolean vibrate;

    protected a() {
    }

    public String a() {
        return this.message;
    }

    public String b() {
        return this.title;
    }
}
