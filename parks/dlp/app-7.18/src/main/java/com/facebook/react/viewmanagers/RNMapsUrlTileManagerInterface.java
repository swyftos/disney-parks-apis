package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface RNMapsUrlTileManagerInterface<T extends View> {
    void setDoubleTileSize(T t, boolean z);

    void setFlipY(T t, boolean z);

    void setMaximumNativeZ(T t, int i);

    void setMaximumZ(T t, int i);

    void setMinimumZ(T t, int i);

    void setOfflineMode(T t, boolean z);

    void setShouldReplaceMapContent(T t, boolean z);

    void setTileCacheMaxAge(T t, int i);

    void setTileCachePath(T t, @Nullable String str);

    void setTileSize(T t, int i);

    void setUrlTemplate(T t, @Nullable String str);
}
