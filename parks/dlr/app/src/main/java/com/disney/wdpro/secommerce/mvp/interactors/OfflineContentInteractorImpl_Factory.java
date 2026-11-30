package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.commons.monitor.v;
import com.squareup.otto.Bus;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class OfflineContentInteractorImpl_Factory implements tk0.e<OfflineContentInteractorImpl> {
    private final j<Bus> busProvider;
    private final j<PersistenceInteractor> persistenceInteractorProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<SpecialEventsInteractor> specialEventsInteractorProvider;

    private OfflineContentInteractorImpl_Factory(j<Bus> jVar, j<v> jVar2, j<PersistenceInteractor> jVar3, j<SpecialEventsInteractor> jVar4) {
        this.busProvider = jVar;
        this.reachabilityMonitorProvider = jVar2;
        this.persistenceInteractorProvider = jVar3;
        this.specialEventsInteractorProvider = jVar4;
    }

    public static OfflineContentInteractorImpl_Factory create(j<Bus> jVar, j<v> jVar2, j<PersistenceInteractor> jVar3, j<SpecialEventsInteractor> jVar4) {
        return new OfflineContentInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OfflineContentInteractorImpl newInstance(Bus bus, v vVar, PersistenceInteractor persistenceInteractor, SpecialEventsInteractor specialEventsInteractor) {
        return new OfflineContentInteractorImpl(bus, vVar, persistenceInteractor, specialEventsInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OfflineContentInteractorImpl m18get() {
        return newInstance((Bus) this.busProvider.get(), (v) this.reachabilityMonitorProvider.get(), (PersistenceInteractor) this.persistenceInteractorProvider.get(), (SpecialEventsInteractor) this.specialEventsInteractorProvider.get());
    }
}
