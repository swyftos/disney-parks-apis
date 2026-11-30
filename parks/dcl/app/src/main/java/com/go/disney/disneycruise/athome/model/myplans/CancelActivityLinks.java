package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
class CancelActivityLinks implements Serializable {

    @SerializedName("type")
    private Details type;

    CancelActivityLinks() {
    }

    public Details getType() {
        return this.type;
    }

    public void setType(Details type) {
        this.type = type;
    }
}
