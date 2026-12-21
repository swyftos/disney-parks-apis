package com.go.disney.disneycruise.onboard.data.content.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SpotlightTopic {

    @SerializedName("element")
    private String element;

    @SerializedName(AnalyticsConstants.EVENT_ID)
    private String id;
    private int primaryKey;

    @SerializedName("sortOrder")
    private int sortOrder;
    private String voyageDayDateStr;
    private String voyageDayId;

    public int getPrimaryKey() {
        return this.primaryKey;
    }

    public void setPrimaryKey(int primaryKey) {
        this.primaryKey = primaryKey;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getElement() {
        return this.element;
    }

    public void setElement(String element) {
        this.element = element;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getVoyageDayId() {
        return this.voyageDayId;
    }

    public void setVoyageDayId(String voyageDayId) {
        this.voyageDayId = voyageDayId;
    }

    public String getVoyageDayDateStr() {
        return this.voyageDayDateStr;
    }

    public void setVoyageDayDateStr(String voyageDayDateStr) {
        this.voyageDayDateStr = voyageDayDateStr;
    }
}
