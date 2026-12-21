package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.model.myplans.Avatar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ResProfile implements Serializable {

    @SerializedName("avatar")
    private Avatar avatar;

    @SerializedName(AnalyticsConstants.EVENT_ID)
    private String id;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private Name name;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public Name getName() {
        Name name = this.name;
        return name == null ? new Name("", "") : name;
    }

    public Avatar getAvatar() {
        Avatar avatar = this.avatar;
        return avatar != null ? avatar : new Avatar();
    }

    public void setAvatar(Avatar avatar) {
        this.avatar = avatar;
    }
}
