package com.go.disney.flutter.di;

import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterModule_ProvidesAtHomeExploreEngineFactory implements Factory<AtHomeExploreEngine> {
    public static AtHomeExploreEngine providesAtHomeExploreEngine(FlutterModule instance, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper) {
        return (AtHomeExploreEngine) Preconditions.checkNotNullFromProvides(instance.providesAtHomeExploreEngine(flutterUtils, flutterJsonMapper));
    }
}
