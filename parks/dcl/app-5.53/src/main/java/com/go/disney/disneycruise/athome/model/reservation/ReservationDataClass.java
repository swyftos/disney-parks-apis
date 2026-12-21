package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationDataClass implements Serializable {

    @SerializedName("assets")
    private Map<String, ResAsset> assets;

    @SerializedName(OnBoardMetricsAnalyticsConstants.ITEMS)
    private List<Item> items;

    @SerializedName("labels")
    private ReservationListLabels labels;

    @SerializedName("links")
    private Map<String, ResMap> links;

    @SerializedName("pastVoyages")
    private List<PastVoyageItem> pastVoyageItems;

    @SerializedName("profiles")
    private Map<String, ResProfile> profiles;

    public List<Item> getItems() {
        List<Item> list = this.items;
        return list != null ? list : new ArrayList();
    }

    public void setItems(List<Item> value) {
        this.items = value;
    }

    public List<PastVoyageItem> getPastVoyageItems() {
        List<PastVoyageItem> list = this.pastVoyageItems;
        return list != null ? list : new ArrayList();
    }

    public void setPastVoyageItems(List<PastVoyageItem> value) {
        this.pastVoyageItems = value;
    }

    public List<ResAsset> getAssets() {
        ArrayList arrayList = new ArrayList();
        Map<String, ResAsset> map = this.assets;
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, ResAsset>> it = this.assets.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
        }
        return arrayList;
    }

    public void setAssets(Map<String, ResAsset> value) {
        this.assets = value;
    }

    public ResProfile[] getProfiles() {
        Map<String, ResProfile> map = this.profiles;
        int i = 0;
        if (map != null && map.size() > 0) {
            ResProfile[] resProfileArr = new ResProfile[this.profiles.size()];
            Iterator<Map.Entry<String, ResProfile>> it = this.profiles.entrySet().iterator();
            while (it.hasNext()) {
                resProfileArr[i] = it.next().getValue();
                i++;
            }
            return resProfileArr;
        }
        return new ResProfile[0];
    }

    public void setProfiles(Map<String, ResProfile> value) {
        this.profiles = value;
    }

    public Map<String, ResMap> getLinks() {
        return this.links;
    }

    public void setLinks(Map<String, ResMap> value) {
        this.links = value;
    }

    public ReservationListLabels getLabels() {
        return this.labels;
    }

    public void setLabels(ReservationListLabels labels) {
        this.labels = labels;
    }
}
