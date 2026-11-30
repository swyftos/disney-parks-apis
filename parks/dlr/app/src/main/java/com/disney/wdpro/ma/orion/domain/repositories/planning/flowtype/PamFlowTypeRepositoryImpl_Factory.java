package com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class PamFlowTypeRepositoryImpl_Factory implements e<PamFlowTypeRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<OrionPamNewRelicReporter> orionPamNewRelicReporterProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private PamFlowTypeRepositoryImpl_Factory(j<SharedPreferences> jVar, j<o> jVar2, j<OrionPamNewRelicReporter> jVar3) {
        this.sharedPreferencesProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.orionPamNewRelicReporterProvider = jVar3;
    }

    public static PamFlowTypeRepositoryImpl_Factory create(j<SharedPreferences> jVar, j<o> jVar2, j<OrionPamNewRelicReporter> jVar3) {
        return new PamFlowTypeRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PamFlowTypeRepositoryImpl newInstance(SharedPreferences sharedPreferences, o oVar, OrionPamNewRelicReporter orionPamNewRelicReporter) {
        return new PamFlowTypeRepositoryImpl(sharedPreferences, oVar, orionPamNewRelicReporter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamFlowTypeRepositoryImpl m81get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (o) this.crashHelperProvider.get(), (OrionPamNewRelicReporter) this.orionPamNewRelicReporterProvider.get());
    }
}
