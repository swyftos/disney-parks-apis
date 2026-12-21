package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.athome.model.reservation.AvatarMedia;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Avatar implements Serializable {

    @SerializedName("characterLarge")
    private Media characterLarge;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MEDIA)
    private AvatarMedia media;

    @SerializedName("type")
    private String type;

    public Media getCharacterLarge() {
        return this.characterLarge;
    }

    public void setCharacterLarge(Media value) {
        this.characterLarge = value;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public AvatarMedia getMedia() {
        AvatarMedia avatarMedia = this.media;
        return avatarMedia != null ? avatarMedia : new AvatarMedia();
    }

    public void setMedia(AvatarMedia media) {
        this.media = media;
    }
}
