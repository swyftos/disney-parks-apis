package com.baidu.platform.a.c;

import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends com.baidu.platform.base.a {
    private OnGetBuildingSearchResultListener g;

    public boolean a(BuildingSearchOption buildingSearchOption) {
        a aVar = new a();
        aVar.a(SearchType.BUILDING_SEARCH);
        return a(new c(buildingSearchOption), this.g, aVar);
    }

    public void a(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        this.c.lock();
        this.g = onGetBuildingSearchResultListener;
        this.c.unlock();
    }

    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
