package com.baidu.mapapi.search.batch.geocode;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class RoadInfo extends BaseParams implements Serializable {

    @Properties(name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String a;

    @Properties(name = "distance")
    private String b;

    public String getDistance() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public void setDistance(String str) {
        this.b = str;
    }

    public void setName(String str) {
        this.a = str;
    }
}
