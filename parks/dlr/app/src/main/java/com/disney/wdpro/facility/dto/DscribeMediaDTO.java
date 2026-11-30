package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.MediaPlaceHolder;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class DscribeMediaDTO implements Serializable {
    public String accessibility;
    public String id;
    public MediaPlaceHolder placeholder;
    private String src;
    public String title;
    public String transcodeTemplate;
    public String type;
    private String url;

    public String getUrl() {
        String str = this.url;
        return str != null ? str : this.src;
    }
}
