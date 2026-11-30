package com.disney.wdpro.dinecheckin.resources;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DateTimeResourceWrapperImpl_Factory implements e<DateTimeResourceWrapperImpl> {
    private final j<DateTimeResourceContextWrapper> contextWrapperProvider;
    private final j<x> timeProvider;

    private DateTimeResourceWrapperImpl_Factory(j<DateTimeResourceContextWrapper> jVar, j<x> jVar2) {
        this.contextWrapperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static DateTimeResourceWrapperImpl_Factory create(j<DateTimeResourceContextWrapper> jVar, j<x> jVar2) {
        return new DateTimeResourceWrapperImpl_Factory(jVar, jVar2);
    }

    public static DateTimeResourceWrapperImpl newInstance(DateTimeResourceContextWrapper dateTimeResourceContextWrapper, x xVar) {
        return new DateTimeResourceWrapperImpl(dateTimeResourceContextWrapper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeResourceWrapperImpl m162get() {
        return newInstance((DateTimeResourceContextWrapper) this.contextWrapperProvider.get(), (x) this.timeProvider.get());
    }
}
