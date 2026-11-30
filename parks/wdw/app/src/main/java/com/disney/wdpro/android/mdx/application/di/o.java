package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerUtils;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import java.util.Map;

/* JADX INFO: loaded from: classes32.dex */
public final class o implements jm0.e<MyPlansConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<ItineraryItemTransformerUtils> itineraryItemTransformerUtilsProvider;
    private final d module;
    private final jm0.j<MyPlansManager> myPlansManagerProvider;
    private final jm0.j<OppConfiguration> oppConfigurationProvider;
    private final jm0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> sectionAdaptersProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;

    private o(d dVar, jm0.j<Context> jVar, jm0.j<Vendomatic> jVar2, jm0.j<MyPlansManager> jVar3, jm0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar4, jm0.j<ItineraryItemTransformerUtils> jVar5, jm0.j<OppConfiguration> jVar6) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.vendomaticProvider = jVar2;
        this.myPlansManagerProvider = jVar3;
        this.sectionAdaptersProvider = jVar4;
        this.itineraryItemTransformerUtilsProvider = jVar5;
        this.oppConfigurationProvider = jVar6;
    }

    public static o a(d dVar, jm0.j<Context> jVar, jm0.j<Vendomatic> jVar2, jm0.j<MyPlansManager> jVar3, jm0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar4, jm0.j<ItineraryItemTransformerUtils> jVar5, jm0.j<OppConfiguration> jVar6) {
        return new o(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MyPlansConfiguration c(d dVar, Context context, Vendomatic vendomatic, MyPlansManager myPlansManager, Map<Integer, com.disney.wdpro.commons.adapter.c> map, ItineraryItemTransformerUtils itineraryItemTransformerUtils, OppConfiguration oppConfiguration) {
        return (MyPlansConfiguration) jm0.i.e(dVar.k(context, vendomatic, myPlansManager, map, itineraryItemTransformerUtils, oppConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyPlansConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (MyPlansManager) this.myPlansManagerProvider.get(), (Map) this.sectionAdaptersProvider.get(), (ItineraryItemTransformerUtils) this.itineraryItemTransformerUtilsProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
