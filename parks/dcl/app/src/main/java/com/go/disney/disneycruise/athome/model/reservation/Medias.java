package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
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
