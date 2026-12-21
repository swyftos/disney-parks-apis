package com.go.disney.flutter.di;

import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.engines.OnboardSDUIEngine;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterModule_ProvidesDclFlutterOnboardSDUIEngineFactory implements Factory<OnboardSDUIEngine> {
    public static OnboardSDUIEngine providesDclFlutterOnboardSDUIEngine(FlutterModule instance, FlutterEngineManager engine, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, VoyageStateManager voyageStateManager) {
        return (OnboardSDUIEngine) Preconditions.checkNotNullFromProvides(instance.providesDclFlutterOnboardSDUIEngine(engine, flutterUtils, flutterJsonMapper, voyageStateManager));
    }
}
