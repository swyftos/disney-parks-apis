package com.baidu.mapapi.search.poi.v3;

import com.baidu.mapapi.search.poi.v3.bean.PoiResponse;
import com.baidu.mapapi.search.poi.v3.bean.SugResponse;
import com.baidu.platform.a.f.i.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface IPoiPlaceSearch {
    static IPoiPlaceSearch getInstance() {
        return a.a();
    }

    void searchPlaceAround(AroundOption aroundOption, PoiPlaceResultCallback<PoiResponse> poiPlaceResultCallback);

    void searchPlaceDetail(DetailOption detailOption, PoiPlaceResultCallback<PoiResponse> poiPlaceResultCallback);

    void searchPlacePolygon(PolygonOption polygonOption, PoiPlaceResultCallback<PoiResponse> poiPlaceResultCallback);

    void searchPlaceRegion(RegionOption regionOption, PoiPlaceResultCallback<PoiResponse> poiPlaceResultCallback);

    void searchPlaceSuggestion(SuggestionOption suggestionOption, PoiPlaceResultCallback<SugResponse> poiPlaceResultCallback);
}
