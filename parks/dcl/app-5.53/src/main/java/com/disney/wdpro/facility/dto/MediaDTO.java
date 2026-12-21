package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MediaDTO {
    private String src;
    private String url;

    public String getUrl() {
        String str = this.url;
        return str != null ? str : this.src;
    }
}
