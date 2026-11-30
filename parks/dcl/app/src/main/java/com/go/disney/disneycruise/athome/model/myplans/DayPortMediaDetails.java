package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class DayPortMediaDetails implements Serializable {

    @SerializedName("alt")
    @Expose
    private String alt;

    @SerializedName("title")
    @Expose
    private String title;

    @SerializedName("transcodeTemplate")
    @Expose
    private String transcodeTemplate;

    @SerializedName("type")
    @Expose
    private String type;

    @SerializedName("url")
    @Expose
    private String url;

    public String getAlt() {
        return this.alt;
    }

    public void setAlt(String alt) {
        this.alt = alt;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    public void setTranscodeTemplate(String transcodeTemplate) {
        this.transcodeTemplate = transcodeTemplate;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
