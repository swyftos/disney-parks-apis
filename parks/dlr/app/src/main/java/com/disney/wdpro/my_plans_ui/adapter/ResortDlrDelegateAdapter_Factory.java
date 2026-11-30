package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ResortDlrDelegateAdapter_Factory implements tk0.e<ResortDlrDelegateAdapter> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<MyPlansManager> myPlansManagerProvider;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<x> timeProvider;

    private ResortDlrDelegateAdapter_Factory(tk0.j<MyPlansRepository> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<Context> jVar3, tk0.j<x> jVar4) {
        this.myPlansRepositoryProvider = jVar;
        this.myPlansManagerProvider = jVar2;
        this.contextProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static ResortDlrDelegateAdapter_Factory create(tk0.j<MyPlansRepository> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<Context> jVar3, tk0.j<x> jVar4) {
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
