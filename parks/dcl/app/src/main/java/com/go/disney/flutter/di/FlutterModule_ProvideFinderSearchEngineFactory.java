package com.go.disney.flutter.di;

import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.engines.FinderSearchEngine;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideFinderSearchEngineFactory implements Factory<FinderSearchEngine> {
    public static FinderSearchEngine provideFinderSearchEngine(FlutterModule instance, FlutterEngineManager flutterEngineManager, VoyageStateManager voyageStateManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper) {
        return (FinderSearchEngine) Preconditions.checkNotNullFromProvides(instance.provideFinderSearchEngine(flutterEngineManager, voyageStateManager, flutterUtils, flutterJsonMapper));
    }
}
