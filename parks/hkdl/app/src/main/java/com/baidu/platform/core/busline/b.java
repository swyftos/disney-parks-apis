package com.baidu.platform.core.busline;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanConstant;
import com.baidu.platform.comapi.location.CoordinateType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends com.baidu.platform.base.c {
    public b(BusLineSearchOption busLineSearchOption) {
        a(busLineSearchOption);
    }

    private void a(BusLineSearchOption busLineSearchOption) {
        this.d.a("uid", busLineSearchOption.mUid);
        if (!TextUtils.isEmpty(busLineSearchOption.mStartUid)) {
            this.d.a("suid", busLineSearchOption.mStartUid);
        }
        if (!TextUtils.isEmpty(busLineSearchOption.mEndUid)) {
            this.d.a("euid", busLineSearchOption.mEndUid);
        }
        if (busLineSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.d.a("language", BusRoutePlanConstant.Language.ENGLISH);
        }
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            this.d.a("ret_coordtype", "gcj02ll");
        } else {
            this.d.a("ret_coordtype", CoordinateType.BD09LL);
        }
        Integer num = busLineSearchOption.mCity;
        if (num != null) {
            this.d.a("city_id", num.toString());
        }
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        return cVar.a();
    }
}
