package com.google.maps.android.clustering;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public interface ClusterItem {
    @NonNull
    LatLng getPosition();

    @Nullable
    String getSnippet();

    @Nullable
    String getTitle();

    @Nullable
    Float getZIndex();
}
