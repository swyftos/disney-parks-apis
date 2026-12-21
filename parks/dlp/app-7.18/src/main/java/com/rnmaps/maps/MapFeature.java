package com.rnmaps.maps;

import android.content.Context;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public abstract class MapFeature extends ReactViewGroup {
    public abstract void addToMap(Object obj);

    public abstract Object getFeature();

    public abstract void removeFromMap(Object obj);

    public MapFeature(Context context) {
        super(context);
    }
}
