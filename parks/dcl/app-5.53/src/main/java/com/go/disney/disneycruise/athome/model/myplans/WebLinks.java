package com.go.disney.disneycruise.athome.model.myplans;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class WebLinks implements Serializable {

    @SerializedName(ProductAction.ACTION_DETAIL)
    @Expose
    private Details detail;

    @SerializedName("details")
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
