package com.disney.id.android.utils;

import bl0.b;
import com.disney.id.android.logging.Logger;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ActivityFlagParser_MembersInjector implements b<ActivityFlagParser> {
    private final Provider<Logger> loggerProvider;

    public ActivityFlagParser_MembersInjector(Provider<Logger> provider) {
        this.loggerProvider = provider;
    }

    public static b<ActivityFlagParser> create(Provider<Logger> provider) {
        return new ActivityFlagParser_MembersInjector(provider);
    }

    public static void injectLogger(ActivityFlagParser activityFlagParser, Logger logger) {
        activityFlagParser.logger = logger;
    }

    public void injectMembers(ActivityFlagParser activityFlagParser) {
        injectLogger(activityFlagParser, (Logger) this.loggerProvider.get());
    }
}
