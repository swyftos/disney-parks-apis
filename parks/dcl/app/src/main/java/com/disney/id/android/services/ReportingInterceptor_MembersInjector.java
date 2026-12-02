package com.disney.id.android.services;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ReportingInterceptor_MembersInjector implements MembersInjector<ReportingInterceptor> {
    public static void injectLogger(ReportingInterceptor reportingInterceptor, Logger logger) {
        reportingInterceptor.logger = logger;
    }

    public static void injectTracker(ReportingInterceptor reportingInterceptor, Tracker tracker) {
        reportingInterceptor.tracker = tracker;
    }
}
