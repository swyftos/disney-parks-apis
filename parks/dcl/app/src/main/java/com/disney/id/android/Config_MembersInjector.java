package com.disney.id.android;

import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class Config_MembersInjector implements MembersInjector<Config> {
    public static void injectLogger(Config config, Logger logger) {
        config.logger = logger;
    }
}
