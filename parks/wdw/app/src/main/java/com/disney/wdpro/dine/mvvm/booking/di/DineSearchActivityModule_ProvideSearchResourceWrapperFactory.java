package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.search.resources.SearchResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineSearchActivityModule_ProvideSearchResourceWrapperFactory implements e<SearchResourceWrapper> {
    private final j<SearchResourceWrapperImpl> implProvider;
    private final DineSearchActivityModule module;

    private DineSearchActivityModule_ProvideSearchResourceWrapperFactory(DineSearchActivityModule dineSearchActivityModule, j<SearchResourceWrapperImpl> jVar) {
        this.module = dineSearchActivityModule;
        this.implProvider = jVar;
    }

    public static DineSearchActivityModule_ProvideSearchResourceWrapperFactory create(DineSearchActivityModule dineSearchActivityModule, j<SearchResourceWrapperImpl> jVar) {
        return new DineSearchActivityModule_ProvideSearchResourceWrapperFactory(dineSearchActivityModule, jVar);
    }

    public static SearchResourceWrapper provideSearchResourceWrapper(DineSearchActivityModule dineSearchActivityModule, SearchResourceWrapperImpl searchResourceWrapperImpl) {
        return (SearchResourceWrapper) i.e(dineSearchActivityModule.provideSearchResourceWrapper(searchResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SearchResourceWrapper m244get() {
        return provideSearchResourceWrapper(this.module, (SearchResourceWrapperImpl) this.implProvider.get());
    }
}
