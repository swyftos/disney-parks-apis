package com.go.disney.disneycruise.onboard.data.content.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class SpotlightTopic {

    @SerializedName("element")
    private String element;

    @SerializedName("id")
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
