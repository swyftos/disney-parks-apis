package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class AvatarMedia implements Serializable {

    @SerializedName("characterSmall")
    private Media characterSmall;

    public Media getCharacterSmall() {
        Media media = this.characterSmall;
        return media != null ? media : new Media();
    }

    public void setCharacterSmall(Media characterSmall) {
        this.characterSmall = characterSmall;
    }
}
