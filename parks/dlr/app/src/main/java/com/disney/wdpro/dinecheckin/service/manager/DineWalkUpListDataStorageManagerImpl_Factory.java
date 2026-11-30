package com.disney.wdpro.dinecheckin.service.manager;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineWalkUpListDataStorageManagerImpl_Factory implements e<DineWalkUpListDataStorageManagerImpl> {
    private final j<Context> contextProvider;

    private DineWalkUpListDataStorageManagerImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static DineWalkUpListDataStorageManagerImpl_Factory create(j<Context> jVar) {
        return new DineWalkUpListDataStorageManagerImpl_Factory(jVar);
    }

    public static DineWalkUpListDataStorageManagerImpl newInstance(Context context) {
        return new DineWalkUpListDataStorageManagerImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineWalkUpListDataStorageManagerImpl m165get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
