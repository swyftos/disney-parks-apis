package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;

/* JADX INFO: loaded from: classes10.dex */
public final class ResortDlrDelegateAdapter_Factory implements jm0.e<ResortDlrDelegateAdapter> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<MyPlansManager> myPlansManagerProvider;
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final jm0.j<x> timeProvider;

    private ResortDlrDelegateAdapter_Factory(jm0.j<MyPlansRepository> jVar, jm0.j<MyPlansManager> jVar2, jm0.j<Context> jVar3, jm0.j<x> jVar4) {
        this.myPlansRepositoryProvider = jVar;
        this.myPlansManagerProvider = jVar2;
        this.contextProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static ResortDlrDelegateAdapter_Factory create(jm0.j<MyPlansRepository> jVar, jm0.j<MyPlansManager> jVar2, jm0.j<Context> jVar3, jm0.j<x> jVar4) {
        return new ResortDlrDelegateAdapter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ResortDlrDelegateAdapter newInstance(MyPlansRepository myPlansRepository, MyPlansManager myPlansManager, Context context) {
        return new ResortDlrDelegateAdapter(myPlansRepository, myPlansManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortDlrDelegateAdapter m207get() {
        ResortDlrDelegateAdapter resortDlrDelegateAdapterNewInstance = newInstance((MyPlansRepository) this.myPlansRepositoryProvider.get(), (MyPlansManager) this.myPlansManagerProvider.get(), (Context) this.contextProvider.get());
        ResortDlrDelegateAdapter_MembersInjector.injectTime(resortDlrDelegateAdapterNewInstance, (x) this.timeProvider.get());
        return resortDlrDelegateAdapterNewInstance;
    }
}
