package com.go.disney.flutter.di;

import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.ContextualDashboardEngine;
import com.go.disney.flutter.engines.FinderSearchEngine;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.engines.OnboardSDUIEngine;
import com.go.disney.flutter.engines.SecretSettingsEngine;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterModule_ProvidesFlutterEngineFactoryFactory implements Factory<FlutterEngineFactory> {
    public static FlutterEngineFactory providesFlutterEngineFactory(FlutterModule instance, AtHomeExploreEngine atHomeExploreEngine, SecretSettingsEngine secretSettingsEngine, JourneyDashboardEngine journeyDashboardEngine, ContextualDashboardEngine contextualDashboardEngine, FinderSearchEngine finderSearchEngine, OnboardSDUIEngine onboardSDUIEngine) {
        return (FlutterEngineFactory) Preconditions.checkNotNullFromProvides(instance.providesFlutterEngineFactory(atHomeExploreEngine, secretSettingsEngine, journeyDashboardEngine, contextualDashboardEngine, finderSearchEngine, onboardSDUIEngine));
    }
}
