package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Media implements Serializable {

    @SerializedName("transcodeTemplate")
    private String transcodeTemplate;

    @SerializedName("url")
    private String url;

    public String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    public void setTranscodeTemplate(String transcodeTemplate) {
        this.transcodeTemplate = transcodeTemplate;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
