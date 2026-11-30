package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.athome.model.reservation.AvatarMedia;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Avatar implements Serializable {

    @SerializedName("characterLarge")
    private Media characterLarge;

    @SerializedName("media")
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
