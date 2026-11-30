package com.baidu.platform.a.g;

import com.baidu.mapapi.search.recommendstop.OnGetRecommendStopResultListener;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends com.baidu.platform.base.a implements a {
    private OnGetRecommendStopResultListener g = null;

    @Override // com.baidu.platform.a.g.a
    public boolean a(RecommendStopSearchOption recommendStopSearchOption) {
        c cVar = new c();
        cVar.a(SearchType.RECOMMEND_STOP);
        return a(new d(recommendStopSearchOption), this.g, cVar);
    }

    @Override // com.baidu.platform.a.g.a
    public void a(OnGetRecommendStopResultListener onGetRecommendStopResultListener) {
        this.c.lock();
        this.g = onGetRecommendStopResultListener;
        this.c.unlock();
    }

    @Override // com.baidu.platform.a.g.a
    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
