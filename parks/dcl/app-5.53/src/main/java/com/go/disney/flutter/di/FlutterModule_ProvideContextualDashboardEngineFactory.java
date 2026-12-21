package com.go.disney.flutter.di;

import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import com.go.disney.flutter.engines.ContextualDashboardEngine;
import com.go.disney.flutter.helpers.DatabaseHelper;
import com.go.disney.flutter.managers.ChatManager;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterModule_ProvideContextualDashboardEngineFactory implements Factory<ContextualDashboardEngine> {
    public static ContextualDashboardEngine provideContextualDashboardEngine(FlutterModule instance, FlutterEngineManager flutterEngineManager, ChatManager chatManager, DatabaseHelper dclDatabaseHelper, FlutterJsonMapper flutterJsonMapper, FlutterUtils flutterUtils, ContextualDashboardPreferences contextualDashboardPreferences, VoyageStateManager voyageStateManager, RemoteConfig remoteConfig) {
        return (ContextualDashboardEngine) Preconditions.checkNotNullFromProvides(instance.provideContextualDashboardEngine(flutterEngineManager, chatManager, dclDatabaseHelper, flutterJsonMapper, flutterUtils, contextualDashboardPreferences, voyageStateManager, remoteConfig));
    }
}
