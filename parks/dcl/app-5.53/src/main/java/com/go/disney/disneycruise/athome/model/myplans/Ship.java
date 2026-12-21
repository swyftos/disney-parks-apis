package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Ship implements Serializable {

    @SerializedName("code")
    @Expose
    private String code;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MEDIA)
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
