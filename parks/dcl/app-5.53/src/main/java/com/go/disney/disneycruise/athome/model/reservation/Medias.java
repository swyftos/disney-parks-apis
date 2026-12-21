package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Medias implements Serializable {

    @SerializedName("standardFinderThumb")
    private Media standardFinderThumb;

    @SerializedName("stateroomDetailHeroMedia")
    private Media stateroomDetailHeroMedia;

    public Media getStandardFinderThumb() {
        Media media = this.standardFinderThumb;
        return media != null ? media : new Media();
    }

    public void setStandardFinderThumb(Media standardFinderThumb) {
        this.standardFinderThumb = standardFinderThumb;
    }

    public Media getStateroomDetailHeroMedia() {
        Media media = this.stateroomDetailHeroMedia;
        return media != null ? media : new Media();
    }

    public void setStateroomDetailHeroMedia(Media stateroomDetailHeroMedia) {
        this.stateroomDetailHeroMedia = stateroomDetailHeroMedia;
    }
}
