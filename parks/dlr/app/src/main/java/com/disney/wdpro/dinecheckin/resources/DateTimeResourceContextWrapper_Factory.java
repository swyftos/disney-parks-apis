package com.disney.wdpro.dinecheckin.resources;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DateTimeResourceContextWrapper_Factory implements e<DateTimeResourceContextWrapper> {
    private final j<Context> contextProvider;

    private DateTimeResourceContextWrapper_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static DateTimeResourceContextWrapper_Factory create(j<Context> jVar) {
        return new DateTimeResourceContextWrapper_Factory(jVar);
    }

    public static DateTimeResourceContextWrapper newInstance(Context context) {
        return new DateTimeResourceContextWrapper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeResourceContextWrapper m161get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
