package com.baidu.platform.a.j;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanConstant;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends com.baidu.platform.base.c {
    public d(SuggestionSearchOption suggestionSearchOption) {
        a(suggestionSearchOption);
    }

    private void a(SuggestionSearchOption suggestionSearchOption) {
        this.d.a("query", suggestionSearchOption.mKeyword);
        this.d.a("region", suggestionSearchOption.mCity);
        if (suggestionSearchOption.mLocation != null) {
            LatLng latLng = suggestionSearchOption.mLocation;
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            this.d.a(MapController.LOCATION_LAYER_TAG, latLng2.latitude + "," + latLng2.longitude);
        }
        if (suggestionSearchOption.mCityLimit.booleanValue()) {
            this.d.a("city_limit", "true");
        } else {
            this.d.a("city_limit", "false");
        }
        if (suggestionSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.d.a("language", BusRoutePlanConstant.Language.ENGLISH);
        }
        if (suggestionSearchOption.mHotWord) {
            this.d.a("hotword", "true");
        } else {
            this.d.a("hotword", "false");
        }
        this.d.a("from", "android_map_sdk");
        this.d.a("output", BodyData.TYPE_JSON);
        this.d.a("extensions_adcode", suggestionSearchOption.isExtendAdcode() ? "true" : "false");
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        return cVar.s();
    }
}
