package com.go.disney.flutter.view;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class DclFlutterBaseFragment_MembersInjector implements MembersInjector<DclFlutterBaseFragment> {
    public static void injectFlutterEngineFactory(DclFlutterBaseFragment instance, FlutterEngineFactory flutterEngineFactory) {
        instance.flutterEngineFactory = flutterEngineFactory;
    }

    public static void injectViewModelFactory(DclFlutterBaseFragment instance, DclViewModelFactory<DclFlutterViewModel> viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
