package com.baidu.platform.a.f;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.mapapi.search.poi.PoiServerType;
import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanConstant;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class e extends com.baidu.platform.base.c {
    private PoiServerType e = PoiServerType.POI_SERVER_TYPE_DEFAULT;

    e(PoiDetailSearchOption poiDetailSearchOption) {
        a(poiDetailSearchOption);
    }

    private void a(PoiDetailSearchOption poiDetailSearchOption) {
        if (poiDetailSearchOption == null) {
            LogInstrumentation.e(e.class.getSimpleName(), "Option is null");
            return;
        }
        this.e = poiDetailSearchOption.mServerType;
        if (!poiDetailSearchOption.isSearchByUids()) {
            poiDetailSearchOption.poiUids(poiDetailSearchOption.getUid());
        }
        if (poiDetailSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.d.a("language", BusRoutePlanConstant.Language.ENGLISH);
        }
        this.d.a("photo_show", poiDetailSearchOption.isShowPhoto() ? "true" : "false");
        this.d.a("uids", poiDetailSearchOption.getUids());
        this.d.a("extensions_adcode", poiDetailSearchOption.isExtendAdcode() ? "true" : "false");
        this.d.a("output", BodyData.TYPE_JSON);
        this.d.a("scope", "2");
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        if (this.e == PoiServerType.POI_SERVER_TYPE_ABROAD) {
            return cVar.c();
        }
        return cVar.o();
    }
}
