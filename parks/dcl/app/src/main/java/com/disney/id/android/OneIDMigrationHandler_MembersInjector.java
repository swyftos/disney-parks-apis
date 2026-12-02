package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class OneIDMigrationHandler_MembersInjector implements MembersInjector<OneIDMigrationHandler> {
    public static void injectStorage(OneIDMigrationHandler oneIDMigrationHandler, LocalStorage localStorage) {
        oneIDMigrationHandler.storage = localStorage;
    }

    public static void injectContext(OneIDMigrationHandler oneIDMigrationHandler, Context context) {
        oneIDMigrationHandler.context = context;
    }

    public static void injectSwidController(OneIDMigrationHandler oneIDMigrationHandler, SWID swid) {
        oneIDMigrationHandler.swidController = swid;
    }

    public static void injectConfigHandler(OneIDMigrationHandler oneIDMigrationHandler, ConfigHandler configHandler) {
        oneIDMigrationHandler.configHandler = configHandler;
    }

    public static void injectLogger(OneIDMigrationHandler oneIDMigrationHandler, Logger logger) {
        oneIDMigrationHandler.logger = logger;
    }
}
