package com.go.disney.flutter.di;

import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvidesAtHomeExploreEngineFactory implements Factory<AtHomeExploreEngine> {
    public static AtHomeExploreEngine providesAtHomeExploreEngine(FlutterModule instance, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper) {
        return (AtHomeExploreEngine) Preconditions.checkNotNullFromProvides(instance.providesAtHomeExploreEngine(flutterUtils, flutterJsonMapper));
    }
}
