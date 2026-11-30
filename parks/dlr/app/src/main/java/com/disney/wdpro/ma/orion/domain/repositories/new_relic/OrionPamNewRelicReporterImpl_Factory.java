package com.disney.wdpro.ma.orion.domain.repositories.new_relic;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamNewRelicReporterImpl_Factory implements e<OrionPamNewRelicReporterImpl> {
    private final j<o> crashHelperProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private OrionPamNewRelicReporterImpl_Factory(j<o> jVar, j<SharedPreferences> jVar2) {
        this.crashHelperProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static OrionPamNewRelicReporterImpl_Factory create(j<o> jVar, j<SharedPreferences> jVar2) {
        return new OrionPamNewRelicReporterImpl_Factory(jVar, jVar2);
    }

    public static OrionPamNewRelicReporterImpl newInstance(o oVar, SharedPreferences sharedPreferences) {
        return new OrionPamNewRelicReporterImpl(oVar, sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamNewRelicReporterImpl m59get() {
        return newInstance((o) this.crashHelperProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
