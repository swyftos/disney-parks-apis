package com.baidu.platform.a.e;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanConstant;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.location.CoordinateType;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class f extends com.baidu.platform.base.c {
    public f(ReverseGeoCodeOption reverseGeoCodeOption) {
        a(reverseGeoCodeOption);
    }

    private void a(ReverseGeoCodeOption reverseGeoCodeOption) {
        if (reverseGeoCodeOption.getLocation() != null) {
            LatLng latLng = new LatLng(reverseGeoCodeOption.getLocation().latitude, reverseGeoCodeOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.d.a(MapController.LOCATION_LAYER_TAG, latLng.latitude + "," + latLng.longitude);
        }
        if (reverseGeoCodeOption.getLanguage() == LanguageType.LanguageTypeEnglish) {
            this.d.a("language", BusRoutePlanConstant.Language.ENGLISH);
        } else {
            this.d.a("language", "zh-CN");
        }
        this.d.a("coordtype", CoordinateType.BD09LL);
        this.d.a("page_index", String.valueOf(reverseGeoCodeOption.getPageNum()));
        this.d.a("page_size", String.valueOf(reverseGeoCodeOption.getPageSize()));
        this.d.a("pois", "1");
        this.d.a("extensions_poi", "1");
        this.d.a("extensions_town", "true");
        if (reverseGeoCodeOption.getExtensionsRoad()) {
            this.d.a("extensions_road", "true");
        } else {
            this.d.a("extensions_road", "false");
        }
        String poiType = reverseGeoCodeOption.getPoiType();
        if (!TextUtils.isEmpty(poiType)) {
            this.d.a("poi_types", poiType);
        }
        this.d.a("entire_poi", String.valueOf(reverseGeoCodeOption.getEntirePoi()));
        this.d.a("sort_strategy", reverseGeoCodeOption.getSortStrategy().getDescription());
        this.d.a("output", "jsonaes");
        this.d.a("from", "android_map_sdk");
        this.d.a("latest_admin", String.valueOf(reverseGeoCodeOption.getLatestAdmin()));
        this.d.a("radius", String.valueOf(reverseGeoCodeOption.getRadius()));
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        return cVar.h();
    }
}
