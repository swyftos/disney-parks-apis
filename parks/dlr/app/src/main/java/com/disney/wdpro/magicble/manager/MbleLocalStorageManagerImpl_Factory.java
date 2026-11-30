package com.disney.wdpro.magicble.manager;

import android.content.Context;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleLocalStorageManagerImpl_Factory implements e<MbleLocalStorageManagerImpl> {
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private MbleLocalStorageManagerImpl_Factory(j<Context> jVar, j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static MbleLocalStorageManagerImpl_Factory create(j<Context> jVar, j<x> jVar2) {
        return new MbleLocalStorageManagerImpl_Factory(jVar, jVar2);
    }

    public static MbleLocalStorageManagerImpl newInstance(Context context, x xVar) {
        return new MbleLocalStorageManagerImpl(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleLocalStorageManagerImpl m34get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
