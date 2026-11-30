package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Link implements Serializable {

    @SerializedName("atolCertificate")
    private ResMap atolCertificate;

    @SerializedName(AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX)
    private ResMap map;

    public void setMap(ResMap map) {
        this.map = map;
    }

    public ResMap getMap() {
        return this.map;
    }

    public ResMap getAtolCertificate() {
        ResMap resMap = this.atolCertificate;
        return resMap != null ? resMap : new ResMap();
    }

    public void setAtolCertificate(ResMap atolCertificate) {
        this.atolCertificate = atolCertificate;
    }
}
