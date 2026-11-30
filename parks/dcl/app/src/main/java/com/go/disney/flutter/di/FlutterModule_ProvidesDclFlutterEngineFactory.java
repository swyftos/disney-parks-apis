package com.go.disney.flutter.di;

import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvidesDclFlutterEngineFactory implements Factory<JourneyDashboardEngine> {
    public static JourneyDashboardEngine providesDclFlutterEngine(FlutterModule instance, FlutterEngineManager engine, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper) {
        return (JourneyDashboardEngine) Preconditions.checkNotNullFromProvides(instance.providesDclFlutterEngine(engine, flutterUtils, flutterJsonMapper));
    }
}
