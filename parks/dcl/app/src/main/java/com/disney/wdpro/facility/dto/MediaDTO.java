package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: classes3.dex */
public class MediaDTO {
    private String src;
    private String url;

    public String getUrl() {
        String str = this.url;
        return str != null ? str : this.src;
    }
}
