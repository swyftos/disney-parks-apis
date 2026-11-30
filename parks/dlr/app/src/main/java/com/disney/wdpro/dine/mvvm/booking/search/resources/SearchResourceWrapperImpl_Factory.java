package com.disney.wdpro.dine.mvvm.booking.search.resources;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SearchResourceWrapperImpl_Factory implements e<SearchResourceWrapperImpl> {
    private final j<Context> contextProvider;
    private final j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<x> timeProvider;

    private SearchResourceWrapperImpl_Factory(j<Context> jVar, j<x> jVar2, j<DineDateTimeResourceWrapper> jVar3) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.dateTimeResourceWrapperProvider = jVar3;
    }

    public static SearchResourceWrapperImpl_Factory create(j<Context> jVar, j<x> jVar2, j<DineDateTimeResourceWrapper> jVar3) {
        return new SearchResourceWrapperImpl_Factory(jVar, jVar2, jVar3);
    }

    public static SearchResourceWrapperImpl newInstance(Context context, x xVar, DineDateTimeResourceWrapper dineDateTimeResourceWrapper) {
        return new SearchResourceWrapperImpl(context, xVar, dineDateTimeResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SearchResourceWrapperImpl m203get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get());
    }
}
