package com.disney.wdpro.opp.dine.activity.di;

import com.disney.wdpro.opp.dine.review.util.OppOrderNotificationBuilder;
import com.disney.wdpro.opp.dine.review.util.OppOrderNotificationBuilderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineActivityModule_ProvideOppOrderNotificationBuilderFactory implements e<OppOrderNotificationBuilder> {
    private final j<OppOrderNotificationBuilderImpl> implProvider;
    private final OppDineActivityModule module;

    private OppDineActivityModule_ProvideOppOrderNotificationBuilderFactory(OppDineActivityModule oppDineActivityModule, j<OppOrderNotificationBuilderImpl> jVar) {
        this.module = oppDineActivityModule;
        this.implProvider = jVar;
    }

    public static OppDineActivityModule_ProvideOppOrderNotificationBuilderFactory create(OppDineActivityModule oppDineActivityModule, j<OppOrderNotificationBuilderImpl> jVar) {
        return new OppDineActivityModule_ProvideOppOrderNotificationBuilderFactory(oppDineActivityModule, jVar);
    }

    public static OppOrderNotificationBuilder provideOppOrderNotificationBuilder(OppDineActivityModule oppDineActivityModule, OppOrderNotificationBuilderImpl oppOrderNotificationBuilderImpl) {
        return (OppOrderNotificationBuilder) i.e(oppDineActivityModule.provideOppOrderNotificationBuilder(oppOrderNotificationBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppOrderNotificationBuilder m980get() {
        return provideOppOrderNotificationBuilder(this.module, (OppOrderNotificationBuilderImpl) this.implProvider.get());
    }
}
