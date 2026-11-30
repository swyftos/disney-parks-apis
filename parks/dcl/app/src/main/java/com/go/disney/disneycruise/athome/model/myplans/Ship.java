package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Ship implements Serializable {

    @SerializedName("code")
    @Expose
    private String code;

    @SerializedName("media")
    @Expose
    private MyPlanMedia media;

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public MyPlanMedia getMedia() {
        return this.media;
    }

    public void setMedia(MyPlanMedia media) {
        this.media = media;
    }
}
