package com.go.disney.disneycruise.athome.model.reservation;

import android.text.TextUtils;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ResShip implements Serializable {

    @SerializedName("code")
    private String code;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MEDIA)
    private MediaModel media;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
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
