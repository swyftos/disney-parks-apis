package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DayPortMedia implements Serializable {

    @SerializedName("cruiseDetailsDesktopItinerary")
    @Expose
    private DayPortMediaDetails cruiseDetailsDesktopItinerary;

    @SerializedName("cruiseDetailsMobileItinerary")
    @Expose
    private DayPortMediaDetails cruiseDetailsMobileItinerary;

    @SerializedName("finderDetailFullWidthHero")
    @Expose
    private DayPortMediaDetails finderDetailFullWidthHero;

    @SerializedName("finderStandardThumb")
    @Expose
    private DayPortMediaDetails finderStandardThumb;

    @SerializedName("mapThumb")
    @Expose
    private DayPortMediaDetails mapThumb;

    public DayPortMediaDetails getCruiseDetailsDesktopItinerary() {
        return this.cruiseDetailsDesktopItinerary;
    }

    public void setCruiseDetailsDesktopItinerary(DayPortMediaDetails cruiseDetailsDesktopItinerary) {
        this.cruiseDetailsDesktopItinerary = cruiseDetailsDesktopItinerary;
    }

    public DayPortMediaDetails getCruiseDetailsMobileItinerary() {
        return this.cruiseDetailsMobileItinerary;
    }

    public void setCruiseDetailsMobileItinerary(DayPortMediaDetails cruiseDetailsMobileItinerary) {
        this.cruiseDetailsMobileItinerary = cruiseDetailsMobileItinerary;
    }

    public DayPortMediaDetails getFinderDetailFullWidthHero() {
        return this.finderDetailFullWidthHero;
    }

    public void setFinderDetailFullWidthHero(DayPortMediaDetails finderDetailFullWidthHero) {
        this.finderDetailFullWidthHero = finderDetailFullWidthHero;
    }

    public DayPortMediaDetails getFinderStandardThumb() {
        return this.finderStandardThumb;
    }

    public void setFinderStandardThumb(DayPortMediaDetails finderStandardThumb) {
        this.finderStandardThumb = finderStandardThumb;
    }

    public DayPortMediaDetails getMapThumb() {
        return this.mapThumb;
    }

    public void setMapThumb(DayPortMediaDetails mapThumb) {
        this.mapThumb = mapThumb;
    }
}
