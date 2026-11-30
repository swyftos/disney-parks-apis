package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Links implements Serializable {

    @SerializedName("cancel")
    @Expose
    private Details cancel;

    public Details getCancel() {
        return this.cancel;
    }

    public void setCancel(Details cancel) {
        this.cancel = cancel;
    }
}
