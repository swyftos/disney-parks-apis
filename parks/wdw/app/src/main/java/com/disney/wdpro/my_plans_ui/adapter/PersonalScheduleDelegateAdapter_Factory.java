package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: classes10.dex */
public final class PersonalScheduleDelegateAdapter_Factory implements jm0.e<PersonalScheduleDelegateAdapter> {
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final jm0.j<x> timeProvider;

    private PersonalScheduleDelegateAdapter_Factory(jm0.j<x> jVar, jm0.j<MyPlansRepository> jVar2) {
        this.timeProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static PersonalScheduleDelegateAdapter_Factory create(jm0.j<x> jVar, jm0.j<MyPlansRepository> jVar2) {
        return new PersonalScheduleDelegateAdapter_Factory(jVar, jVar2);
    }

    public static PersonalScheduleDelegateAdapter newInstance(x xVar, MyPlansRepository myPlansRepository) {
        return new PersonalScheduleDelegateAdapter(xVar, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersonalScheduleDelegateAdapter m203get() {
        return newInstance((x) this.timeProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
