package com.baidu.platform.a.i;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends com.baidu.platform.base.c {
    public b(LocationShareURLOption locationShareURLOption) {
        a(locationShareURLOption);
    }

    private void a(LocationShareURLOption locationShareURLOption) {
        this.d.a("qt", "cs");
        Point pointLl2point = CoordUtil.ll2point(locationShareURLOption.mLocation);
        this.d.a(MapBundleKey.MapObjKey.OBJ_GEO, pointLl2point.x + "|" + pointLl2point.y);
        this.d.a("t", locationShareURLOption.mName);
        this.d.a("cnt", locationShareURLOption.mSnippet);
        b(false);
        a(false);
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        return cVar.l();
    }
}
