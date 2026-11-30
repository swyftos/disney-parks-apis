package com.baidu.mapapi.search.core;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class RecommendStationStopInfo {
    private String a;
    private List<RecommendStopInfo> b;

    public List<RecommendStopInfo> getRecommendStopInfoList() {
        return this.b;
    }

    public String getStationName() {
        return this.a;
    }

    public void setRecommendStopInfoList(List<RecommendStopInfo> list) {
        this.b = list;
    }

    public void setStationName(String str) {
        this.a = str;
    }
}
