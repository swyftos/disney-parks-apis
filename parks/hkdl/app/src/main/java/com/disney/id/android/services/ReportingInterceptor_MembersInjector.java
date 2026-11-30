package com.disney.id.android.services;

import bl0.b;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ReportingInterceptor_MembersInjector implements b<ReportingInterceptor> {
    private final Provider<Logger> loggerProvider;
    private final Provider<Tracker> trackerProvider;

    public ReportingInterceptor_MembersInjector(Provider<Logger> provider, Provider<Tracker> provider2) {
        this.loggerProvider = provider;
        this.trackerProvider = provider2;
    }

    public static b<ReportingInterceptor> create(Provider<Logger> provider, Provider<Tracker> provider2) {
        return new ReportingInterceptor_MembersInjector(provider, provider2);
    }

    public static void injectLogger(ReportingInterceptor reportingInterceptor, Logger logger) {
        reportingInterceptor.logger = logger;
    }

    public static void injectTracker(ReportingInterceptor reportingInterceptor, Tracker tracker) {
        reportingInterceptor.tracker = tracker;
    }

    public void injectMembers(ReportingInterceptor reportingInterceptor) {
        injectLogger(reportingInterceptor, (Logger) this.loggerProvider.get());
        injectTracker(reportingInterceptor, (Tracker) this.trackerProvider.get());
    }
}
