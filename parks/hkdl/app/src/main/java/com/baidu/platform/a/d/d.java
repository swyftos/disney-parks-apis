package com.baidu.platform.a.d;

import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends com.baidu.platform.base.a implements e {
    private OnGetDistricSearchResultListener g = null;

    @Override // com.baidu.platform.a.d.e
    public boolean a(DistrictSearchOption districtSearchOption) {
        b bVar = new b();
        bVar.a(SearchType.DISTRICT_SEARCH);
        return a(new a(districtSearchOption), this.g, bVar);
    }

    @Override // com.baidu.platform.a.d.e
    public void a(OnGetDistricSearchResultListener onGetDistricSearchResultListener) {
        this.c.lock();
        this.g = onGetDistricSearchResultListener;
        this.c.unlock();
    }

    @Override // com.baidu.platform.a.d.e
    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
