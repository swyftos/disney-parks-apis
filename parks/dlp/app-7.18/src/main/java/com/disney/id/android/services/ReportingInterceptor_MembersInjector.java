package com.disney.id.android.services;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class ReportingInterceptor_MembersInjector implements MembersInjector<ReportingInterceptor> {
    private final Provider loggerProvider;
    private final Provider trackerProvider;

    public ReportingInterceptor_MembersInjector(Provider<Logger> provider, Provider<Tracker> provider2) {
        this.loggerProvider = provider;
        this.trackerProvider = provider2;
    }

    public static MembersInjector<ReportingInterceptor> create(Provider<Logger> provider, Provider<Tracker> provider2) {
        return new ReportingInterceptor_MembersInjector(provider, provider2);
    }

    public void injectMembers(ReportingInterceptor reportingInterceptor) {
        injectLogger(reportingInterceptor, (Logger) this.loggerProvider.get());
        injectTracker(reportingInterceptor, (Tracker) this.trackerProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.services.ReportingInterceptor.logger")
    public static void injectLogger(ReportingInterceptor reportingInterceptor, Logger logger) {
        reportingInterceptor.logger = logger;
    }

    @InjectedFieldSignature("com.disney.id.android.services.ReportingInterceptor.tracker")
    public static void injectTracker(ReportingInterceptor reportingInterceptor, Tracker tracker) {
        reportingInterceptor.tracker = tracker;
    }
}
