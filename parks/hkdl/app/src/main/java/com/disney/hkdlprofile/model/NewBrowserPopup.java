package com.disney.hkdlprofile.model;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class NewBrowserPopup implements Serializable {
    private String url;

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "newBrowserPopup{url='" + this.url + "'}";
    }
}
