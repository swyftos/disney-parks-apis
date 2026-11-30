package com.disney.wdpro.facility.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class XbsAnalyticsPageDTO {

    @JsonProperty("detailname")
    private String detailName;

    @Nullable
    public String getDetailName() {
        return this.detailName;
    }
}
