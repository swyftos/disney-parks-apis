package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface RNMapsOverlayManagerInterface<T extends View> {
    void setBearing(T t, float f);

    void setBounds(T t, @Nullable ReadableMap readableMap);

    void setImage(T t, @Nullable ReadableMap readableMap);

    void setOpacity(T t, float f);

    void setTappable(T t, boolean z);
}
