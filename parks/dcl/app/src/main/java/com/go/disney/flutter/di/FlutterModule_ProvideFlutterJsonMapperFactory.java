package com.go.disney.flutter.di;

import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.utils.FlutterUtils;
import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideFlutterJsonMapperFactory implements Factory<FlutterJsonMapper> {
    public static FlutterJsonMapper provideFlutterJsonMapper(FlutterModule instance, Gson gson, FlutterUtils flutterUtils) {
        return (FlutterJsonMapper) Preconditions.checkNotNullFromProvides(instance.provideFlutterJsonMapper(gson, flutterUtils));
    }
}
