package io.flutter.embedding.android;

import io.flutter.FlutterInjector;
import io.flutter.embedding.engine.deferredcomponents.PlayStoreDeferredComponentManager;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class FlutterPlayStoreSplitApplication extends com.google.android.play.core.splitcompat.b {
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Application*/.onCreate();
        FlutterInjector.setInstance(new FlutterInjector.Builder().setDeferredComponentManager(new PlayStoreDeferredComponentManager(this, null)).build());
    }
}
