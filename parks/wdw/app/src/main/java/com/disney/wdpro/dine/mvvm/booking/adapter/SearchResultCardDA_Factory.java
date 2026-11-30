package com.disney.wdpro.dine.mvvm.booking.adapter;

import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SearchResultCardDA_Factory implements jm0.e<SearchResultCardDA> {
    private final j<SearchResultCardDA.ActionListener> actionListenerProvider;

    private SearchResultCardDA_Factory(j<SearchResultCardDA.ActionListener> jVar) {
        this.actionListenerProvider = jVar;
    }

    public static SearchResultCardDA_Factory create(j<SearchResultCardDA.ActionListener> jVar) {
        return new SearchResultCardDA_Factory(jVar);
    }

    public static SearchResultCardDA newInstance(SearchResultCardDA.ActionListener actionListener) {
        return new SearchResultCardDA(actionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SearchResultCardDA m134get() {
        return newInstance((SearchResultCardDA.ActionListener) this.actionListenerProvider.get());
    }
}
