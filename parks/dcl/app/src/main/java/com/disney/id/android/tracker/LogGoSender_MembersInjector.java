package com.disney.id.android.tracker;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.LogGoService;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class LogGoSender_MembersInjector implements MembersInjector<LogGoSender> {
    public static void injectLogger(LogGoSender logGoSender, Logger logger) {
        logGoSender.logger = logger;
    }

    public static void injectLogGoService(LogGoSender logGoSender, LogGoService logGoService) {
        logGoSender.logGoService = logGoService;
    }
}
