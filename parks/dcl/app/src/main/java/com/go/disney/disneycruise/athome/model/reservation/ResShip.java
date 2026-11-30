package com.go.disney.disneycruise.athome.model.reservation;

import android.text.TextUtils;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ResShip implements Serializable {

    @SerializedName("code")
    private String code;

    @SerializedName("media")
    private MediaModel media;

    @SerializedName("name")
    private String name;

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return this.code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        if (TextUtils.isEmpty(this.name)) {
            return "";
        }
        return this.name;
    }

    public MediaModel getMedia() {
        return this.media;
    }

    public void setMedia(MediaModel media) {
        this.media = media;
    }
}
