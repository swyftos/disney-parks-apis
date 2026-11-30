package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    public String getUrl() {
        return this.url;
    }

    public String getType() {
        return this.type;
    }

    public String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }
}
