package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Embark implements Serializable {

    @SerializedName("on")
    @Expose
    private String on;

    public String getOn() {
        return this.on;
    }

    public void setOn(String on) {
        this.on = on;
    }
}
