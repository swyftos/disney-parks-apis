package com.disney.wdpro.dine.util.resource;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class DineDateTimeResourceContextWrapper_Factory implements e<DineDateTimeResourceContextWrapper> {
    private final j<Context> contextProvider;

    private DineDateTimeResourceContextWrapper_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static DineDateTimeResourceContextWrapper_Factory create(j<Context> jVar) {
        return new DineDateTimeResourceContextWrapper_Factory(jVar);
    }

    public static DineDateTimeResourceContextWrapper newInstance(Context context) {
        return new DineDateTimeResourceContextWrapper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineDateTimeResourceContextWrapper m160get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
