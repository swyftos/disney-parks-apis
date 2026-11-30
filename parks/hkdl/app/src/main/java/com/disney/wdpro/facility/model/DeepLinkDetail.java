package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DeepLinkDetail implements Serializable {
    private static final long serialVersionUID = 1;
    private String href;
    private String title;

    private DeepLinkDetail() {
    }

    public String getHref() {
        return this.href;
    }

    public String getTitle() {
        return this.title;
    }
}
