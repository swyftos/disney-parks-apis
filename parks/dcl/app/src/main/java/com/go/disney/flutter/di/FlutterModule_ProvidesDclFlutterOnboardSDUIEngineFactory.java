package com.go.disney.flutter.di;

import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.engines.OnboardSDUIEngine;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvidesDclFlutterOnboardSDUIEngineFactory implements Factory<OnboardSDUIEngine> {
    public static OnboardSDUIEngine providesDclFlutterOnboardSDUIEngine(FlutterModule instance, FlutterEngineManager engine, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, VoyageStateManager voyageStateManager) {
        return (OnboardSDUIEngine) Preconditions.checkNotNullFromProvides(instance.providesDclFlutterOnboardSDUIEngine(engine, flutterUtils, flutterJsonMapper, voyageStateManager));
    }
}
