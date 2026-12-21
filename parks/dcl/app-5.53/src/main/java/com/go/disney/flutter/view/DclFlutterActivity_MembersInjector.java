package com.go.disney.flutter.view;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclFlutterActivity_MembersInjector implements MembersInjector<DclFlutterActivity> {
    public static void injectControlPanelViewModelFactory(DclFlutterActivity instance, DclViewModelFactory<DclFlutterViewModel> controlPanelViewModelFactory) {
        instance.controlPanelViewModelFactory = controlPanelViewModelFactory;
    }

    public static void injectFlutterEngineFactory(DclFlutterActivity instance, FlutterEngineFactory flutterEngineFactory) {
        instance.flutterEngineFactory = flutterEngineFactory;
    }
}
