package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvideOrionPamNewRelicReporterFactory implements tk0.e<OrionPamNewRelicReporter> {
    private final tk0.j<OrionPamNewRelicReporterImpl> implProvider;
    private final OrionUiModule module;

    private OrionUiModule_ProvideOrionPamNewRelicReporterFactory(OrionUiModule orionUiModule, tk0.j<OrionPamNewRelicReporterImpl> jVar) {
        this.module = orionUiModule;
        this.implProvider = jVar;
    }

    public static OrionUiModule_ProvideOrionPamNewRelicReporterFactory create(OrionUiModule orionUiModule, tk0.j<OrionPamNewRelicReporterImpl> jVar) {
        return new OrionUiModule_ProvideOrionPamNewRelicReporterFactory(orionUiModule, jVar);
    }

    public static OrionPamNewRelicReporter provideOrionPamNewRelicReporter(OrionUiModule orionUiModule, OrionPamNewRelicReporterImpl orionPamNewRelicReporterImpl) {
        return (OrionPamNewRelicReporter) tk0.i.e(orionUiModule.provideOrionPamNewRelicReporter(orionPamNewRelicReporterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamNewRelicReporter m214get() {
        return provideOrionPamNewRelicReporter(this.module, (OrionPamNewRelicReporterImpl) this.implProvider.get());
    }
}
