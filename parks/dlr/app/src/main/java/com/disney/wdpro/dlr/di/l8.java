package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l8 implements tk0.e<MyPlansConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final h8 module;
    private final tk0.j<MyPlansManager> myPlansManagerProvider;
    private final tk0.j<OppConfiguration> oppConfigurationProvider;
    private final tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> sectionAdaptersProvider;

    private l8(h8 h8Var, tk0.j<Context> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar3, tk0.j<OppConfiguration> jVar4) {
        this.module = h8Var;
        this.contextProvider = jVar;
        this.myPlansManagerProvider = jVar2;
        this.sectionAdaptersProvider = jVar3;
        this.oppConfigurationProvider = jVar4;
    }

    public static l8 a(h8 h8Var, tk0.j<Context> jVar, tk0.j<MyPlansManager> jVar2, tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c>> jVar3, tk0.j<OppConfiguration> jVar4) {
        return new l8(h8Var, jVar, jVar2, jVar3, jVar4);
    }

    public static MyPlansConfiguration c(h8 h8Var, Context context, MyPlansManager myPlansManager, Map<Integer, com.disney.wdpro.commons.adapter.c> map, OppConfiguration oppConfiguration) {
        return (MyPlansConfiguration) tk0.i.e(h8Var.d(context, myPlansManager, map, oppConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyPlansConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (MyPlansManager) this.myPlansManagerProvider.get(), (Map) this.sectionAdaptersProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get());
    }
}
