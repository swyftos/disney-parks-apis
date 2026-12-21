package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface RNMapsMarkerManagerInterface<T extends View> {
    void animateToCoordinates(T t, double d, double d2, int i);

    void hideCallout(T t);

    void redraw(T t);

    void redrawCallout(T t);

    void setAnchor(T t, @Nullable ReadableMap readableMap);

    void setCalloutAnchor(T t, @Nullable ReadableMap readableMap);

    void setCalloutOffset(T t, @Nullable ReadableMap readableMap);

    void setCoordinate(T t, @Nullable ReadableMap readableMap);

    void setCoordinates(T t, double d, double d2);

    void setDescription(T t, @Nullable String str);

    void setDisplayPriority(T t, @Nullable String str);

    void setDraggable(T t, boolean z);

    void setIdentifier(T t, @Nullable String str);

    void setImage(T t, @Nullable ReadableMap readableMap);

    void setIsPreselected(T t, boolean z);

    void setOpacity(T t, double d);

    void setPinColor(T t, @Nullable Integer num);

    void setSubtitleVisibility(T t, @Nullable String str);

    void setTitle(T t, @Nullable String str);

    void setTitleVisibility(T t, @Nullable String str);

    void setTracksViewChanges(T t, boolean z);

    void setUseLegacyPinView(T t, boolean z);

    void showCallout(T t);
}
