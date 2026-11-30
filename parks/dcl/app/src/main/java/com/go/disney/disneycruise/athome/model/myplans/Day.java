package com.go.disney.disneycruise.athome.model.myplans;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Day implements RecyclerViewType, Serializable {

    @SerializedName(AnalyticsConstants.AT_SEA)
    @Expose
    private AtSea atSea;

    @SerializedName("bookingCapabilities")
    @Expose
    private BookingCapabilities bookingCapabilities;

    @SerializedName("date")
    @Expose
    private String date;

    @SerializedName("dayPortMedia")
    @Expose
    private DayPortMedia dayPortMedia;
    private int defaultImage;

    @SerializedName(OnBoardMetricsAnalyticsConstants.PORTS)
    @Expose
    private List<Port> ports = null;
    private String url;
    private int viewType;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 26;
    }

    public DayPortMedia getDayPortMedia() {
        return this.dayPortMedia;
    }

    public void setDayPortMedia(DayPortMedia dayPortMedia) {
        this.dayPortMedia = dayPortMedia;
    }

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }

    public List<Port> getPorts() {
        return this.ports;
    }

    public void setPorts(List<Port> value) {
        this.ports = value;
    }

    public BookingCapabilities getBookingCapabilities() {
        return this.bookingCapabilities;
    }

    public void setBookingCapabilities(BookingCapabilities value) {
        this.bookingCapabilities = value;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String value) {
        this.date = value;
    }

    public AtSea getAtSea() {
        return this.atSea;
    }

    public void setAtSea(AtSea value) {
        this.atSea = value;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getDefaultImage() {
        return this.defaultImage;
    }

    public void setDefaultImage(int defaultImage) {
        this.defaultImage = defaultImage;
    }
}
