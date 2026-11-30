package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class FeatureBadgeConfig implements Serializable {

    @JsonProperty("maxCount")
    private Integer maxCount;

    @JsonProperty("maxText")
    private String maxText;

    public Integer getMaxCount() {
        return this.maxCount;
    }

    public String getMaxText() {
        return this.maxText;
    }

    public void setMaxCount(Integer num) {
        this.maxCount = num;
    }

    public void setMaxText(String str) {
        this.maxText = str;
    }
}
