package com.disney.wdpro.virtualqueue.themer;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import dl0.e;
import dl0.j;
import so.a;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueThemer_Factory implements e<VirtualQueueThemer> {
    private final j<ep.j> cbEnvironmentProvider;
    private final j<Context> contextProvider;
    private final j<a> disneyLocaleProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private VirtualQueueThemer_Factory(j<n> jVar, j<VirtualQueueRepository> jVar2, j<ep.j> jVar3, j<a> jVar4, j<Context> jVar5) {
        this.parkAppConfigurationProvider = jVar;
        this.virtualQueueRepositoryProvider = jVar2;
        this.cbEnvironmentProvider = jVar3;
        this.disneyLocaleProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static VirtualQueueThemer_Factory create(j<n> jVar, j<VirtualQueueRepository> jVar2, j<ep.j> jVar3, j<a> jVar4, j<Context> jVar5) {
        return new VirtualQueueThemer_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static VirtualQueueThemer newInstance(n nVar, VirtualQueueRepository virtualQueueRepository, ep.j jVar, a aVar, Context context) {
        return new VirtualQueueThemer(nVar, virtualQueueRepository, jVar, aVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueThemer m242get() {
        return newInstance((n) this.parkAppConfigurationProvider.get(), (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get(), (ep.j) this.cbEnvironmentProvider.get(), (a) this.disneyLocaleProvider.get(), (Context) this.contextProvider.get());
    }
}
