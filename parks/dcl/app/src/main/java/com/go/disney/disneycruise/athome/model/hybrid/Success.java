package com.go.disney.disneycruise.athome.model.hybrid;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Success implements Serializable {

    @SerializedName("message")
    private String message;

    @SerializedName("type")
    private String type;

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
