package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface LottieAnimationViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void pause(T t);

    void play(T t, int i, int i2);

    void reset(T t);

    void resume(T t);

    void setAutoPlay(T t, boolean z);

    void setCacheComposition(T t, boolean z);

    void setColorFilters(T t, @Nullable ReadableArray readableArray);

    void setDummy(T t, @Nullable ReadableMap readableMap);

    void setEnableMergePathsAndroidForKitKatAndAbove(T t, boolean z);

    void setEnableSafeModeAndroid(T t, boolean z);

    void setHardwareAccelerationAndroid(T t, boolean z);

    void setImageAssetsFolder(T t, @Nullable String str);

    void setLoop(T t, boolean z);

    void setProgress(T t, float f);

    void setRenderMode(T t, @Nullable String str);

    void setResizeMode(T t, @Nullable String str);

    void setSourceDotLottieURI(T t, @Nullable String str);

    void setSourceJson(T t, @Nullable String str);

    void setSourceName(T t, @Nullable String str);

    void setSourceURL(T t, @Nullable String str);

    void setSpeed(T t, double d);

    void setTextFiltersAndroid(T t, @Nullable ReadableArray readableArray);

    void setTextFiltersIOS(T t, @Nullable ReadableArray readableArray);
}
