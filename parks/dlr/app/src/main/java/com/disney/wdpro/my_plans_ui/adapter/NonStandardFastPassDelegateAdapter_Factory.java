package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class NonStandardFastPassDelegateAdapter_Factory implements tk0.e<NonStandardFastPassDelegateAdapter> {
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final tk0.j<MyPlansManager> myPlansManagerProvider;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<x> timeProvider;

    private NonStandardFastPassDelegateAdapter_Factory(tk0.j<x> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<MyPlansRepository> jVar3, tk0.j<DestinationCode> jVar4) {
        this.timeProvider = jVar;
        this.myPlansManagerProvider = jVar2;
        this.myPlansRepositoryProvider = jVar3;
        this.destinationCodeProvider = jVar4;
    }

    public static NonStandardFastPassDelegateAdapter_Factory create(tk0.j<x> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<MyPlansRepository> jVar3, tk0.j<DestinationCode> jVar4) {
        return new NonStandardFastPassDelegateAdapter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static NonStandardFastPassDelegateAdapter newInstance(x xVar, MyPlansManager myPlansManager, MyPlansRepository myPlansRepository) {
        return new NonStandardFastPassDelegateAdapter(xVar, myPlansManager, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NonStandardFastPassDelegateAdapter m198get() {
        NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapterNewInstance = newInstance((x) this.timeProvider.get(), (MyPlansManager) this.myPlansManagerProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
        NonStandardFastPassDelegateAdapter_MembersInjector.injectDestinationCode(nonStandardFastPassDelegateAdapterNewInstance, (DestinationCode) this.destinationCodeProvider.get());
        return nonStandardFastPassDelegateAdapterNewInstance;
    }
}
