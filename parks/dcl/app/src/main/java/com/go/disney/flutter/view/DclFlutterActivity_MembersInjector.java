package com.go.disney.flutter.view;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class DclFlutterActivity_MembersInjector implements MembersInjector<DclFlutterActivity> {
    public static void injectControlPanelViewModelFactory(DclFlutterActivity instance, DclViewModelFactory<DclFlutterViewModel> controlPanelViewModelFactory) {
        instance.controlPanelViewModelFactory = controlPanelViewModelFactory;
    }

    public static void injectFlutterEngineFactory(DclFlutterActivity instance, FlutterEngineFactory flutterEngineFactory) {
        instance.flutterEngineFactory = flutterEngineFactory;
    }
}
