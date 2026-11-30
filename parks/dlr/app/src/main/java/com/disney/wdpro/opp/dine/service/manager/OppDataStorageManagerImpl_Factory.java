package com.disney.wdpro.opp.dine.service.manager;

import android.content.Context;
import com.google.gson.Gson;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OppDataStorageManagerImpl_Factory implements e<OppDataStorageManagerImpl> {
    private final j<Context> contextProvider;
    private final j<StickyEventBus> eventBusProvider;
    private final j<Gson> gsonProvider;
    private final j<VnManager> vnManagerProvider;

    private OppDataStorageManagerImpl_Factory(j<Context> jVar, j<StickyEventBus> jVar2, j<VnManager> jVar3, j<Gson> jVar4) {
        this.contextProvider = jVar;
        this.eventBusProvider = jVar2;
        this.vnManagerProvider = jVar3;
        this.gsonProvider = jVar4;
    }

    public static OppDataStorageManagerImpl_Factory create(j<Context> jVar, j<StickyEventBus> jVar2, j<VnManager> jVar3, j<Gson> jVar4) {
        return new OppDataStorageManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OppDataStorageManagerImpl newInstance(Context context, StickyEventBus stickyEventBus, VnManager vnManager, Gson gson) {
        return new OppDataStorageManagerImpl(context, stickyEventBus, vnManager, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppDataStorageManagerImpl m423get() {
        return newInstance((Context) this.contextProvider.get(), (StickyEventBus) this.eventBusProvider.get(), (VnManager) this.vnManagerProvider.get(), (Gson) this.gsonProvider.get());
    }
}
