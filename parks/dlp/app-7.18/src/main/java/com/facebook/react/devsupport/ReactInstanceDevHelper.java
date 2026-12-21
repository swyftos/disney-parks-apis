package com.facebook.react.devsupport;

import android.app.Activity;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.interfaces.TaskInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface ReactInstanceDevHelper {
    @Nullable
    View createRootView(String str);

    void destroyRootView(View view);

    @Nullable
    Activity getCurrentActivity();

    @Nullable
    ReactContext getCurrentReactContext();

    JavaScriptExecutorFactory getJavaScriptExecutorFactory();

    TaskInterface<Boolean> loadBundle(JSBundleLoader jSBundleLoader);

    void onJSBundleLoadedFromServer();

    void reload(String str);

    void toggleElementInspector();
}
