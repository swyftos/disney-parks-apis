package expo.modules.core.interfaces;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.interfaces.DevSupportManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface ReactNativeHostHandler {
    @Nullable
    default String getBundleAssetName(boolean z) {
        return null;
    }

    @Nullable
    default Object getDevSupportManagerFactory() {
        return null;
    }

    @Nullable
    default String getJSBundleFile(boolean z) {
        return null;
    }

    @Nullable
    default JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        return null;
    }

    @Nullable
    default Boolean getUseDeveloperSupport() {
        return null;
    }

    default void onDidCreateDevSupportManager(@NonNull DevSupportManager devSupportManager) {
    }

    default void onDidCreateReactInstance(boolean z, ReactContext reactContext) {
    }

    default void onReactInstanceException(boolean z, @NonNull Exception exc) {
    }

    default void onWillCreateReactInstance(boolean z) {
    }
}
