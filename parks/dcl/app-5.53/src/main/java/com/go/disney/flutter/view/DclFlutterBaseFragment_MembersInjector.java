package com.go.disney.flutter.view;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclFlutterBaseFragment_MembersInjector implements MembersInjector<DclFlutterBaseFragment> {
    public static void injectFlutterEngineFactory(DclFlutterBaseFragment instance, FlutterEngineFactory flutterEngineFactory) {
        instance.flutterEngineFactory = flutterEngineFactory;
    }

    public static void injectViewModelFactory(DclFlutterBaseFragment instance, DclViewModelFactory<DclFlutterViewModel> viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
