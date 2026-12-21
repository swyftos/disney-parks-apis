package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.di;

import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.eventmodule.HawkeyeReporterProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ReportingModule_ProvideReporting$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeReporterProvider> {
    private final ReportingModule module;
    private final Provider<NewRelicAnalyticsHelper> reporterProvider;

    private ReportingModule_ProvideReporting$dcl_magicband_plus_releaseFactory(ReportingModule reportingModule, Provider<NewRelicAnalyticsHelper> provider) {
        this.module = reportingModule;
        this.reporterProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeReporterProvider m967get() {
        return provideReporting$dcl_magicband_plus_release(this.module, (NewRelicAnalyticsHelper) this.reporterProvider.get());
    }

    public static ReportingModule_ProvideReporting$dcl_magicband_plus_releaseFactory create(ReportingModule reportingModule, Provider<NewRelicAnalyticsHelper> provider) {
        return new ReportingModule_ProvideReporting$dcl_magicband_plus_releaseFactory(reportingModule, provider);
    }

    public static HawkeyeReporterProvider provideReporting$dcl_magicband_plus_release(ReportingModule reportingModule, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return (HawkeyeReporterProvider) Preconditions.checkNotNullFromProvides(reportingModule.provideReporting$dcl_magicband_plus_release(newRelicAnalyticsHelper));
    }
}
