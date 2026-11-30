package com.baidu.platform.a.a;

import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapapi.search.aoi.OnGetAoiSearchResultListener;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends com.baidu.platform.base.a {
    private OnGetAoiSearchResultListener g;

    public boolean a(AoiSearchOption aoiSearchOption) {
        a aVar = new a();
        aVar.a(SearchType.AOI_SEARCH);
        return a(new c(aoiSearchOption), this.g, aVar);
    }

    public void a(OnGetAoiSearchResultListener onGetAoiSearchResultListener) {
        this.c.lock();
        this.g = onGetAoiSearchResultListener;
        this.c.unlock();
    }

    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
