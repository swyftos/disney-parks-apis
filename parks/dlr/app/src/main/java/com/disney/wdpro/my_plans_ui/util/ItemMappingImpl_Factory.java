package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerUtils;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ItemMappingImpl_Factory implements tk0.e<ItemMappingImpl> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<ItineraryItemTransformerUtils> itineraryItemTransformerUtilsProvider;
    private final tk0.j<MyPlansConfiguration> myPlansConfigurationProvider;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<x> timeProvider;

    private ItemMappingImpl_Factory(tk0.j<x> jVar, tk0.j<MyPlansConfiguration> jVar2, tk0.j<MyPlansRepository> jVar3, tk0.j<ItineraryItemTransformerUtils> jVar4, tk0.j<Context> jVar5) {
        this.timeProvider = jVar;
        this.myPlansConfigurationProvider = jVar2;
        this.myPlansRepositoryProvider = jVar3;
        this.itineraryItemTransformerUtilsProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static ItemMappingImpl_Factory create(tk0.j<x> jVar, tk0.j<MyPlansConfiguration> jVar2, tk0.j<MyPlansRepository> jVar3, tk0.j<ItineraryItemTransformerUtils> jVar4, tk0.j<Context> jVar5) {
        return new ItemMappingImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ItemMappingImpl newInstance(x xVar, MyPlansConfiguration myPlansConfiguration, MyPlansRepository myPlansRepository, ItineraryItemTransformerUtils itineraryItemTransformerUtils, Context context) {
        return new ItemMappingImpl(xVar, myPlansConfiguration, myPlansRepository, itineraryItemTransformerUtils, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItemMappingImpl m282get() {
        return newInstance((x) this.timeProvider.get(), (MyPlansConfiguration) this.myPlansConfigurationProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get(), (ItineraryItemTransformerUtils) this.itineraryItemTransformerUtilsProvider.get(), (Context) this.contextProvider.get());
    }
}
