package com.baidu.platform.a.j;

import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b extends com.baidu.platform.base.a implements a {
    private OnGetSuggestionResultListener g = null;

    @Override // com.baidu.platform.a.j.a
    public boolean a(SuggestionSearchOption suggestionSearchOption) {
        c cVar = new c();
        cVar.a(SearchType.SUGGESTION_SEARCH_TYPE);
        return a(new d(suggestionSearchOption), this.g, cVar);
    }

    @Override // com.baidu.platform.a.j.a
    public void a(OnGetSuggestionResultListener onGetSuggestionResultListener) {
        this.c.lock();
        this.g = onGetSuggestionResultListener;
        this.c.unlock();
    }

    @Override // com.baidu.platform.a.j.a
    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
