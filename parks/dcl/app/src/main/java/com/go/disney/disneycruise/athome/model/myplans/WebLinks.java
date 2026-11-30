package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes5.dex */
public class WebLinks implements Serializable {

    @SerializedName("detail")
    @Expose
    private Details detail;

    @SerializedName(ErrorBundle.DETAIL_ENTRY)
    @Expose
    private Details details;

    public Details getDetails() {
        return this.details;
    }

    public void setDetails(Details details) {
        this.details = details;
    }

    public Details getDetail() {
        return this.detail;
    }

    public void setDetail(Details detail) {
        this.detail = detail;
    }
}
