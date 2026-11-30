package com.disney.id.android.utils;

import com.disney.id.android.logging.Logger;
import javax.inject.Provider;
import sk0.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
