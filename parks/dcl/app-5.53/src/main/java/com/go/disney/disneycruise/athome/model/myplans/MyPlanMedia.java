package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlanMedia implements Serializable {

    @SerializedName("cruiseDetailsDesktopItinerary")
    @Expose
    private Media cruiseDetailsDesktopItinerary;

    @SerializedName("cruiseDetailsMobileItinerary")
    @Expose
    private Media cruiseDetailsMobileItinerary;

    @SerializedName("finderDetailFullWidthHero")
    @Expose
    private Media finderDetailFullWidthHero;

    @SerializedName("finderDetailNarrowHero")
    @Expose
    private Media finderDetailNarrowHero;

    @SerializedName("finderDetailStateroomsFullWidthHero")
    @Expose
    private Media finderDetailStateroomsFullWidthHero;

    @SerializedName("finderStandardThumb")
    @Expose
    private Media finderStandardThumb;

    @SerializedName("itineraryStandardThumb")
    @Expose
    private Media itineraryStandardThumb;

    @SerializedName("mapThumb")
    @Expose
    private Media mapThumb;

    @SerializedName("retinaMobileVignetteCruise")
    @Expose
    private Media retinaMobileVignetteCruise;

    @SerializedName("retinaPcVignetteCruise")
    @Expose
    private Media retinaPcVignetteCruise;

    @SerializedName("retinaTabletVignetteCruise")
    @Expose
    private Media retinaTabletVignetteCruise;

    public Media getItineraryStandardThumb() {
        return this.itineraryStandardThumb;
    }

    public void setItineraryStandardThumb(Media itineraryStandardThumb) {
        this.itineraryStandardThumb = itineraryStandardThumb;
    }

    public Media getMapThumb() {
        return this.mapThumb;
    }

    public void setMapThumb(Media mapThumb) {
        this.mapThumb = mapThumb;
    }

    public Media getFinderDetailNarrowHero() {
        return this.finderDetailNarrowHero;
    }

    public void setFinderDetailNarrowHero(Media finderDetailNarrowHero) {
        this.finderDetailNarrowHero = finderDetailNarrowHero;
    }

    public Media getFinderStandardThumb() {
        return this.finderStandardThumb;
    }

    public void setFinderStandardThumb(Media finderStandardThumb) {
        this.finderStandardThumb = finderStandardThumb;
    }

    public Media getFinderDetailFullWidthHero() {
        return this.finderDetailFullWidthHero;
    }

    public void setFinderDetailFullWidthHero(Media finderDetailFullWidthHero) {
        this.finderDetailFullWidthHero = finderDetailFullWidthHero;
    }

    public Media getRetinaTabletVignetteCruise() {
        return this.retinaTabletVignetteCruise;
    }

    public void setRetinaTabletVignetteCruise(Media retinaTabletVignetteCruise) {
        this.retinaTabletVignetteCruise = retinaTabletVignetteCruise;
    }

    public Media getFinderDetailStateroomsFullWidthHero() {
        return this.finderDetailStateroomsFullWidthHero;
    }

    public void setFinderDetailStateroomsFullWidthHero(Media finderDetailStateroomsFullWidthHero) {
        this.finderDetailStateroomsFullWidthHero = finderDetailStateroomsFullWidthHero;
    }

    public Media getRetinaPcVignetteCruise() {
        return this.retinaPcVignetteCruise;
    }

    public void setRetinaPcVignetteCruise(Media retinaPcVignetteCruise) {
        this.retinaPcVignetteCruise = retinaPcVignetteCruise;
    }

    public Media getRetinaMobileVignetteCruise() {
        return this.retinaMobileVignetteCruise;
    }

    public void setRetinaMobileVignetteCruise(Media retinaMobileVignetteCruise) {
        this.retinaMobileVignetteCruise = retinaMobileVignetteCruise;
    }

    public Media getCruiseDetailsDesktopItinerary() {
        return this.cruiseDetailsDesktopItinerary;
    }

    public void setCruiseDetailsDesktopItinerary(Media cruiseDetailsDesktopItinerary) {
        this.cruiseDetailsDesktopItinerary = cruiseDetailsDesktopItinerary;
    }

    public Media getCruiseDetailsMobileItinerary() {
        return this.cruiseDetailsMobileItinerary;
    }

    public void setCruiseDetailsMobileItinerary(Media cruiseDetailsMobileItinerary) {
        this.cruiseDetailsMobileItinerary = cruiseDetailsMobileItinerary;
    }
}
