package com.baidu.mapapi.search.batch.geocode;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class PoiRegionsInfo extends BaseParams implements Serializable {

    @Properties(name = "direction_desc")
    private String a;

    @Properties(name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String b;

    @Properties(name = "tag")
    private String c;

    public String getDirectionDesc() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public String getTag() {
        return this.c;
    }

    public void setDirectionDesc(String str) {
        this.a = str;
    }

    public void setName(String str) {
        this.b = str;
    }

    public void setTag(String str) {
        this.c = str;
    }
}
