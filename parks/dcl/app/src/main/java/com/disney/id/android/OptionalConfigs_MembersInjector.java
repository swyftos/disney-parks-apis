package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class OptionalConfigs_MembersInjector implements MembersInjector<OptionalConfigs> {
    public static void injectLogger(OptionalConfigs optionalConfigs, Logger logger) {
        optionalConfigs.logger = logger;
    }
}
