package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ThemeParkInformation implements Serializable {
    private p<String> name = p.a();
    private p<String> facilityId = p.a();
    private p<String> startingFromPrice = p.a();

    @SerializedName("imageURL")
    private p<Map<String, String>> imageURLs = p.a();
    private p<String> sortOrder = p.a();

    public String getFacilityId() {
        return (String) this.facilityId.h();
    }

    public Map<String, String> getImageURLs() {
        return (Map) this.imageURLs.h();
    }

    public String getName() {
        return (String) this.name.h();
    }

    public String getStartingFromPrice() {
        return (String) this.startingFromPrice.h();
    }

    public String sortOrder() {
        return (String) this.sortOrder.h();
    }
}
