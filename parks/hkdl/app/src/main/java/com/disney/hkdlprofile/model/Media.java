package com.disney.hkdlprofile.model;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class Media implements Serializable {
    private static final long serialVersionUID = 1;
    private String type = null;
    private String url;

    public Media(String str) {
        this.url = str;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
