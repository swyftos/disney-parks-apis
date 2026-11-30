package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MobileThumbnailUrl implements Serializable {
    private static final long serialVersionUID = 4441240332807984610L;
    private String transcodeTemplate;
    private String type;
    private String url;

    public MobileThumbnailUrl() {
    }

    public MobileThumbnailUrl(String str, String str2, String str3) {
        this.url = str;
        this.type = str2;
        this.transcodeTemplate = str3;
    }

    public String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
